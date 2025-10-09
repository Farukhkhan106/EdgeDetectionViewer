#include <jni.h>
#include <opencv2/opencv.hpp>
#include <android/log.h>

#define LOG_TAG "EdgeDetection"
#define LOGD(...) __android_log_print(ANDROID_LOG_DEBUG, LOG_TAG, __VA_ARGS__)

extern "C" JNIEXPORT void JNICALL
Java_com_example_edgedetection_NativeLib_processFrame(
        JNIEnv* env,
        jobject /* this */,
        jlong addrInput,
        jlong addrOutput) {

    try {
        cv::Mat &inputMat = *(cv::Mat *)addrInput;
        cv::Mat &outputMat = *(cv::Mat *)addrOutput;

        if (inputMat.empty()) {
            LOGD("Input Mat is empty!");
            return;
        }

        // Convert to grayscale
        cv::cvtColor(inputMat, outputMat, cv::COLOR_RGBA2GRAY);

        // Apply Canny edge detection
        cv::Canny(outputMat, outputMat, 80, 100);

    } catch (const cv::Exception &e) {
        LOGD("OpenCV exception: %s", e.what());
    } catch (...) {
        LOGD("Unknown exception in processFrame");
    }
}
