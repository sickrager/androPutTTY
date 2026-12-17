# androPutTTY

Android Port of PuTTY.

> **Hobby project - read this first.**
> androPutTTY is a private **hobby project**. Development is **slow and part-time** (a few hours per week at most), releases are irregular, and there is **no roadmap, no support, and no guaranteed maintenance**.
> The software is provided **"as is", without warranty of any kind**, express or implied, including but not limited to the warranties of merchantability, fitness for a particular purpose, and non-infringement. Use it entirely at your own risk, especially for security-relevant tasks such as SSH connections. Do not rely on this project for production or business-critical use.

## Vision

An Android port of [PuTTY](https://www.chiark.greenend.org.uk/~sgtatham/putty/), the well-known SSH and Telnet client by Simon Tatham, targeting Android 17 and later.

## Versioning

The project follows a custom versioning policy (see docs/versioning.md):
v0.0.x while building toward the first working SSH app (incrementing by +1 per
successful change), v0.1.0 when the GUI covers the C core and PuTTY for Android
is built, v1.0.0 when no C code remains.

## Technology Principles

- **Kotlin first**: as much of the project as possible is written in Kotlin (app logic, UI, session management, configuration, build orchestration).
- C/C++ is used only where unavoidable: the PuTTY core (protocol and cryptographic code) is compiled via the NDK as a native library and bound through Kotlin.
- Modern Android stack: Kotlin, Jetpack Compose, Coroutines/Flow, latest stable Android SDK.

## Goals

- Build the PuTTY core natively for Android from the current upstream sources
- Provide the command-line tools (plink, puttygen, pscp, psftp) as usable Android binaries
- A native Android GUI in Kotlin (Jetpack Compose), comparable to the desktop PuTTY client
- Track upstream PuTTY releases and rebase regularly

## Status

Project is in the planning phase. Next steps:

1. Evaluate upstream PuTTY source structure and build system
2. Set up a Kotlin Android project with NDK integration (JNI bindings for the PuTTY core)
3. Get plink and puttygen building against bionic libc
4. Package initial test builds (APK or Termux-compatible binaries)

## More Status
1. Pausing, because of some secondary rate limit of Github. Wont allow my Mistral to interact at the moment. Specially only this repo's chat.

## License

This project is licensed under the **GNU Affero General Public License v3.0 (AGPL-3.0)**; see LICENSE for the full text. Sections 15, 16 and 17 of the license additionally govern the disclaimer of warranty and liability in legally binding form.

The vendored PuTTY upstream code remains under its original MIT-style license. Its copyright and license notices are retained in the respective source directories, and those portions remain MIT-licensed while all original contributions to this project fall under AGPL-3.0.
