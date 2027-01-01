# KSUhz

Kernel-based root for older, low-end Android kernels: official KernelSU `main` with backslashxx's old-kernel/non-GKI support kept on top.

## What it is

KSUhz is based on the official [tiann/KernelSU](https://github.com/tiann/KernelSU) source (`main`). It takes the discontinued old-kernel/non-GKI work of [backslashxx](https://github.com/backslashxx), formerly hosted at [rsuntk/KernelsU](https://github.com/rsuntk/KernelsU) (discontinued), ports it onto current KernelSU, and maintains it here.

It is meant for older and low-end kernels — non-GKI old Android kernel trees and resource-limited devices that official KernelSU no longer targets (official non-GKI support ended in KernelSU v1.0; see `website/docs/guide/how-to-integrate-for-non-gki.md`).

## Differences from official KernelSU

- **KernelSU UAPI 7**: UID policy snapshots and change notifications (`KSU_IOCTL_GET_UID_POLICY_SNAPSHOT`, `KSU_IOCTL_GET_UID_POLICY_EVENT_FD`, `kernel/policy/uid_policy.c`) plus the fastbootd rescue check (`KSU_IOCTL_CHECK_FASTBOOTD`). See `kernel/include/uapi/supercall.h`.
- **Downstream/legacy kernel support**: hook variants for different kernel generations in `kernel/hook/` (LSM list/static/manual/ultralegacy hooks, syscall-table hooks for ARM/ARM64, ARM64 branch-link inline hook) and `kernel/downstream/` helpers (kallsyms/kprobe discovery, syscall-table mirror, vmap patch, hostsredirect, tiny sulog). `kernel/INTERNAL.md` documents the quirks and ranges.
- **LKM and old-tree build fixes**: LKM support is restored and broken old builds are fixed, e.g. the 4.19 LKM build fix; the userspace/kernel ABI also covers 32-bit `armeabi-v7a` (manager, ksud, kernel hooks for `aarch64` and `armeabi`).
- **Manager compatibility unchanged**: the manager package name (`me.weishu.kernelsu`) and official KernelSU signing certificate check are untouched (`kernel/Makefile`: `KSU_PACKAGE_NAME`, `KSU_EXPECTED_SIZE`, `KSU_EXPECTED_HASH`; `kernel/manager/apk_sign.c`), so the official KernelSU Manager APK is still recognized and can manage this kernel.

## Build and install

- **Kernel integration**: run `kernel/setup.sh` from the root of your kernel source tree (the directory containing `drivers/` or `common/drivers/`). It requires `KSUHZ_REPO` set to your KSUhz clone/fork URL:

  ```sh
  KSUHZ_REPO=https://github.com/<you>/KSUhz sh setup.sh
  ```

  It clones into `KernelSU/`, symlinks `kernel/` to `drivers/kernelsu`, wires `drivers/Makefile` and `drivers/Kconfig`; pass a `<commit-or-tag>` to pin, or `--cleanup` to revert.
- Enable `CONFIG_KSU` in your defconfig, then build your kernel.
- KernelSU docs: [Installation](https://kernelsu.org/guide/installation.html), [How to build](https://kernelsu.org/guide/how-to-build.html); the archived non-GKI guide is in `website/docs/guide/how-to-integrate-for-non-gki.md`.
- CI lives in `.github/workflows/` (LKM/DDK kernel builds, ksud/ksuinit, manager, release).

## License

- Files under `kernel/` and `uapi/` are GPL-2.0-only (`kernel/LICENSE`); the `uapi/` headers additionally carry the [Linux-syscall-note](https://spdx.org/licenses/Linux-syscall-note.html) (`SPDX-License-Identifier: GPL-2.0-only WITH Linux-syscall-note`).
- Everything else is GPL-3.0-or-later (`LICENSE`).

## Credits

- [tiann/KernelSU](https://github.com/tiann/KernelSU) - the base project.
- [backslashxx](https://github.com/backslashxx) - the old-kernel/non-GKI work this fork carries.
- [rsuntk/KernelsU](https://github.com/rsuntk/KernelsU) - the discontinued home of that work.

KSUhz is an independent fork and is not affiliated with or endorsed by the official KernelSU project. Upstream translations of the KernelSU readme live in `docs/README.md`.
