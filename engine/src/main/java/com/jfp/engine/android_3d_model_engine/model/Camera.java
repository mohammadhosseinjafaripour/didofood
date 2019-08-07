//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.model;

import android.opengl.Matrix;
import android.util.Log;

public class Camera {
    public static final float UP = 0.5F;
    public static final float DOWN = -0.5F;
    public static final float LEFT = 0.5F;
    public static final float RIGHT = -0.5F;
    public static final float STRAFE_LEFT = -0.5F;
    public static final float STRAFE_RIGHT = 0.5F;
    public static final int AIM = 10;
    public static final int CAMERA_MAX_ZOOM = 40;
    public float xPos;
    public float yPos;
    public float zPos;
    public float xView;
    public float yView;
    public float zView;
    public float xUp;
    public float yUp;
    public float zUp;
    private final BoundingBox boundingBox;
    float xStrafe;
    float yStrafe;
    float zStrafe;
    float currentRotationAngle;
    float[] matrix;
    float[] buffer;
    private long animationCounter;
    private Object[] lastAction;
    private boolean changed;

    public Camera() {
        this(0.0F, 0.0F, 6.0F, 0.0F, 0.0F, -1.0F, 0.0F, 1.0F, 0.0F);
    }

    public Camera(float xPos, float yPos, float zPos, float xView, float yView, float zView, float xUp, float yUp, float zUp) {
        this.boundingBox = new BoundingBox("scene", -40.0F, 40.0F, -40.0F, 40.0F, -40.0F, 40.0F);
        this.xStrafe = 0.0F;
        this.yStrafe = 0.0F;
        this.zStrafe = 0.0F;
        this.matrix = new float[16];
        this.buffer = new float[56];
        this.changed = false;
        this.xPos = xPos;
        this.yPos = yPos;
        this.zPos = zPos;
        this.xView = xView;
        this.yView = yView;
        this.zView = zView;
        this.xUp = xUp;
        this.yUp = yUp;
        this.zUp = zUp;
    }

    public synchronized void animate() {
        if (this.lastAction != null && this.animationCounter != 0L) {
            String method = (String)this.lastAction[0];
            float rotZ;
            if (method.equals("translate")) {
                rotZ = (Float)this.lastAction[1];
                float dY = (Float)this.lastAction[2];
                this.translateCameraImpl(rotZ * (float)this.animationCounter / 100.0F, dY * (float)this.animationCounter / 100.0F);
            } else if (method.equals("rotate")) {
                rotZ = (Float)this.lastAction[1];
                this.RotateImpl(rotZ / 100.0F * (float)this.animationCounter);
            }

            --this.animationCounter;
        } else {
            this.lastAction = null;
            this.animationCounter = 100L;
        }
    }

    private void normalize() {
        float xLook = 0.0F;
        float yLook = 0.0F;
        float zLook = 0.0F;
        float xRight = 0.0F;
        float yRight = 0.0F;
        float zRight = 0.0F;
        float xArriba = 0.0F;
        float yArriba = 0.0F;
        float zArriba = 0.0F;
        xLook = this.xView - this.xPos;
        yLook = this.yView - this.yPos;
        zLook = this.zView - this.zPos;
        float vlen = Matrix.length(xLook, yLook, zLook);
        xLook /= vlen;
        yLook /= vlen;
        zLook /= vlen;
        xArriba = this.xUp - this.xPos;
        yArriba = this.yUp - this.yPos;
        zArriba = this.zUp - this.zPos;
        vlen = Matrix.length(xArriba, yArriba, zArriba);
        xArriba /= vlen;
        yArriba /= vlen;
        zArriba /= vlen;
        this.xView = xLook + this.xPos;
        this.yView = yLook + this.yPos;
        this.zView = zLook + this.zPos;
        this.xUp = xArriba + this.xPos;
        this.yUp = yArriba + this.yPos;
        this.zUp = zArriba + this.zPos;
    }

    public synchronized void MoveCameraZ(float direction) {
        if (direction != 0.0F) {
            this.MoveCameraZImpl(direction);
            this.lastAction = new Object[]{"zoom", direction};
        }
    }

