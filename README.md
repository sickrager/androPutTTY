# androPutTTY

Android Port of PuTTY.

## Vision

An Android port of [PuTTY](https://www.chiark.greenend.org.uk/~sgtatham/putty/), the well-known SSH and Telnet client by Simon Tatham, targeting Android 17 and later.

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

## License

PuTTY is distributed under the MIT License; see LICENSE for details.
