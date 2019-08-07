//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.animation;

public class Animation {
    private final float length;
    private final KeyFrame[] keyFrames;
    private boolean initialized;

    public Animation(float lengthInSeconds, KeyFrame[] frames) {
        this.keyFrames = frames;
        this.length = lengthInSeconds;
    }

    public void setInitialized(boolean initialized) {
        this.initialized = initialized;
    }

    public boolean isInitialized() {
        return this.initialized;
    }

    public float getLength() {
        return this.length;
    }

    public KeyFrame[] getKeyFrames() {
        return this.keyFrames;
    }
}
