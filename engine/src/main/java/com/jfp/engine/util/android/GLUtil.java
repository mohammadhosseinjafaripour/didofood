//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.util.android;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.BitmapFactory.Options;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Log;
import java.io.InputStream;

public final class GLUtil {
    private static final String TAG = "GLUtil";

    private GLUtil() {
    }

    public static int createAndLinkProgram(int vertexShaderHandle, int fragmentShaderHandle, String[] attributes) {
        int programHandle = GLES20.glCreateProgram();
        if (programHandle != 0) {
            GLES20.glAttachShader(programHandle, vertexShaderHandle);
            GLES20.glAttachShader(programHandle, fragmentShaderHandle);
            if (attributes != null) {
                int size = attributes.length;

                for(int i = 0; i < size; ++i) {
                    GLES20.glBindAttribLocation(programHandle, i, attributes[i]);
                }
            }

            GLES20.glLinkProgram(programHandle);
            int[] linkStatus = new int[1];
            GLES20.glGetProgramiv(programHandle, 35714, linkStatus, 0);
            if (linkStatus[0] == 0) {
                Log.e("GLUtil", "Error compiling program: " + GLES20.glGetProgramInfoLog(programHandle));
                GLES20.glDeleteProgram(programHandle);
                programHandle = 0;
            }
        }

        if (programHandle == 0) {
            throw new RuntimeException("Error creating program.");
        } else {
            return programHandle;
        }
    }

    public static int loadShader(int type, String shaderCode) {
        int shader = GLES20.glCreateShader(type);
        GLES20.glShaderSource(shader, shaderCode);
        GLES20.glCompileShader(shader);
        int[] compiled = new int[1];
        GLES20.glGetShaderiv(shader, 35713, compiled, 0);
        Log.i("GLUtil", "Shader compilation info: " + GLES20.glGetShaderInfoLog(shader));
        if (compiled[0] == 0) {
            Log.e("GLUtil", "Shader error: " + GLES20.glGetShaderInfoLog(shader) + "\n" + shaderCode);
            GLES20.glDeleteShader(shader);
        }

        return shader;
    }

    public static int loadTexture(InputStream is) {
        Log.v("GLUtil", "Loading texture '" + is + "' from stream...");
        int[] textureHandle = new int[1];
        GLES20.glGenTextures(1, textureHandle, 0);
        checkGlError("glGenTextures");
        if (textureHandle[0] != 0) {
            Log.i("GLUtil", "Handler: " + textureHandle[0]);
            Options options = new Options();
            options.inScaled = false;
            Bitmap bitmap = BitmapFactory.decodeStream(is, (Rect)null, options);
            if (bitmap == null) {
                throw new RuntimeException("couldnt load bitmap");
            }

            GLES20.glBindTexture(3553, textureHandle[0]);
            checkGlError("glBindTexture");
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            checkGlError("texImage2D");
            bitmap.recycle();
            GLES20.glTexParameteri(3553, 10241, 9728);
            GLES20.glTexParameteri(3553, 10240, 9728);
        }

        if (textureHandle[0] == 0) {
            throw new RuntimeException("Error loading texture.");
        } else {
            return textureHandle[0];
        }
    }

    public static boolean checkGlError(String glOperation) {
        int glError;
        boolean error;
        for(error = false; (glError = GLES20.glGetError()) != 0; error = true) {
            Log.e("GLUtil", glOperation + ": glError " + glError);
        }

        return error;
    }
}
