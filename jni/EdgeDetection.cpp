#include <jni.h>
#include <opencv2/opencv.hpp>
#include <android/log.h>

#define LOG_TAG "EdgeDetection"
#define LOGD(...) __android_log_print(ANDROID_LOG_DEBUG, LOG_TAG, __VA_ARGS__)

extern "C" {

/**
 * Process a camera frame: convert to grayscale and apply Canny edge detection.
 *
 * @param env JNI environment pointer
 * @param thiz Java object calling this method
 * @param addrInput Pointer to input cv::Mat (RGBA)
 * @param addrOutput Pointer to output cv::Mat (grayscale edges)
 */
JNIEXPORT void JNICALL
Java_com_example_edgedetection_NativeLib_processFrame(
        JNIEnv* env,
        jobject /* this */,
        jlong addrInput,
        jlong addrOutput) {

    try {
        // Cast addresses to cv::Mat
        cv::Mat &inputMat = *(cv::Mat *) addrInput;
        cv::Mat &outputMat = *(cv::Mat *) addrOutput;

        if (inputMat.empty()) {
            LOGD("Input Mat is empty!");
            return;
        }

        cv::Mat grayMat;

        // Ensure input is 4-channel RGBA
        if (inputMat.channels() == 4) {
            cv::cvtColor(inputMat, grayMat, cv::COLOR_RGBA2GRAY);
        } else if (inputMat.channels() == 3) {
            cv::cvtColor(inputMat, grayMat, cv::COLOR_RGB2GRAY);
        } else if (inputMat.channels() == 1) {
            grayMat = inputMat.clone();
        } else {
            LOGD("Unsupported number of channels: %d", inputMat.channels());
            return;
        }

        // Optional: Apply Gaussian blur for smoother edges
        cv::GaussianBlur(grayMat, grayMat, cv::Size(3, 3), 0);

        // Dynamic thresholds for Canny can be added if needed
        const double lowThreshold = 80.0;
        const double highThreshold = 120.0;

        // Apply Canny edge detection
        cv::Canny(grayMat, outputMat, lowThreshold, highThreshold);

        LOGD("Frame processed successfully: size=%dx%d", inputMat.cols, inputMat.rows);

    } catch (const cv::Exception &e) {
        LOGD("OpenCV exception: %s", e.what());
    } catch (...) {
        LOGD("Unknown exception in processFrame");
    }
}

} // extern "C"
