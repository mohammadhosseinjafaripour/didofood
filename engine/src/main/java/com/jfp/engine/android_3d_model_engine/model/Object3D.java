//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.model;

public interface Object3D {
    int COORDS_PER_VERTEX = 3;
    int VERTEX_STRIDE = 12;
    float[] DEFAULT_COLOR = new float[]{1.0F, 1.0F, 1.0F, 1.0F};

    void draw(Object3DData var1, float[] var2, float[] var3, int var4, float[] var5);

    void draw(Object3DData var1, float[] var2, float[] var3, int var4, int var5, int var6, float[] var7);
}
