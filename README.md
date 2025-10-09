# EdgeDetectionViewer

A real-time edge detection app using Android, OpenCV C++ (JNI), OpenGL ES, and a TypeScript web viewer.

---

## 🚀 Features Implemented

### Android App

* Real-time camera feed using Camera2 API / TextureView
* Frame processing with **OpenCV C++** via JNI
* Edge detection using **Canny algorithm**
* OpenGL ES 2.0 rendering
* Toggle between raw and processed frames
* FPS counter and frame resolution display

### Web Viewer (TypeScript + HTML)

* Displays a sample processed frame
* Shows FPS and resolution stats
* Responsive UI with clean layout
* Can be extended for real-time streaming via WebSocket

---

## 📷 Screenshots / GIFs

**Android App:**

**Web Viewer:**
![Web Viewer](screenshots/web_sample.png)

---

## ⚙️ Setup Instructions

### Android (NDK + OpenCV)

1. Install **Android Studio** with NDK support
2. Add **OpenCV SDK** to `jni/`
3. Configure `CMakeLists.txt`:

```cmake
find_package(OpenCV REQUIRED)
add_library(native-lib SHARED EdgeDetection.cpp)
include_directories(${OpenCV_INCLUDE_DIRS})
target_link_libraries(native-lib ${OpenCV_LIBS} log)
```

4. Build and run on a device or emulator

### Web Viewer (TypeScript)

1. Install Node.js and npm
2. Install TypeScript globally:

```bash
npm install -g typescript
```

3. Compile TypeScript:

```bash
tsc viewer.ts
```

4. Run HTTP server:

```bash
npm install -g http-server
http-server .
```

5. Open `http://localhost:8080` in browser

---

## 🧩 Architecture Overview

1. Android Camera captures frames via TextureView / SurfaceTexture
2. Frames sent to **JNI (C++ / EdgeDetection.cpp)**
3. OpenCV C++ processes frames (grayscale + Canny)
4. Processed frames rendered with OpenGL ES 2.0 (`GLRenderer.kt`)
5. Web viewer displays a sample frame (TypeScript)

### Project Structure

```
EdgeDetectionViewer/
├── app/                  # Android app code
├── jni/                  # C++ OpenCV processing
├── gl/                   # OpenGL renderer classes
├── web/                  # TypeScript web viewer
├── .gitignore
├── CMakeLists.txt
└── README.md
