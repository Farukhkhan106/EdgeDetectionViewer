// Get DOM elements
const fpsSpan = document.getElementById("fps") as HTMLSpanElement;
const resolutionSpan = document.getElementById("resolution") as HTMLSpanElement;
const frameImg = document.getElementById("frame") as HTMLImageElement;

// Configuration
const FRAME_WIDTH = 640;
const FRAME_HEIGHT = 480;

// Initialize stats
let fps = 0;

// Dummy FPS updater (replace with real data if connected to Android)
setInterval(() => {
    fps = Math.floor(Math.random() * 60); // Simulate FPS between 0-60
    if (fpsSpan) fpsSpan.textContent = fps.toString();
    if (resolutionSpan) resolutionSpan.textContent = `${FRAME_WIDTH}x${FRAME_HEIGHT}`;
}, 1000);

// Dummy frame updater (replace with real base64 or HTTP endpoint)
setInterval(() => {
    if (frameImg) frameImg.src = `sample.jpg?ts=${new Date().getTime()}`;
}, 500);

// Utility function to update frame dynamically (for later Android integration)
export function updateFrame(base64Data: string) {
    if (frameImg) frameImg.src = `data:image/jpeg;base64,${base64Data}`;
}
