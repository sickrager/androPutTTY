# Etappe 0: PuTTY upstream integration

Goal: vendor the upstream PuTTY sources into this repository, build an
inventory of the C modules with their dependency graph, and classify each
module for the later Kotlin migration.

## Vendoring approach

The upstream sources are copied as a snapshot into
`app/src/main/cpp/putty/` by the workflow
`.github/workflows/vendor-putty.yml` (bot commit, upstream commit hash
recorded in `UPSTREAM_VERSION.txt`). This keeps builds reproducible and
independent of upstream availability.

Excluded from the snapshot: `.git`, `testdata/`, `icons/`.
Kept: all C sources, headers, build files and docs.

Upstream remains MIT-licensed; its LICENSE file is vendored along with the
sources and the copyright notice is retained.

## Inventory (to be produced)

- Module catalogue with dependency graph
- Classification per module: mechanically translatable / delicate
  (pointer arithmetic, macros) / critical (crypto, protocol state)
- Selection of the first real JNI bridge target beyond the version stub
