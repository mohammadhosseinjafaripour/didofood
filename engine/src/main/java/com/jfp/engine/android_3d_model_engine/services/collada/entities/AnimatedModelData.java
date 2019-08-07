//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.collada.entities;

import java.util.List;

public class AnimatedModelData {
    private final SkeletonData joints;
    private final List<MeshData> mesh;

    public AnimatedModelData(List<MeshData> mesh, SkeletonData joints) {
        this.joints = joints;
        this.mesh = mesh;
    }

    public SkeletonData getJointsData() {
        return this.joints;
    }

    public List<MeshData> getMeshData() {
        return this.mesh;
    }
}
