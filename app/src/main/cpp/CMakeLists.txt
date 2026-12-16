cmake_minimum_required(VERSION 3.22.1)
project(androPutTTY LANGUAGES C CXX)

set(PUTTY_DIR ${CMAKE_CURRENT_SOURCE_DIR}/putty)

# First real upstream module: the wildcard matcher (self-contained).
add_library(putty_core SHARED
    putty_bridge.c
    ${PUTTY_DIR}/utils/wildcard.c
)

target_include_directories(putty_core PRIVATE
    ${CMAKE_CURRENT_SOURCE_DIR}
    ${CMAKE_CURRENT_SOURCE_DIR}/android
    ${PUTTY_DIR}
    ${PUTTY_DIR}/utils
    ${PUTTY_DIR}/charset
)

target_link_libraries(putty_core
    android
    log
)