    public void MoveCameraZImpl(float direction) {
        float xLookDirection = 0.0F;
        float yLookDirection = 0.0F;
        float zLookDirection = 0.0F;
        xLookDirection = this.xView - this.xPos;
        yLookDirection = this.yView - this.yPos;
        zLookDirection = this.zView - this.zPos;
        float dp = Matrix.length(xLookDirection, yLookDirection, zLookDirection);
        xLookDirection /= dp;
        yLookDirection /= dp;
        zLookDirection /= dp;
        this.UpdateCamera(xLookDirection, yLookDirection, zLookDirection, direction);
    }

    void UpdateCamera(float xDir, float yDir, float zDir, float dir) {
        Matrix.setIdentityM(this.matrix, 0);
        Matrix.translateM(this.matrix, 0, xDir * dir, yDir * dir, zDir * dir);
        Matrix.multiplyMV(this.buffer, 0, this.matrix, 0, this.getLocationVector(), 0);
        Matrix.multiplyMV(this.buffer, 4, this.matrix, 0, this.getLocationViewVector(), 0);
        Matrix.multiplyMV(this.buffer, 8, this.matrix, 0, this.getLocationUpVector(), 0);
        if (!this.isOutOfBounds(this.buffer)) {
            this.xPos = this.buffer[0] / this.buffer[3];
            this.yPos = this.buffer[1] / this.buffer[3];
            this.zPos = this.buffer[2] / this.buffer[3];
            this.xView = this.buffer[4] / this.buffer[7];
            this.yView = this.buffer[5] / this.buffer[7];
            this.zView = this.buffer[6] / this.buffer[7];
            this.xUp = this.buffer[8] / this.buffer[11];
            this.yUp = this.buffer[9] / this.buffer[11];
            this.zUp = this.buffer[10] / this.buffer[11];
            this.pointViewToOrigin();
            this.setChanged(true);
        }
    }

    private void pointViewToOrigin() {
        this.xView = -this.xPos;
        this.yView = -this.yPos;
        this.zView = -this.zPos;
        float length = Matrix.length(this.xView, this.yView, this.zView);
        this.xView /= length;
        this.yView /= length;
        this.zView /= length;
    }

    private boolean isOutOfBounds(float[] buffer) {
        if (this.boundingBox.outOfBound(buffer[0] / buffer[3], buffer[1] / buffer[3], buffer[2] / buffer[3])) {
            Log.i("Camera", "Out of scene bounds");
            return true;
        } else {
            return false;
        }
    }

    public void StrafeCam(float dX, float dY) {
        float xLook = 0.0F;
        float yLook = 0.0F;
        float zLook = 0.0F;
        xLook = this.xView - this.xPos;
        yLook = this.yView - this.yPos;
        zLook = this.zView - this.zPos;
        float vlen = Matrix.length(xLook, yLook, zLook);
        xLook /= vlen;
        yLook /= vlen;
        zLook /= vlen;
        float xArriba = 0.0F;
        float yArriba = 0.0F;
        float zArriba = 0.0F;
        xArriba = this.xUp - this.xPos;
        yArriba = this.yUp - this.yPos;
        zArriba = this.zUp - this.zPos;
        vlen = Matrix.length(xArriba, yArriba, zArriba);
        xArriba /= vlen;
        yArriba /= vlen;
        zArriba /= vlen;
        float xRight = 0.0F;
        float yRight = 0.0F;
        float zRight = 0.0F;
        xRight = yLook * zArriba - zLook * yArriba;
        yRight = zLook * xArriba - xLook * zArriba;
        zRight = xLook * yArriba - yLook * xArriba;
        vlen = Matrix.length(xRight, yRight, zRight);
        xRight /= vlen;
        yRight /= vlen;
        zRight /= vlen;
        float xSky = 0.0F;
        float ySky = 0.0F;
        float zSky = 0.0F;
        xSky = yRight * zLook - zRight * yLook;
        ySky = zRight * xLook - xRight * zLook;
        zSky = xRight * yLook - yRight * xLook;
        vlen = Matrix.length(xSky, ySky, zSky);
        xSky /= vlen;
        ySky /= vlen;
        zSky /= vlen;
        this.UpdateCamera(xSky, ySky, zSky, dX);
    }

