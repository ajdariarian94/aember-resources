# aember-resources

The low-level pieces of [aember](https://github.com/ajdariarian94/aember)
([website](https://ajdariarian94.github.io/aember-website/)), built with
Yocto: the Linux kernel, a static BusyBox, LXC, the cross-compiling SDKs
(GCC 15, C++23, a minimal Qt 6, mbedTLS, nlohmann/json, sanitizer
runtimes) and opt-in packages a board can list (`dropbear`, `e2fsprogs`,
`wifi`, `wifi-ap`, `connman`; aember's `doc/packages.md`).

Every component is built for eight targets: `x64`, `aarch64`, `arm`
(ARMv7-A) and `riscv64` (`<arch>-poky-linux`), each also with musl
(`-musl`). aember downloads them from this repository's GitHub releases.

## Getting started

1. On the host: `tools/scripts/prerequisites.sh` (checks Docker, Git, VS Code).
2. Open the repo in VS Code, **Reopen in Container** (it pulls
   `ghcr.io/ajdariarian94/aember-resources-dev:latest`).
3. In the dev container:

```bash
aember build kernel busybox lxc --arch x64-poky-linux   # → yocto/build/<arch>/
aember build sdk --arch x64-poky-linux
aember --help
```

The first build compiles the whole toolchain and takes a while; later ones
reuse the sstate cache. A component whose inputs match a released one
(`hashes/<arch>/<component>.sha256`) is downloaded instead of built.

Builds run kas in a digest-pinned container (`kas/base.yml :
kas/machine/<machine>.yml : kas/recipes/<component>.yml`), never bitbake
directly in the dev container. Don't build on every core: WSL runs out of
memory (the CLI caps it).

How it works, the conventions and releasing: [AGENTS.md](AGENTS.md).
