//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.collada.entities;

import java.util.ArrayList;
import java.util.List;

public class KeyFrameData {
    public final float time;
    public final List<JointTransformData> jointTransforms = new ArrayList();

    public KeyFrameData(float time) {
        this.time = time;
    }

    public void addJointTransform(JointTransformData transform) {
        this.jointTransforms.add(transform);
    }
}