    public void RotateCamera(float AngleDir, float xSpeed, float ySpeed, float zSpeed) {
        float xNewLookDirection = 0.0F;
        float yNewLookDirection = 0.0F;
        float zNewLookDirection = 0.0F;
        float xLookDirection = 0.0F;
        float yLookDirection = 0.0F;
        float zLookDirection = 0.0F;
        float CosineAngle = 0.0F;
        float SineAngle = 0.0F;
        CosineAngle = (float)Math.cos((double)AngleDir);
        SineAngle = (float)Math.sin((double)AngleDir);
        xLookDirection = this.xView - this.xPos;
        yLookDirection = this.yView - this.yPos;
        zLookDirection = this.zView - this.zPos;
        float dp = 1.0F / (float)Math.sqrt((double)(xLookDirection * xLookDirection + yLookDirection * yLookDirection + zLookDirection * zLookDirection));
        xLookDirection *= dp;
        yLookDirection *= dp;
        zLookDirection *= dp;
        xNewLookDirection = (CosineAngle + (1.0F - CosineAngle) * xSpeed) * xLookDirection;
        xNewLookDirection += ((1.0F - CosineAngle) * xSpeed * ySpeed - zSpeed * SineAngle) * yLookDirection;
        xNewLookDirection += ((1.0F - CosineAngle) * xSpeed * zSpeed + ySpeed * SineAngle) * zLookDirection;
        yNewLookDirection = ((1.0F - CosineAngle) * xSpeed * ySpeed + zSpeed * SineAngle) * xLookDirection;
        yNewLookDirection += (CosineAngle + (1.0F - CosineAngle) * ySpeed) * yLookDirection;
        yNewLookDirection += ((1.0F - CosineAngle) * ySpeed * zSpeed - xSpeed * SineAngle) * zLookDirection;
        zNewLookDirection = ((1.0F - CosineAngle) * xSpeed * zSpeed - ySpeed * SineAngle) * xLookDirection;
        zNewLookDirection += ((1.0F - CosineAngle) * ySpeed * zSpeed + xSpeed * SineAngle) * yLookDirection;
        zNewLookDirection += (CosineAngle + (1.0F - CosineAngle) * zSpeed) * zLookDirection;
        this.xView = this.xPos + xNewLookDirection;
        this.yView = this.yPos + yNewLookDirection;
        this.zView = this.zPos + zNewLookDirection;
    }

    public void Rotate(float incX, float incY) {
        this.RotateByMouse(10.0F + incX, 10.0F + incY, 10.0F, 10.0F);
    }

    void RotateByMouse(float mousePosX, float mousePosY, float midX, float midY) {
        float yDirection = 0.0F;
        float yRotation = 0.0F;
        if (mousePosX != midX || mousePosY != midY) {
            yDirection = (midX - mousePosX) / 1.0F;
            yRotation = (midY - mousePosY) / 1.0F;
            this.currentRotationAngle -= yRotation;
            if (this.currentRotationAngle > 1.5F) {
                this.currentRotationAngle = 1.5F;
            } else if (this.currentRotationAngle < -1.5F) {
                this.currentRotationAngle = -1.5F;
            } else {
                float xAxis = 0.0F;
                float yAxis = 0.0F;
                float zAxis = 0.0F;
                float xDir = 0.0F;
                float yDir = 0.0F;
                float zDir = 0.0F;
                xDir = this.xView - this.xPos;
                yDir = this.yView - this.yPos;
                zDir = this.zView - this.zPos;
                xAxis = yDir * this.zUp - zDir * this.yUp;
                yAxis = zDir * this.xUp - xDir * this.zUp;
                zAxis = xDir * this.yUp - yDir * this.xUp;
                float len = 1.0F / (float)Math.sqrt((double)(xAxis * xAxis + yAxis * yAxis + zAxis * zAxis));
                xAxis *= len;
                yAxis *= len;
                zAxis *= len;
                this.RotateCamera(yRotation, xAxis, yAxis, zAxis);
                this.RotateCamera(yDirection, 0.0F, 1.0F, 0.0F);
            }
        }
    }

