cmake_minimum_required(VERSION 3.22.1)
project(androPutTTY LANGUAGES C CXX)

# Upstream PuTTY core sources will be added here.
# file(GLOB PUTTY_CORE_SOURCES putty/*.c)

add_library(putty_core SHARED
    putty_bridge.c
)

target_link_libraries(putty_core
    android
    log
)
