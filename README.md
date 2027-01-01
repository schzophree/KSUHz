**English** | [Español](docs/README_ES.md) | [简体中文](docs/README_CN.md) | [繁體中文](docs/README_TW.md) | [日本語](docs/README_JP.md) | [한국어](docs/README_KR.md) | [Polski](docs/README_PL.md) | [Português (Brasil)](docs/README_PT-BR.md) | [Türkçe](docs/README_TR.md) | [Русский](docs/README_RU.md) | [Tiếng Việt](docs/README_VI.md) | [Indonesia](docs/README_ID.md) | [עברית](docs/README_IW.md) | [हिंदी](docs/README_IN.md) | [Italiano](docs/README_IT.md)

# KSUhz

<img src="https://kernelsu.org/logo.png" style="width: 96px;" alt="logo">

A kernel-based root solution for Android, aimed at older and low-end kernels that official KernelSU no longer targets.

KSUhz is based on the official [tiann/KernelSU](https://github.com/tiann/KernelSU) source (`main`). It carries backslashxx's old-kernel/non-GKI work, previously hosted at the discontinued [rsuntk/KernelsU](https://github.com/rsuntk/KernelsU), forward onto current KernelSU and maintains it here.

[![Latest release](https://img.shields.io/github/v/release/schzophree/KSUHz?label=Release&logo=github)](https://github.com/schzophree/KSUHz/releases/latest)
[![GitHub License](https://img.shields.io/github/license/schzophree/KSUHz?logo=gnu)](LICENSE)

## Features

1. Kernel-based `su` and root access management.
2. Module system based on [metamodules](https://kernelsu.org/guide/metamodule.html): Pluggable infrastructure for systemless modifications.
3. [App Profile](https://kernelsu.org/guide/app-profile.html): Lock up the root power in a cage.

## Compatibility state

Official KernelSU supports Android GKI 2.0 devices (kernel 5.10+); older kernels (4.14+) need a manual kernel build, and official non-GKI support ended in KernelSU v1.0. KSUhz exists for those older/non-GKI Android kernel trees and resource-limited devices: legacy hook variants in `kernel/hook/` cover ARM and ARM64 kernels from 3.0 through mainline (see `kernel/INTERNAL.md`), with downstream helpers in `kernel/downstream/` (kallsyms/kprobe discovery, syscall-table mirror, vmap patch, hostsredirect, tiny sulog).

What this fork carries on top of official KernelSU:

- **KernelSU UAPI 7**: UID policy snapshots and change notifications (`KSU_IOCTL_GET_UID_POLICY_SNAPSHOT`, `KSU_IOCTL_GET_UID_POLICY_EVENT_FD`) plus the fastbootd rescue check (`KSU_IOCTL_CHECK_FASTBOOTD`).
- **Legacy/downstream kernel support**: LSM list/static/manual/ultralegacy hooks, syscall-table hooks for ARM/ARM64, ARM64 branch-link inline hook, and 32-bit `armeabi-v7a` support in the manager and ksud.
- **LKM restored**: loadable kernel module support is back and old-tree build failures are fixed (e.g. the 4.19 LKM fix).
- **Manager compatibility unchanged**: package name `me.weishu.kernelsu` and the official KernelSU signing certificate check are untouched, so the official KernelSU Manager APK is still recognized.

## Usage

- Kernel integration: run `kernel/setup.sh` from the root of your kernel source tree (the directory containing `drivers/` or `common/drivers/`). It requires `KSUHZ_REPO` set to your KSUhz clone/fork URL:

  ```sh
  KSUHZ_REPO=https://github.com/schzophree/KSUHz sh kernel/setup.sh
  ```

  It clones into `KernelSU/`, symlinks `kernel/` to `drivers/kernelsu`, and wires `drivers/Makefile` and `drivers/Kconfig`. Pass a `<commit-or-tag>` to pin a version, or `--cleanup` to revert. Then enable `CONFIG_KSU` in your defconfig and build your kernel.
- [Installation](https://kernelsu.org/guide/installation.html)
- [How to build](https://kernelsu.org/guide/how-to-build.html)
- [Official KernelSU website](https://kernelsu.org/) (upstream documentation; this is an independent fork)
- Prebuilt CI artifacts/workflows live in `.github/workflows/` (LKM/DDK kernel builds, ksud/ksuinit, manager, release).

## Translation

Translations of the base KernelSU readme, with a KSUhz note at the top, are in [`docs/`](docs/README.md). As upstream no longer accepts translation contributions via Weblate, translations are handled using LLMs; PRs adding a new language are welcome, but modifications to existing English and Chinese translations are not accepted.

## Security

For information on reporting security vulnerabilities, see [SECURITY.md](SECURITY.md). For issues specific to this fork, use the [KSUhz security advisories](https://github.com/schzophree/KSUHz/security/advisories/new).

## License

- Files under the `kernel` and `uapi` directories are [GPL-2.0-only](https://www.gnu.org/licenses/old-licenses/gpl-2.0.en.html) (`kernel/LICENSE`). The `uapi` headers additionally carry the [Linux-syscall-note](https://spdx.org/licenses/Linux-syscall-note.html), so userspace programs may include them.
- All other parts except the `kernel` and `uapi` directories are [GPL-3.0-or-later](https://www.gnu.org/licenses/gpl-3.0.html) (`LICENSE`).

## Credits

- [tiann/KernelSU](https://github.com/tiann/KernelSU): The base project.
- [backslashxx](https://github.com/backslashxx): The old-kernel/non-GKI work this fork carries.
- [rsuntk/KernelsU](https://github.com/rsuntk/KernelsU): The discontinued previous home of that work.
- [Kernel-Assisted Superuser](https://git.zx2c4.com/kernel-assisted-superuser/about/): The KernelSU idea.
- [Magisk](https://github.com/topjohnwu/Magisk): The powerful root tool.
- [genuine](https://github.com/brevent/genuine/): APK v2 signature validation.
- [Diamorphine](https://github.com/m0nad/Diamorphine): Some rootkit skills.

KSUhz is an independent fork and is not affiliated with or endorsed by the official KernelSU project.