    public synchronized void translateCamera(float dX, float dY) {
        if (dX != 0.0F || dY != 0.0F) {
            this.translateCameraImpl(dX, dY);
            this.lastAction = new Object[]{"translate", dX, dY};
        }
    }

    public void translateCameraImpl(float dX, float dY) {
        float xLook = 0.0F;
        float yLook = 0.0F;
        float zLook = 0.0F;
        xLook = this.xView - this.xPos;
        yLook = this.yView - this.yPos;
        zLook = this.zView - this.zPos;
        float vlen = Matrix.length(xLook, yLook, zLook);
        xLook /= vlen;
        yLook /= vlen;
        zLook /= vlen;
        float xArriba = 0.0F;
        float yArriba = 0.0F;
        float zArriba = 0.0F;
        xArriba = this.xUp - this.xPos;
        yArriba = this.yUp - this.yPos;
        zArriba = this.zUp - this.zPos;
        vlen = Matrix.length(xArriba, yArriba, zArriba);
        xArriba /= vlen;
        yArriba /= vlen;
        zArriba /= vlen;
        float xRight = 0.0F;
        float yRight = 0.0F;
        float zRight = 0.0F;
        xRight = yLook * zArriba - zLook * yArriba;
        yRight = zLook * xArriba - xLook * zArriba;
        zRight = xLook * yArriba - yLook * xArriba;
        vlen = Matrix.length(xRight, yRight, zRight);
        xRight /= vlen;
        yRight /= vlen;
        zRight /= vlen;
        xArriba = yRight * zLook - zRight * yLook;
        yArriba = zRight * xLook - xRight * zLook;
        zArriba = xRight * yLook - yRight * xLook;
        vlen = Matrix.length(xArriba, yArriba, zArriba);
        xArriba /= vlen;
        yArriba /= vlen;
        zArriba /= vlen;
        float[] coordinates = new float[]{this.xPos, this.yPos, this.zPos, 1.0F, this.xView, this.yView, this.zView, 1.0F, this.xUp, this.yUp, this.zUp, 1.0F};
        if (dX != 0.0F && dY != 0.0F) {
            xRight *= dY;
            yRight *= dY;
            zRight *= dY;
            xArriba *= dX;
            yArriba *= dX;
            zArriba *= dX;
            float rotX = xRight + xArriba;
            float rotY = yRight + yArriba;
            float rotZ = zRight + zArriba;
            vlen = Matrix.length(rotX, rotY, rotZ);
            rotX /= vlen;
            rotY /= vlen;
            rotZ /= vlen;
            createRotationMatrixAroundVector(this.buffer, 24, vlen, rotX, rotY, rotZ);
        } else if (dX != 0.0F) {
            createRotationMatrixAroundVector(this.buffer, 24, dX, xArriba, yArriba, zArriba);
        } else {
            createRotationMatrixAroundVector(this.buffer, 24, dY, xRight, yRight, zRight);
        }

        multiplyMMV(this.buffer, 0, this.buffer, 24, coordinates, 0);
        if (!this.isOutOfBounds(this.buffer)) {
            this.xPos = this.buffer[0] / this.buffer[3];
            this.yPos = this.buffer[1] / this.buffer[3];
            this.zPos = this.buffer[2] / this.buffer[3];
            this.xView = this.buffer[4] / this.buffer[7];
            this.yView = this.buffer[5] / this.buffer[7];
            this.zView = this.buffer[6] / this.buffer[7];
            this.xUp = this.buffer[8] / this.buffer[11];
            this.yUp = this.buffer[9] / this.buffer[11];
            this.zUp = this.buffer[10] / this.buffer[11];
            this.setChanged(true);
        }
    }

    public String locationToString() {
        return this.xPos + "," + this.yPos + "," + this.zPos;
    }

    public String ToStringVector() {
        return this.xPos + "," + this.yPos + "," + this.zPos + " ; " + this.xView + "," + this.yView + "," + this.zView + " ; " + this.xUp + "," + this.yUp + "," + this.zUp;
    }

    public float[] getVectors() {
        return new float[]{this.xPos, this.yPos, this.zPos, 1.0F, this.xView, this.yView, this.yView, 1.0F, this.xUp, this.yUp, this.zUp, 1.0F};
    }

