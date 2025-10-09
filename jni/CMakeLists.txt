# Minimum CMake version required
cmake_minimum_required(VERSION 3.10.2)

# Project name
project("EdgeDetectionViewer")

# Set C++ standard
set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Find OpenCV package
find_package(OpenCV REQUIRED)

# Define native library
add_library(
    native-lib           # Name of the library
    SHARED               # Shared library for JNI
    EdgeDetection.cpp    # Your C++ source file
)

# Include OpenCV headers
include_directories(${OpenCV_INCLUDE_DIRS})

# Include JNI headers from Android NDK
include_directories(${CMAKE_SOURCE_DIR}/../app/src/main/cpp)

# Link libraries
target_link_libraries(
    native-lib
    ${OpenCV_LIBS}       # OpenCV native libs
    log                  # Android log for debugging
)
