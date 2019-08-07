//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.wavefront;

public class WavefrontLoaderTuple3 {
    private float x;
    private float y;
    private float z;

    public WavefrontLoaderTuple3(float xc, float yc, float zc) {
        this.x = xc;
        this.y = yc;
        this.z = zc;
    }

    public String toString() {
        return "( " + this.x + ", " + this.y + ", " + this.z + " )";
    }

    public void setX(float xc) {
        this.x = xc;
    }

    public float getX() {
        return this.x;
    }

    public void setY(float yc) {
        this.y = yc;
    }

    public float getY() {
        return this.y;
    }

    public void setZ(float zc) {
        this.z = zc;
    }

    public float getZ() {
        return this.z;
    }
}