    public static void createRotationMatrixAroundVector(float[] matrix, int offset, float angle, float x, float y, float z) {
        float cos = (float)Math.cos((double)angle);
        float sin = (float)Math.sin((double)angle);
        float cos_1 = 1.0F - cos;
        matrix[offset + 0] = cos_1 * x * x + cos;
        matrix[offset + 1] = cos_1 * x * y - z * sin;
        matrix[offset + 2] = cos_1 * z * x + y * sin;
        matrix[offset + 3] = 0.0F;
        matrix[offset + 4] = cos_1 * x * y + z * sin;
        matrix[offset + 5] = cos_1 * y * y + cos;
        matrix[offset + 6] = cos_1 * y * z - x * sin;
        matrix[offset + 7] = 0.0F;
        matrix[offset + 8] = cos_1 * z * x - y * sin;
        matrix[offset + 9] = cos_1 * y * z + x * sin;
        matrix[offset + 10] = cos_1 * z * z + cos;
        matrix[offset + 11] = 0.0F;
        matrix[offset + 12] = 0.0F;
        matrix[offset + 13] = 0.0F;
        matrix[offset + 14] = 0.0F;
        matrix[offset + 15] = 1.0F;
    }

    public static void multiplyMMV(float[] result, int retOffset, float[] matrix, int matOffet, float[] vector4Matrix, int vecOffset) {
        for(int i = 0; i < vector4Matrix.length / 4; ++i) {
            Matrix.multiplyMV(result, retOffset + i * 4, matrix, matOffet, vector4Matrix, vecOffset + i * 4);
        }

    }

    public float[] getLocationVector() {
        return new float[]{this.xPos, this.yPos, this.zPos, 1.0F};
    }

    public float[] getLocationViewVector() {
        return new float[]{this.xView, this.yView, this.zView, 1.0F};
    }

    public float[] getLocationUpVector() {
        return new float[]{this.xUp, this.yUp, this.zUp, 1.0F};
    }

    public String intLocationToString() {
        return this.xPos + "," + this.yPos + "," + this.zPos;
    }

    public boolean hasChanged() {
        return this.changed;
    }

    public void setChanged(boolean changed) {
        this.changed = changed;
    }

    public String toString() {
        return "Camera [xPos=" + this.xPos + ", yPos=" + this.yPos + ", zPos=" + this.zPos + ", xView=" + this.xView + ", yView=" + this.yView + ", zView=" + this.zView + ", xUp=" + this.xUp + ", yUp=" + this.yUp + ", zUp=" + this.zUp + "]";
    }

    public synchronized void Rotate(float rotViewerZ) {
        if (rotViewerZ != 0.0F) {
            this.RotateImpl(rotViewerZ);
            this.lastAction = new Object[]{"rotate", rotViewerZ};
        }
    }

    public void RotateImpl(float rotViewerZ) {
        if (Float.isNaN(rotViewerZ)) {
            Log.w("Rot", "NaN");
        } else {
            float xLook = this.xView - this.xPos;
            float yLook = this.yView - this.yPos;
            float zLook = this.zView - this.zPos;
            float vlen = Matrix.length(xLook, yLook, zLook);
            xLook /= vlen;
            yLook /= vlen;
            zLook /= vlen;
            createRotationMatrixAroundVector(this.buffer, 24, rotViewerZ, xLook, yLook, zLook);
            float[] coordinates = new float[]{this.xPos, this.yPos, this.zPos, 1.0F, this.xView, this.yView, this.zView, 1.0F, this.xUp, this.yUp, this.zUp, 1.0F};
            multiplyMMV(this.buffer, 0, this.buffer, 24, coordinates, 0);
            this.xPos = this.buffer[0];
            this.yPos = this.buffer[1];
            this.zPos = this.buffer[2];
            this.xView = this.buffer[4];
            this.yView = this.buffer[5];
            this.zView = this.buffer[6];
            this.xUp = this.buffer[8];
            this.yUp = this.buffer[9];
            this.zUp = this.buffer[10];
            this.setChanged(true);
        }
    }
}
