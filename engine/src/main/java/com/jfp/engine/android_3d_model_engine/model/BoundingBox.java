//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.model;

import android.opengl.Matrix;
import java.nio.FloatBuffer;

public final class BoundingBox {
    private final String id;
    private final float xMin;
    private final float xMax;
    private final float yMin;
    private final float yMax;
    private final float zMin;
    private final float zMax;
    private final float[] min;
    private final float[] max;

    public static BoundingBox create(String id, FloatBuffer vertexBuffer, float[] modelMatrix) {
        float xMin = 3.4028235E38F;
        float xMax = -3.4028235E38F;
        float yMin = 3.4028235E38F;
        float yMax = -3.4028235E38F;
        float zMin = 3.4028235E38F;
        float zMax = -3.4028235E38F;
        vertexBuffer = vertexBuffer.asReadOnlyBuffer();
        vertexBuffer.position(0);

        while(vertexBuffer.hasRemaining()) {
            float vertexx = vertexBuffer.get();
            float vertexy = vertexBuffer.get();
            float vertexz = vertexBuffer.get();
            if (vertexx < xMin) {
                xMin = vertexx;
            }

            if (vertexx > xMax) {
                xMax = vertexx;
            }

            if (vertexy < yMin) {
                yMin = vertexy;
            }

            if (vertexy > yMax) {
                yMax = vertexy;
            }

            if (vertexz < zMin) {
                zMin = vertexz;
            }

            if (vertexz > zMax) {
                zMax = vertexz;
            }
        }

        float[] min = new float[]{xMin, yMin, zMin, 1.0F};
        float[] max = new float[]{xMax, yMax, zMax, 1.0F};
        Matrix.multiplyMV(min, 0, modelMatrix, 0, min, 0);
        Matrix.multiplyMV(max, 0, modelMatrix, 0, max, 0);
        return new BoundingBox(id, min[0], max[0], min[1], max[1], min[2], max[2]);
    }

    public BoundingBox(String id, float xMin, float xMax, float yMin, float yMax, float zMin, float zMax) {
        this.id = id;
        this.xMin = xMin;
        this.xMax = xMax;
        this.yMin = yMin;
        this.yMax = yMax;
        this.zMin = zMin;
        this.zMax = zMax;
        this.min = new float[]{xMin, yMin, zMin, 1.0F};
        this.max = new float[]{xMax, yMax, zMax, 1.0F};
    }

    public float[] getMin() {
        return this.min;
    }

    public float[] getMax() {
        return this.max;
    }

    public float getxMin() {
        return this.xMin;
    }

    public float getxMax() {
        return this.xMax;
    }

    public float getyMin() {
        return this.yMin;
    }

    public float getyMax() {
        return this.yMax;
    }

    public float getzMin() {
        return this.zMin;
    }

    public float getzMax() {
        return this.zMax;
    }

    public float[] getCenter() {
        return new float[]{(this.xMax + this.xMin) / 2.0F, (this.yMax + this.yMin) / 2.0F, (this.zMax + this.zMin) / 2.0F};
    }

    public boolean insideBounds(float x, float y, float z) {
        return !this.outOfBound(x, y, z);
    }

    public boolean outOfBound(float x, float y, float z) {
        if (x > this.getxMax()) {
            return true;
        } else if (x < this.getxMin()) {
            return true;
        } else if (y < this.getyMin()) {
            return true;
        } else if (y > this.getyMax()) {
            return true;
        } else if (z < this.getzMin()) {
            return true;
        } else {
            return z > this.getzMax();
        }
    }

    public String toString() {
        return "BoundingBoxBuilder{id='" + this.id + '\'' + ", xMin=" + this.xMin + ", xMax=" + this.xMax + ", yMin=" + this.yMin + ", yMax=" + this.yMax + ", zMin=" + this.zMin + ", zMax=" + this.zMax + '}';
    }
}
