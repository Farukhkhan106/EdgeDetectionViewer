cmake_minimum_required(VERSION 3.10.2)
project("EdgeDetectionViewer")

find_package(OpenCV REQUIRED)

add_library(
    native-lib
    SHARED
    EdgeDetection.cpp
)

include_directories(${OpenCV_INCLUDE_DIRS})

target_link_libraries(
    native-lib
    ${OpenCV_LIBS}
    log
)
