# PuTTY core module inventory (Etappe 0)

Source: vendored upstream snapshot in `app/src/main/cpp/putty/`
(structure taken from the upstream CMakeLists.txt). This inventory is the
basis for the build integration and the later Kotlin migration.

## Libraries (upstream build targets)

| Library | Contents (selection) | Depends on | Migration class |
| --- | --- | --- | --- |
| utils | utils/* (dputs, memory, tree234, host_strchr, decode_utf8, unicode-norm, wildcard, cert-expr, ...) | charset (unix) | M (mechanical) |
| logging | logging.c, utils/logeventf.c | - | M |
| eventloop | callback.c, timing.c | - | M |
| console | clicons.c, console.c | - | M |
| settings | cmdline.c, settings.c | utils | M |
| crypto | crypto/* (aes, sha*, hmac, ecc, RSA, DSA, Ed25519, MP arithmetic), proxy/cproxy.c, proxy/sshproxy.c | utils | K (critical: crypto) |
| network | errsock.c, x11disp.c, proxy/* (proxy, http, socks4, socks5, telnet, newmain, local, interactor) | logging, utils | D (delicate: sockets vs Android APIs) |
| keygen | import.c, keygen/* (key file formats, puttygen logic) | crypto, utils | K |
| agent | sshpubk.c, pageant.c, aqsync.c | crypto, utils | D |
| sshclient | ssh/* (transport, bpp, packet layer, channels, portfwd, kex, gss, crc-attack-detector, ...) | crypto, network, utils, eventloop | K (critical: protocol state machines) |
| guiterminal | terminal/* (terminal, bidi, lineedit), ldisc.c, config.c, dialog.c | logging, utils | M-D |
| sftpclient | psftpcommon.c, sftp client logic | sshclient | M |
| otherbackends | pinger.c + backend glue | all-backends, logging | D |
| charset (unix) | charset conversions | - | M |

## Dependencies (link order for plink)

```
plink -> eventloop, noterminal, console, sshclient, otherbackends,
        settings, network, crypto, utils (+ platform layer)
```

The upstream build is driven by a platform layer (`unix/`, `windows/`).
For Android a new platform layer is needed (network sockets, process
model, storage); the eventloop and console abstractions are explicitly
designed for porting (stubs/no-*.c show the required seams).

## Android build integration plan

1. Compile the platform-independent libraries (utils, logging, eventloop,
   settings, crypto, network, sshclient) into the native `putty_core`
   library via our own CMake target; the upstream CMakeLists remains
   untouched as reference.
2. Create a minimal `android/` platform layer (network via POSIX sockets,
   no serial, no X11, storage via callback seams).
3. First real JNI target beyond the version stub: expose the upstream
   version banner from the vendored version metadata, so the app shows the
   real PuTTY version instead of the stub string.

## Classification for the Kotlin migration (recap)

- M mechanically translatable: pure logic, little pointer trickery
  (utils, logging, settings, terminal, charset)
- D delicate: pointer-heavy or platform-bound (network/proxy, agent,
  otherbackends)
- K critical: crypto and SSH protocol state machines - highest review
  ratio, test vectors mandatory
