//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.model;

import android.opengl.Matrix;
import com.jfp.engine.android_3d_model_engine.animation.Animation;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.Joint;
import java.nio.FloatBuffer;

public class AnimatedModel extends Object3DData {
    private Joint rootJoint;
    private int jointCount;
    private int boneCount;
    private FloatBuffer jointIds;
    private FloatBuffer vertexWeigths;
    private Animation animation;
    private float[][] jointMatrices;

    public AnimatedModel(FloatBuffer vertexArrayBuffer) {
        super(vertexArrayBuffer);
    }

    public AnimatedModel setRootJoint(Joint rootJoint, int jointCount, int boneCount, boolean recalculateInverseBindTransforms) {
        this.rootJoint = rootJoint;
        this.jointCount = jointCount;
        this.boneCount = boneCount;
        float[] parentTransform = new float[16];
        Matrix.setIdentityM(parentTransform, 0);
        rootJoint.calcInverseBindTransform(parentTransform, recalculateInverseBindTransforms);
        this.jointMatrices = new float[boneCount][16];
        return this;
    }

    public int getJointCount() {
        return this.jointCount;
    }

    public int getBoneCount() {
        return this.boneCount;
    }

    public AnimatedModel setJointCount(int jointCount) {
        this.jointCount = jointCount;
        return this;
    }

    public AnimatedModel setJointIds(FloatBuffer jointIds) {
        this.jointIds = jointIds;
        return this;
    }

    public FloatBuffer getJointIds() {
        return this.jointIds;
    }

    public AnimatedModel setVertexWeights(FloatBuffer vertexWeigths) {
        this.vertexWeigths = vertexWeigths;
        return this;
    }

    public FloatBuffer getVertexWeights() {
        return this.vertexWeigths;
    }

    public AnimatedModel doAnimation(Animation animation) {
        this.animation = animation;
        return this;
    }

    public Animation getAnimation() {
        return this.animation;
    }

    public Joint getRootJoint() {
        return this.rootJoint;
    }

    public float[][] getJointTransforms() {
        this.addJointsToArray(this.rootJoint, this.jointMatrices);
        return this.jointMatrices;
    }

    private void addJointsToArray(Joint headJoint, float[][] jointMatrices) {
        if (headJoint.getIndex() >= 0) {
            jointMatrices[headJoint.getIndex()] = headJoint.getAnimatedTransform();
        }

        for(int i = 0; i < headJoint.getChildren().size(); ++i) {
            Joint childJoint = (Joint)headJoint.getChildren().get(i);
            this.addJointsToArray(childJoint, jointMatrices);
        }

    }
}
