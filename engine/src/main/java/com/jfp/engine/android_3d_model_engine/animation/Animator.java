//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.animation;

import android.opengl.Matrix;
import android.os.SystemClock;
import android.util.Log;
import com.jfp.engine.android_3d_model_engine.model.AnimatedModel;
import com.jfp.engine.android_3d_model_engine.model.Object3DData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.Joint;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class Animator {
    private float animationTime = 0.0F;
    private final float[] IDENTITY_MATRIX = new float[16];
    private float speed = 1.0F;
    private final Map<String, float[]> cache = new HashMap();

    public Animator() {
        Matrix.setIdentityM(this.IDENTITY_MATRIX, 0);
    }

    public void update(Object3DData obj) {
        if (obj instanceof AnimatedModel) {
            AnimatedModel animatedModel = (AnimatedModel)obj;
            if (animatedModel.getAnimation() != null) {
                this.initAnimation(animatedModel);
                this.increaseAnimationTime((AnimatedModel)obj);
                Map<String, float[]> currentPose = this.calculateCurrentAnimationPose(animatedModel);
                this.applyPoseToJoints(currentPose, animatedModel.getRootJoint(), this.IDENTITY_MATRIX, 0);
            }
        }
    }

    private void initAnimation(AnimatedModel animatedModel) {
        if (!animatedModel.getAnimation().isInitialized()) {
            KeyFrame[] keyFrames = animatedModel.getAnimation().getKeyFrames();
            Log.i("Animator", "Initializing " + animatedModel.getId() + ". " + keyFrames.length + " key frames...");

            label36:
            for(int i = 0; i < keyFrames.length; ++i) {
                int j = (i + 1) % keyFrames.length;
                KeyFrame keyFramePrevious = keyFrames[i];
                KeyFrame keyFrameNext = keyFrames[j];
                Map<String, JointTransform> jointTransforms = keyFramePrevious.getJointKeyFrames();
                Iterator var8 = jointTransforms.entrySet().iterator();

                while(true) {
                    String jointId;
                    do {
                        if (!var8.hasNext()) {
                            continue label36;
                        }

                        Entry<String, JointTransform> transform = (Entry)var8.next();
                        jointId = (String)transform.getKey();
                    } while(keyFrameNext.getJointKeyFrames().containsKey(jointId));

                    JointTransform keyFramePreviousTransform = (JointTransform)keyFramePrevious.getJointKeyFrames().get(jointId);
                    int k = (j + 1) % keyFrames.length;

                    JointTransform keyFrameNextTransform;
                    KeyFrame keyFrameNextNext;
                    do {
                        keyFrameNextNext = keyFrames[k];
                        keyFrameNextTransform = (JointTransform)keyFrameNextNext.getJointKeyFrames().get(jointId);
                        k = (k + 1) % keyFrames.length;
                    } while(keyFrameNextTransform == null);

                    this.animationTime = keyFrameNext.getTimeStamp();
                    float progression = this.calculateProgression(keyFramePrevious, keyFrameNextNext);
                    JointTransform missingFrameTransform = JointTransform.interpolate(keyFramePreviousTransform, keyFrameNextTransform, progression);
                    keyFrameNext.getJointKeyFrames().put(jointId, missingFrameTransform);
                    Log.i("Animator", "Added missing key transform for " + jointId);
                }
            }

            animatedModel.getAnimation().setInitialized(true);
            Log.i("Animator", "Initialized " + animatedModel.getId() + ". " + keyFrames.length + " key frames");
        }
    }

    private void increaseAnimationTime(AnimatedModel obj) {
        this.animationTime = (float)SystemClock.uptimeMillis() / 1000.0F * this.speed;
        this.animationTime %= obj.getAnimation().getLength();
    }

    private Map<String, float[]> calculateCurrentAnimationPose(AnimatedModel obj) {
        KeyFrame[] frames = this.getPreviousAndNextFrames(obj);
        float progression = this.calculateProgression(frames[0], frames[1]);
        return this.interpolatePoses(frames[0], frames[1], progression);
    }

    private void applyPoseToJoints(Map<String, float[]> currentPose, Joint joint, float[] parentTransform, int limit) {
        float[] currentTransform = (float[])this.cache.get(joint.getName());
        if (currentTransform == null) {
            currentTransform = new float[16];
            this.cache.put(joint.getName(), currentTransform);
        }

        if (limit <= 0) {
            if (currentPose.get(joint.getName()) != null) {
                Matrix.multiplyMM(currentTransform, 0, parentTransform, 0, (float[])currentPose.get(joint.getName()), 0);
            } else {
                Matrix.multiplyMM(currentTransform, 0, parentTransform, 0, joint.getBindLocalTransform(), 0);
            }
        } else {
            Matrix.multiplyMM(currentTransform, 0, parentTransform, 0, joint.getBindLocalTransform(), 0);
        }

        if (joint.getIndex() >= 0) {
            Matrix.multiplyMM(joint.getAnimatedTransform(), 0, currentTransform, 0, joint.getInverseBindTransform(), 0);
        }

        for(int i = 0; i < joint.getChildren().size(); ++i) {
            Joint childJoint = (Joint)joint.getChildren().get(i);
            this.applyPoseToJoints(currentPose, childJoint, currentTransform, limit - 1);
        }

    }

    private KeyFrame[] getPreviousAndNextFrames(AnimatedModel obj) {
        KeyFrame[] allFrames = obj.getAnimation().getKeyFrames();
        KeyFrame previousFrame = allFrames[0];
        KeyFrame nextFrame = allFrames[0];

        for(int i = 1; i < allFrames.length; ++i) {
            nextFrame = allFrames[i];
            if (nextFrame.getTimeStamp() > this.animationTime) {
                break;
            }

            previousFrame = allFrames[i];
        }

        return new KeyFrame[]{previousFrame, nextFrame};
    }

    private float calculateProgression(KeyFrame previousFrame, KeyFrame nextFrame) {
        float totalTime = nextFrame.getTimeStamp() - previousFrame.getTimeStamp();
        float currentTime = this.animationTime - previousFrame.getTimeStamp();
        return currentTime / totalTime;
    }

    private Map<String, float[]> interpolatePoses(KeyFrame previousFrame, KeyFrame nextFrame, float progression) {
        Map<String, float[]> currentPose = new HashMap();
        Iterator var5 = previousFrame.getJointKeyFrames().keySet().iterator();

        while(var5.hasNext()) {
            String jointName = (String)var5.next();
            JointTransform previousTransform = (JointTransform)previousFrame.getJointKeyFrames().get(jointName);
            if (Math.signum(progression) == 0.0F) {
                currentPose.put(jointName, previousTransform.getLocalTransform());
            } else {
                float[] jointPose = (float[])this.cache.get(jointName);
                if (jointPose == null) {
                    jointPose = new float[16];
                    this.cache.put(jointName, jointPose);
                }

                float[] jointPoseRot = (float[])this.cache.get("___rotation___interpolation___");
                if (jointPoseRot == null) {
                    jointPoseRot = new float[16];
                    this.cache.put("___rotation___interpolation___", jointPoseRot);
                }

                JointTransform nextTransform = (JointTransform)nextFrame.getJointKeyFrames().get(jointName);
                JointTransform.interpolate(previousTransform, nextTransform, progression, jointPose, jointPoseRot);
                currentPose.put(jointName, jointPose);
            }
        }

        return currentPose;
    }
}
