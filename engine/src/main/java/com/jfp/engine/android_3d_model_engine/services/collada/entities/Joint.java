//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.collada.entities;

import android.opengl.Matrix;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Joint {
    private final int index;
    private final String name;
    private final float[] bindLocalTransform;
    private final List<Joint> children = new ArrayList();
    private float[] inverseBindTransform;
    private final float[] animatedTransform = new float[16];

    public Joint(int index, String name, float[] bindLocalTransform, float[] inverseBindTransform) {
        this.index = index;
        this.name = name;
        this.bindLocalTransform = bindLocalTransform;
        this.inverseBindTransform = inverseBindTransform;
    }

    public int getIndex() {
        return this.index;
    }

    public String getName() {
        return this.name;
    }

    public List<Joint> getChildren() {
        return this.children;
    }

    public float[] getBindLocalTransform() {
        return this.bindLocalTransform;
    }

    public void addChild(Joint child) {
        this.children.add(child);
    }

    public float[] getAnimatedTransform() {
        return this.animatedTransform;
    }

    public float[] getInverseBindTransform() {
        return this.inverseBindTransform;
    }

    public void calcInverseBindTransform(float[] parentBindTransform, boolean override) {
        float[] bindTransform = new float[16];
        Matrix.multiplyMM(bindTransform, 0, parentBindTransform, 0, this.bindLocalTransform, 0);
        if (this.index >= 0 && (override || this.inverseBindTransform == null)) {
            this.inverseBindTransform = new float[16];
            if (!Matrix.invertM(this.inverseBindTransform, 0, bindTransform, 0)) {
                Log.w("Joint", "Couldn't calculate inverse matrix for " + this.name);
            }
        }

        Iterator var4 = this.children.iterator();

        while(var4.hasNext()) {
            Joint child = (Joint)var4.next();
            child.calcInverseBindTransform(bindTransform, override);
        }

    }

    public Joint clone() {
        Joint ret = new Joint(this.index, this.name, (float[])this.bindLocalTransform.clone(), this.inverseBindTransform != null ? (float[])this.inverseBindTransform.clone() : null);
        Iterator var2 = this.children.iterator();

        while(var2.hasNext()) {
            Joint child = (Joint)var2.next();
            ret.addChild(child.clone());
        }

        return ret;
    }
}
