# androPutTTY

Android Port of PuTTY.

## Vision

An Android port of [PuTTY](https://www.chiark.greenend.org.uk/~sgtatham/putty/), the well-known SSH and Telnet client by Simon Tatham, targeting Android 17 and later.

## Goals

- Build PuTTY natively for Android, starting from the current upstream sources
- Provide the command-line tools (plink, puttygen, pscp, psftp) as usable Android binaries
- Long-term: a native Android GUI comparable to the desktop PuTTY client
- Track upstream PuTTY releases and rebase regularly

## Status

Project is in the planning phase. Next steps:

1. Evaluate upstream PuTTY source structure and build system
2. Set up a cross-compilation toolchain (Android NDK)
3. Get plink and puttygen building against bionic libc
4. Package initial test builds (APK or Termux-compatible binaries)

## License

PuTTY is distributed under the MIT License; see LICENSE for details.
