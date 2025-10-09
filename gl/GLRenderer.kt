package com.example.edgedetection

import android.content.Context
import android.graphics.SurfaceTexture
import android.opengl.GLES20
import android.opengl.GLSurfaceView
import android.opengl.Matrix
import android.util.Log
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10

class GLRenderer(private val context: Context) : GLSurfaceView.Renderer {

    companion object {
        private const val TAG = "GLRenderer"
    }

    private var surfaceTexture: SurfaceTexture? = null
    private var textureId: Int = -1

    // MVP matrix for scaling/rotating textures
    private val mvpMatrix = FloatArray(16)

    // Simple vertex & fragment shaders
    private val vertexShaderCode = """
        attribute vec4 aPosition;
        attribute vec2 aTexCoord;
        varying vec2 vTexCoord;
        uniform mat4 uMVPMatrix;
        void main() {
            gl_Position = uMVPMatrix * aPosition;
            vTexCoord = aTexCoord;
        }
    """

    private val fragmentShaderCode = """
        precision mediump float;
        varying vec2 vTexCoord;
        uniform sampler2D uTexture;
        void main() {
            gl_FragColor = texture2D(uTexture, vTexCoord);
        }
    """

    private var programId: Int = -1
    private var positionHandle: Int = -1
    private var texCoordHandle: Int = -1
    private var mvpMatrixHandle: Int = -1
    private var textureHandle: Int = -1

    // Vertex coordinates (x, y)
    private val vertices = floatArrayOf(
        -1f,  1f,   // Top-left
        -1f, -1f,   // Bottom-left
         1f,  1f,   // Top-right
         1f, -1f    // Bottom-right
    )

    // Texture coordinates (s, t)
    private val texCoords = floatArrayOf(
        0f, 0f,
        0f, 1f,
        1f, 0f,
        1f, 1f
    )

    private val vertexBuffer = GLUtils.createFloatBuffer(vertices)
    private val texBuffer = GLUtils.createFloatBuffer(texCoords)

    /**
     * Initialize the renderer with a SurfaceTexture from Camera/OpenCV
     */
    fun init(surface: SurfaceTexture) {
        surfaceTexture = surface
    }

    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
        GLES20.glClearColor(0f, 0f, 0f, 1f)
        GLES20.glEnable(GLES20.GL_TEXTURE_2D)

        // Create texture
        textureId = GLUtils.createExternalTexture()
        surfaceTexture?.attachToGLTexture(textureId)

        // Compile shaders & link program
        programId = GLUtils.createProgram(vertexShaderCode, fragmentShaderCode)
        if (programId == 0) Log.e(TAG, "Failed to create GL program")

        // Get handles
        positionHandle = GLES20.glGetAttribLocation(programId, "aPosition")
        texCoordHandle = GLES20.glGetAttribLocation(programId, "aTexCoord")
        mvpMatrixHandle = GLES20.glGetUniformLocation(programId, "uMVPMatrix")
        textureHandle = GLES20.glGetUniformLocation(programId, "uTexture")

        Matrix.setIdentityM(mvpMatrix, 0)
    }

    override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) {
        GLES20.glViewport(0, 0, width, height)
    }

    override fun onDrawFrame(gl: GL10?) {
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT or GLES20.GL_DEPTH_BUFFER_BIT)

        if (surfaceTexture == null) return

        // Update texture from SurfaceTexture
        surfaceTexture?.updateTexImage()

        // Use shader program
        GLES20.glUseProgram(programId)

        // Enable vertex attributes
        GLES20.glEnableVertexAttribArray(positionHandle)
        GLES20.glVertexAttribPointer(positionHandle, 2, GLES20.GL_FLOAT, false, 0, vertexBuffer)

        GLES20.glEnableVertexAttribArray(texCoordHandle)
        GLES20.glVertexAttribPointer(texCoordHandle, 2, GLES20.GL_FLOAT, false, 0, texBuffer)

        // Pass MVP matrix
        GLES20.glUniformMatrix4fv(mvpMatrixHandle, 1, false, mvpMatrix, 0)

        // Bind texture
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0)
        GLES20.glBindTexture(GLES20.GL_TEXTURE_EXTERNAL_OES, textureId)
        GLES20.glUniform1i(textureHandle, 0)

        // Draw quad
        GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP, 0, 4)

        // Disable attributes
        GLES20.glDisableVertexAttribArray(positionHandle)
        GLES20.glDisableVertexAttribArray(texCoordHandle)
    }
}
