import json
import subprocess
import tempfile
import unittest
from pathlib import Path
from unittest import mock

from aember.steps.release import publish
from aember.steps.release.publish import PublishRelease, missing_assets


def _view(assets):
    return subprocess.CompletedProcess([], 0, json.dumps({"assets": assets}), "")


class VerifyUploadTest(unittest.TestCase):
    def setUp(self):
        self.tmp = tempfile.TemporaryDirectory()
        self.file = Path(self.tmp.name) / "kernel.tar.xz"
        self.file.write_bytes(b"12345")

    def tearDown(self):
        self.tmp.cleanup()

    def test_missing_wrong_size_and_unfinished_count_as_missing(self):
        ok = {"name": "kernel.tar.xz", "size": 5, "state": "uploaded"}
        self.assertEqual(missing_assets([self.file], [ok]), [])
        self.assertEqual(missing_assets([self.file], []), ["kernel.tar.xz"])
        for bad in ({"size": 4}, {"state": "starter"}):
            self.assertEqual(
                missing_assets([self.file], [{**ok, **bad}]), ["kernel.tar.xz"]
            )

    def test_an_asset_listed_late_passes_after_a_retry(self):
        # Regression: right after upload the release can briefly lack an
        # asset (its CDN URL 404s); publish had no check at all.
        ok = {"name": "kernel.tar.xz", "size": 5, "state": "uploaded"}
        answers = [_view([]), _view([ok])]
        sleeps = []
        with mock.patch.object(publish, "_gh", side_effect=answers):
            PublishRelease()._verify_uploaded("o/r", "v1", [self.file], sleeps.append)
        self.assertEqual(len(sleeps), 1)

    def test_still_missing_after_all_attempts_raises(self):
        with mock.patch.object(publish, "_gh", return_value=_view([])):
            with self.assertRaisesRegex(RuntimeError, "kernel.tar.xz"):
                PublishRelease()._verify_uploaded(
                    "o/r", "v1", [self.file], lambda _s: None
                )


if __name__ == "__main__":
    unittest.main()
