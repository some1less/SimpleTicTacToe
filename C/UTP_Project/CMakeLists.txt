cmake_minimum_required(VERSION 3.27.8)
project(UTP_Project)

set(CMAKE_CXX_STANDARD 20)

# put your path to JAVA jdk
set(JAVA_HOME "C:\\Program Files\\Java\\jdk-23")
include_directories(${JAVA_HOME}/include)

# if macOS - ../include/darwin, if win - win32
include_directories(${JAVA_HOME}/include/win32)

add_library(UTP_Project SHARED library.cpp)

if (WIN32)
    set_target_properties(UTP_Project PROPERTIES PREFIX "" OUTPUT_NAME "UTP_Project")
endif()