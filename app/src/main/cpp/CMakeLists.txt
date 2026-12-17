cmake_minimum_required(VERSION 3.22.1)
project(androPutTTY LANGUAGES C CXX)

set(PUTTY_DIR ${CMAKE_CURRENT_SOURCE_DIR}/putty)

# Upstream release number from the vendored LATEST.VER, turned into a
# generated version.h (upstream's version.c reads TEXTVER/SSHVER from it).
file(READ ${PUTTY_DIR}/LATEST.VER LATEST_VER_RAW)
string(STRIP "${LATEST_VER_RAW}" LATEST_VER)
set(GEN_DIR ${CMAKE_CURRENT_BINARY_DIR}/generated)
configure_file(
    ${CMAKE_CURRENT_SOURCE_DIR}/android/version.h.in
    ${GEN_DIR}/version.h @ONLY)

# Upstream commit of the vendored snapshot, for the core version display.
file(READ ${PUTTY_DIR}/UPSTREAM_VERSION.txt UPSTREAM_VERSION_RAW)
string(REGEX MATCH "commit ([0-9a-f]+)" UPSTREAM_MATCH "${UPSTREAM_VERSION_RAW}")
set(UPSTREAM_COMMIT "${CMAKE_MATCH_1}")
string(SUBSTRING "${UPSTREAM_COMMIT}" 0 12 UPSTREAM_COMMIT_SHORT)

# Upstream modules compiled so far (link closure verified):
# utils: version, memory, tree234, decode_utf8, wildcard,
#        out_of_memory, smemclr, marshal, strbuf, dupprintf,
#        burnstr, bufchain
# eventloop: callback.c (bufchain needs queue_idempotent_callback)
# platform: android/platform.c (modalfatalbox seam)
add_library(putty_core SHARED
    putty_bridge.c
    ${CMAKE_CURRENT_SOURCE_DIR}/android/platform.c
    ${PUTTY_DIR}/utils/version.c
    ${PUTTY_DIR}/utils/memory.c
    ${PUTTY_DIR}/utils/tree234.c
    ${PUTTY_DIR}/utils/decode_utf8.c
    ${PUTTY_DIR}/utils/wildcard.c
    ${PUTTY_DIR}/utils/out_of_memory.c
    ${PUTTY_DIR}/utils/smemclr.c
    ${PUTTY_DIR}/utils/marshal.c
    ${PUTTY_DIR}/utils/strbuf.c
    ${PUTTY_DIR}/utils/dupprintf.c
    ${PUTTY_DIR}/utils/burnstr.c
    ${PUTTY_DIR}/utils/bufchain.c
    ${PUTTY_DIR}/callback.c
    ${PUTTY_DIR}/timing.c
)

target_include_directories(putty_core PRIVATE
    ${GEN_DIR}
    ${CMAKE_CURRENT_SOURCE_DIR}
    ${CMAKE_CURRENT_SOURCE_DIR}/android
    ${PUTTY_DIR}
    ${PUTTY_DIR}/utils
    ${PUTTY_DIR}/charset
)

target_compile_definitions(putty_core PRIVATE
    PUTTY_UPSTREAM_COMMIT="${UPSTREAM_COMMIT_SHORT}"
)

target_link_libraries(putty_core
    android
    log
)
