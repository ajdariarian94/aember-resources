"""The debug kernel: a local-only component."""

import unittest
from pathlib import Path

from aember.config.components import COMPONENTS
from aember.utils.root import find_root


class KernelDebugTest(unittest.TestCase):
    def test_local_only_and_left_out_of_a_release(self):
        debug = COMPONENTS["kernel-debug"]
        self.assertFalse(debug.release)
        self.assertTrue(COMPONENTS["kernel"].release)
        released = [n for n, c in COMPONENTS.items() if c.release]
        self.assertNotIn("kernel-debug", released)
        self.assertIn("kernel", released)

    def test_the_fragment_turns_on_what_the_tests_look_for(self):
        root = find_root(Path(__file__).resolve().parent)
        cfg = (root / "meta-aember/recipes/kernel/files/debug.cfg").read_text()
        for option in ("DEBUG_KERNEL", "KASAN", "PROVE_LOCKING", "DEBUG_KMEMLEAK"):
            self.assertIn(f"CONFIG_{option}=y", cfg)
        kas = (root / "kas/recipes/kernel-debug.yml").read_text()
        self.assertIn('AEMBER_KERNEL_DEBUG = "1"', kas)
        self.assertIn("target: aember-kernel", kas)


if __name__ == "__main__":
    unittest.main()
