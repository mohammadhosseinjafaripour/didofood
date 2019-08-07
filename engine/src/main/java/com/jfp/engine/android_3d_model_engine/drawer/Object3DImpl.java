//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.drawer;

import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.SystemClock;
import android.util.Log;
import com.jfp.engine.android_3d_model_engine.model.Object3D;
import com.jfp.engine.android_3d_model_engine.model.Object3DData;
import com.jfp.engine.util.android.GLUtil;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class Object3DImpl implements Object3D {
    private final String id;
    private final float[] mMatrix = new float[16];
    private final float[] mvMatrix = new float[16];
    private final float[] mvpMatrix = new float[16];
    protected final int mProgram;
    private long counter = -1L;
    private double shift = -1.0D;
    private boolean drawUsingUnsignedInt = true;
    protected final Map<Integer, String> cache1 = new HashMap();

    public Object3DImpl(String id, String vertexShaderCode, String fragmentShaderCode, String... variables) {
        this.id = id;
        Log.i("Object3DImpl", "Compiling 3D Drawer... " + id);
        int vertexShader = GLUtil.loadShader(35633, vertexShaderCode);
        int fragmentShader = GLUtil.loadShader(35632, fragmentShaderCode);
        this.mProgram = GLUtil.createAndLinkProgram(vertexShader, fragmentShader, variables);
        Log.i("Object3DImpl", "Compiled 3D Drawer (" + id + ") with id " + this.mProgram);
    }

    public void draw(Object3DData obj, float[] pMatrix, float[] vMatrix, int textureId, float[] lightPos) {
        this.draw(obj, pMatrix, vMatrix, obj.getDrawMode(), obj.getDrawSize(), textureId, lightPos);
    }

    public void draw(Object3DData obj, float[] pMatrix, float[] vMatrix, int drawMode, int drawSize, int textureId, float[] lightPos) {
        GLES20.glUseProgram(this.mProgram);
        float[] mMatrix = this.getMMatrix(obj);
        float[] mvMatrix = this.getMvMatrix(mMatrix, vMatrix);
        float[] mvpMatrix = this.getMvpMatrix(mvMatrix, pMatrix);
        this.setMvpMatrix(mvpMatrix);
        int mPositionHandle = this.setPosition(obj);
        int mColorHandle = -1;
        if (this.supportsColors()) {
            mColorHandle = this.setColors(obj);
        } else {
            this.setColor(obj);
        }

        int mTextureHandle = -1;
        if (textureId != -1 && this.supportsTextures()) {
            this.setTexture(obj, textureId);
        }

        int mNormalHandle = -1;
        if (this.supportsNormals()) {
            mNormalHandle = this.setNormals(obj);
        }

        if (this.supportsMvMatrix()) {
            this.setMvMatrix(mvMatrix);
        }

        if (lightPos != null && this.supportsLighting()) {
            this.setLightPos(lightPos);
        }

        this.drawShape(obj, drawMode, drawSize);
        GLES20.glDisableVertexAttribArray(mPositionHandle);
        if (mColorHandle != -1) {
            GLES20.glDisableVertexAttribArray(mColorHandle);
        }

        if (mTextureHandle != -1) {
            GLES20.glDisableVertexAttribArray(mTextureHandle);
        }

        if (mNormalHandle != -1) {
            GLES20.glDisableVertexAttribArray(mNormalHandle);
        }

    }

    public float[] getMMatrix(Object3DData obj) {
        Matrix.setIdentityM(this.mMatrix, 0);
        if (obj.getRotation() != null) {
            Matrix.rotateM(this.mMatrix, 0, obj.getRotation()[0], 1.0F, 0.0F, 0.0F);
            Matrix.rotateM(this.mMatrix, 0, obj.getRotation()[1], 0.0F, 1.0F, 0.0F);
            Matrix.rotateM(this.mMatrix, 0, obj.getRotationZ(), 0.0F, 0.0F, 1.0F);
        }

        if (obj.getScale() != null) {
            Matrix.scaleM(this.mMatrix, 0, obj.getScaleX(), obj.getScaleY(), obj.getScaleZ());
        }

        if (obj.getPosition() != null) {
            Matrix.translateM(this.mMatrix, 0, obj.getPositionX(), obj.getPositionY(), obj.getPositionZ());
        }

        return this.mMatrix;
    }

    public float[] getMvMatrix(float[] mMatrix, float[] vMatrix) {
        Matrix.multiplyMM(this.mvMatrix, 0, vMatrix, 0, mMatrix, 0);
        return this.mvMatrix;
    }

    protected float[] getMvpMatrix(float[] mvMatrix, float[] pMatrix) {
        Matrix.multiplyMM(this.mvpMatrix, 0, pMatrix, 0, mvMatrix, 0);
        return this.mvpMatrix;
    }

    protected void setMvpMatrix(float[] mvpMatrix) {
        int mMVPMatrixHandle = GLES20.glGetUniformLocation(this.mProgram, "u_MVPMatrix");
        GLUtil.checkGlError("glGetUniformLocation");
        GLES20.glUniformMatrix4fv(mMVPMatrixHandle, 1, false, mvpMatrix, 0);
        GLUtil.checkGlError("glUniformMatrix4fv");
    }

    protected boolean supportsColors() {
        return false;
    }

    protected void setColor(Object3DData obj) {
        int mColorHandle = GLES20.glGetUniformLocation(this.mProgram, "vColor");
        GLUtil.checkGlError("glGetUniformLocation");
        float[] color = obj.getColor() != null ? obj.getColor() : DEFAULT_COLOR;
        GLES20.glUniform4fv(mColorHandle, 1, color, 0);
        GLUtil.checkGlError("glUniform4fv");
    }

    protected int setColors(Object3DData obj) {
        int mColorHandle = GLES20.glGetAttribLocation(this.mProgram, "a_Color");
        GLUtil.checkGlError("glGetAttribLocation");
        GLES20.glEnableVertexAttribArray(mColorHandle);
        GLUtil.checkGlError("glEnableVertexAttribArray");
        obj.getVertexColorsArrayBuffer().position(0);
        GLES20.glVertexAttribPointer(mColorHandle, 4, 5126, false, 0, obj.getVertexColorsArrayBuffer());
        GLUtil.checkGlError("glVertexAttribPointer");
        return mColorHandle;
    }

    protected int setPosition(Object3DData obj) {
        int mPositionHandle = GLES20.glGetAttribLocation(this.mProgram, "a_Position");
        GLUtil.checkGlError("glGetAttribLocation");
        GLES20.glEnableVertexAttribArray(mPositionHandle);
        GLUtil.checkGlError("glEnableVertexAttribArray");
        FloatBuffer vertexBuffer = obj.getVertexArrayBuffer() != null ? obj.getVertexArrayBuffer() : obj.getVertexBuffer();
        vertexBuffer.position(0);
        GLES20.glVertexAttribPointer(mPositionHandle, 3, 5126, false, 12, vertexBuffer);
        GLUtil.checkGlError("glVertexAttribPointer");
        return mPositionHandle;
    }

    protected boolean supportsNormals() {
        return false;
    }

    protected int setNormals(Object3DData obj) {
        int mNormalHandle = GLES20.glGetAttribLocation(this.mProgram, "a_Normal");
        GLUtil.checkGlError("glGetAttribLocation");
        GLES20.glEnableVertexAttribArray(mNormalHandle);
        GLUtil.checkGlError("glEnableVertexAttribArray");
        FloatBuffer buffer = obj.getVertexNormalsArrayBuffer() != null ? obj.getVertexNormalsArrayBuffer() : obj.getNormals();
        buffer.position(0);
        GLES20.glVertexAttribPointer(mNormalHandle, 3, 5126, false, 0, buffer);
        return mNormalHandle;
    }

    protected boolean supportsLighting() {
        return false;
    }

    protected void setLightPos(float[] lightPosInEyeSpace) {
        int mLightPosHandle = GLES20.glGetUniformLocation(this.mProgram, "u_LightPos");
        GLES20.glUniform3f(mLightPosHandle, lightPosInEyeSpace[0], lightPosInEyeSpace[1], lightPosInEyeSpace[2]);
    }

    protected boolean supportsMvMatrix() {
        return false;
    }

    protected void setMvMatrix(float[] mvMatrix) {
        int mMVMatrixHandle = GLES20.glGetUniformLocation(this.mProgram, "u_MVMatrix");
        GLUtil.checkGlError("glGetUniformLocation");
        GLES20.glUniformMatrix4fv(mMVMatrixHandle, 1, false, mvMatrix, 0);
        GLUtil.checkGlError("glUniformMatrix4fv");
    }

    protected boolean supportsTextures() {
        return false;
    }

    protected int setTexture(Object3DData obj, int textureId) {
        int mTextureUniformHandle = GLES20.glGetUniformLocation(this.mProgram, "u_Texture");
        GLUtil.checkGlError("glGetUniformLocation");
        GLES20.glActiveTexture(33984);
        GLUtil.checkGlError("glActiveTexture");
        GLES20.glBindTexture(3553, textureId);
        GLUtil.checkGlError("glBindTexture");
        GLES20.glUniform1i(mTextureUniformHandle, 0);
        GLUtil.checkGlError("glUniform1i");
        int mTextureCoordinateHandle = GLES20.glGetAttribLocation(this.mProgram, "a_TexCoordinate");
        GLUtil.checkGlError("glGetAttribLocation");
        GLES20.glEnableVertexAttribArray(mTextureCoordinateHandle);
        GLUtil.checkGlError("glEnableVertexAttribArray");
        obj.getTextureCoordsArrayBuffer().position(0);
        GLES20.glVertexAttribPointer(mTextureCoordinateHandle, 2, 5126, false, 0, obj.getTextureCoordsArrayBuffer());
        GLUtil.checkGlError("glVertexAttribPointer");
        return mTextureCoordinateHandle;
    }

    protected void drawShape(Object3DData obj, int drawMode, int drawSize) {
        FloatBuffer vertexBuffer = obj.getVertexArrayBuffer() != null ? obj.getVertexArrayBuffer() : obj.getVertexBuffer();
        vertexBuffer.position(0);
        List<int[]> drawModeList = obj.getDrawModeList();
        Buffer drawOrderBuffer = obj.getDrawOrder();
        int drawBufferType = 5125;
        if (!this.drawUsingUnsignedInt) {
            drawOrderBuffer = obj.getDrawOrderAsShort();
            drawBufferType = 5123;
        }

        if (obj.isDrawUsingArrays()) {
            drawOrderBuffer = null;
        }

        int drawCount;
        if (drawModeList != null) {
            int[] polygon;
            int drawModePolygon;
            int vertexPos;
            int drawSizePolygon;
            if (drawOrderBuffer == null) {
                Log.d(obj.getId(), "Drawing single polygons using arrays...");

                for(drawCount = 0; drawCount < drawModeList.size(); ++drawCount) {
                    polygon = (int[])drawModeList.get(drawCount);
                    drawModePolygon = polygon[0];
                    vertexPos = polygon[1];
                    drawSizePolygon = polygon[2];
                    if (drawMode == 2 && polygon[2] > 3) {
                        for(int i = 0; i < polygon[2] - 2; ++i) {
                            GLES20.glDrawArrays(drawMode, polygon[1] + i, 3);
                        }
                    } else {
                        GLES20.glDrawArrays(drawMode, polygon[1], polygon[2]);
                    }
                }
            } else {
                for(drawCount = 0; drawCount < drawModeList.size(); ++drawCount) {
                    polygon = (int[])drawModeList.get(drawCount);
                    drawModePolygon = polygon[0];
                    vertexPos = polygon[1];
                    drawSizePolygon = polygon[2];
                    ((Buffer)drawOrderBuffer).position(vertexPos);
                    GLES20.glDrawElements(drawModePolygon, drawSizePolygon, drawBufferType, (Buffer)drawOrderBuffer);
                    if (this.drawUsingUnsignedInt && GLUtil.checkGlError("glDrawElements")) {
                        this.drawUsingUnsignedInt = false;
                    }
                }
            }
        } else if (drawOrderBuffer != null) {
            if (drawSize <= 0) {
                ((Buffer)drawOrderBuffer).position(0);
                GLES20.glDrawElements(drawMode, ((Buffer)drawOrderBuffer).capacity(), drawBufferType, (Buffer)drawOrderBuffer);
                if (this.drawUsingUnsignedInt && GLUtil.checkGlError("glDrawElements")) {
                    this.drawUsingUnsignedInt = false;
                }
            } else {
                for(drawCount = 0; drawCount < ((Buffer)drawOrderBuffer).capacity(); drawCount += drawSize) {
                    ((Buffer)drawOrderBuffer).position(drawCount);
                    GLES20.glDrawElements(drawMode, drawSize, drawBufferType, (Buffer)drawOrderBuffer);
                }

                if (this.drawUsingUnsignedInt && GLUtil.checkGlError("glDrawElements")) {
                    this.drawUsingUnsignedInt = false;
                }
            }
        } else if (drawSize <= 0) {
            drawCount = vertexBuffer.capacity() / 3;
            if (this.shift >= 0.0D) {
                double rotation = (double)((float)(SystemClock.uptimeMillis() % 10000L) / 10000.0F) * 6.283185307179586D;
                if (this.shift == 0.0D) {
                    this.shift = rotation;
                }

                drawCount = (int)((Math.sin(rotation - this.shift + 4.71238898038469D) + 1.0D) / 2.0D * (double)drawCount);
            }

            GLES20.glDrawArrays(drawMode, 0, drawCount);
        } else {
            for(drawCount = 0; drawCount < vertexBuffer.capacity() / 3; drawCount += drawSize) {
                GLES20.glDrawArrays(drawMode, drawCount, drawSize);
            }
        }

    }
}
