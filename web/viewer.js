"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
exports.updateFrame = updateFrame;
// Get DOM elements
var fpsSpan = document.getElementById("fps");
var resolutionSpan = document.getElementById("resolution");
var frameImg = document.getElementById("frame");
// Configuration
var FRAME_WIDTH = 640;
var FRAME_HEIGHT = 480;
// Initialize stats
var fps = 0;
// Dummy FPS updater (replace with real data if connected to Android)
setInterval(function () {
    fps = Math.floor(Math.random() * 60); // Simulate FPS between 0-60
    if (fpsSpan)
        fpsSpan.textContent = fps.toString();
    if (resolutionSpan)
        resolutionSpan.textContent = "".concat(FRAME_WIDTH, "x").concat(FRAME_HEIGHT);
}, 1000);
// Dummy frame updater (replace with real base64 or HTTP endpoint)
setInterval(function () {
    if (frameImg)
        frameImg.src = "sample.jpg?ts=".concat(new Date().getTime());
}, 500);
// Utility function to update frame dynamically (for later Android integration)
function updateFrame(base64Data) {
    if (frameImg)
        frameImg.src = "data:image/jpeg;base64,".concat(base64Data);
}
