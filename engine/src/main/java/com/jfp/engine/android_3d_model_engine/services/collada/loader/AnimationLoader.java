//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.collada.loader;

import android.opengl.Matrix;
import android.util.Log;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.AnimationData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.JointTransformData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.KeyFrameData;
import com.jfp.engine.util.xml.XmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

public class AnimationLoader {
    private XmlNode animationData;
    private XmlNode jointHierarchy;

    public AnimationLoader(XmlNode animationData, XmlNode jointHierarchy) {
        this.animationData = animationData;
        this.jointHierarchy = jointHierarchy;
    }

    public AnimationData extractAnimation() {
        String rootNode = this.findRootJointName();
        TreeSet<Float> times = this.getKeyTimes();
        Log.i("AnimationLoader", "Key times: (" + times.size() + "): " + times);
        float duration = (Float)times.last();
        Log.i("AnimationLoader", "Duration: " + duration);
        List<Float> keyTimes = new ArrayList(times);
        KeyFrameData[] keyFrames = this.initKeyFrames(keyTimes);
        List<XmlNode> animationNodes = this.animationData.getChildren("animation");
        Log.i("AnimationLoader", "Animations: " + animationNodes.size());

        XmlNode animationNode;
        for(Iterator var7 = animationNodes.iterator(); var7.hasNext(); this.loadJointTransforms(keyTimes, keyFrames, animationNode, rootNode)) {
            animationNode = (XmlNode)var7.next();
            if (animationNode.getChild("animation") != null) {
                animationNode = animationNode.getChild("animation");
            }
        }

        return new AnimationData(duration, keyFrames);
    }

    private TreeSet<Float> getKeyTimes() {
        TreeSet<Float> ret = new TreeSet();
        Iterator var2 = this.animationData.getChildren("animation").iterator();

        while(var2.hasNext()) {
            XmlNode animation = (XmlNode)var2.next();
            if (animation.getChild("animation") != null) {
                animation = animation.getChild("animation");
            }

            XmlNode timeData = animation.getChild("source").getChild("float_array");
            String[] rawTimes = timeData.getData().trim().split("\\s+");

            for(int i = 0; i < rawTimes.length; ++i) {
                ret.add(Float.parseFloat(rawTimes[i]));
            }
        }

        return ret;
    }

    private KeyFrameData[] initKeyFrames(List<Float> times) {
        KeyFrameData[] frames = new KeyFrameData[times.size()];
        int i = 0;

        Float time;
        for(Iterator var4 = times.iterator(); var4.hasNext(); frames[i++] = new KeyFrameData(time)) {
            time = (Float)var4.next();
        }

        return frames;
    }

    private void loadJointTransforms(List<Float> keyTimes, KeyFrameData[] frames, XmlNode animationNode, String rootNodeId) {
        String[] channel = this.getChannel(animationNode);
        String jointNameId = channel[0];
        String transform = channel[1];
        String dataId = this.getDataId(animationNode);
        String timeId = this.getTimeId(animationNode);

        try {
            XmlNode timeData = animationNode.getChildWithAttribute("source", "id", timeId);
            String[] rawTimes = timeData.getChild("float_array").getData().trim().split("\\s+");
            XmlNode transformData = animationNode.getChildWithAttribute("source", "id", dataId);
            String[] rawData = transformData.getChild("float_array").getData().trim().split("\\s+");
            XmlNode technique_common = transformData.getChild("technique_common");
            XmlNode accessor = technique_common.getChild("accessor");
            if (accessor.getAttribute("stride").equals("16")) {
                this.processTransforms(jointNameId, rawTimes, rawData, keyTimes, frames, jointNameId.equals(rootNodeId));
            } else if (accessor.getAttribute("stride").equals("2")) {
                this.processXYTransforms(jointNameId, rawTimes, rawData, keyTimes, frames, jointNameId.equals(rootNodeId));
            } else if (accessor.getAttribute("stride").equals("1")) {
                if (accessor.getChildWithAttribute("param", "name", "X") != null) {
                    this.processXTransforms(jointNameId, rawTimes, rawData, keyTimes, frames, jointNameId.equals(rootNodeId));
                } else if (accessor.getChildWithAttribute("param", "name", "Z") != null) {
                    this.processZTransforms(jointNameId, rawTimes, rawData, keyTimes, frames, jointNameId.equals(rootNodeId));
                } else if (transform.equals("rotationZ.ANGLE")) {
                    this.processRotationZTransforms(jointNameId, rawTimes, rawData, keyTimes, frames, jointNameId.equals(rootNodeId));
                }
            }

            Log.d("AnimationLoader", "Animation (key frames: " + rawTimes.length + ") " + jointNameId);
        } catch (Exception var16) {
            Log.e("AnimationLoader", "Problem loading animation for joint '" + jointNameId + "' with source '" + dataId + "'", var16);
            throw new RuntimeException(var16);
        }
    }

    private String getDataId(XmlNode jointData) {
        XmlNode node = jointData.getChild("sampler").getChildWithAttribute("input", "semantic", "OUTPUT");
        return node.getAttribute("source").substring(1);
    }

    private String getTimeId(XmlNode jointData) {
        XmlNode node = jointData.getChild("sampler").getChildWithAttribute("input", "semantic", "INPUT");
        return node.getAttribute("source").substring(1);
    }

    private String[] getChannel(XmlNode jointData) {
        XmlNode channelNode = jointData.getChild("channel");
        String data = channelNode.getAttribute("target");
        return data.split("/");
    }

    private void processTransforms(String jointName, String[] rawTimes, String[] rawData, List<Float> keyTimes, KeyFrameData[] keyFrames, boolean root) {
        float[] matrixData = new float[16];

        for(int i = 0; i < rawTimes.length; ++i) {
            Float keyTime = Float.parseFloat(rawTimes[i]);

            for(int j = 0; j < 16; ++j) {
                matrixData[j] = Float.parseFloat(rawData[i * 16 + j]);
            }

            float[] transpose = new float[16];
            Matrix.transposeM(transpose, 0, matrixData, 0);
            int keyFrameIndex = keyTimes.indexOf(keyTime);
            keyFrames[keyFrameIndex].addJointTransform(new JointTransformData(jointName, transpose));
        }

    }

    private void processXYTransforms(String jointName, String[] rawTimes, String[] rawData, List<Float> keyTimes, KeyFrameData[] keyFrames, boolean root) {
        for(int i = 0; i < rawTimes.length; ++i) {
            Float keyTime = Float.parseFloat(rawTimes[i]);
            float[] matrixData = new float[16];
            Matrix.setIdentityM(matrixData, 0);
            Matrix.translateM(matrixData, 0, matrixData, 0, Float.parseFloat(rawData[i * 2 + 0]), Float.parseFloat(rawData[i * 2 + 1]), 0.0F);
            keyFrames[keyTimes.indexOf(keyTime)].addJointTransform(new JointTransformData(jointName, matrixData));
        }

    }

    private void processXTransforms(String jointName, String[] rawTimes, String[] rawData, List<Float> keyTimes, KeyFrameData[] keyFrames, boolean root) {
        for(int i = 0; i < rawTimes.length; ++i) {
            Float keyTime = Float.parseFloat(rawTimes[i]);
            float[] matrixData = new float[16];
            Matrix.setIdentityM(matrixData, 0);
            Matrix.translateM(matrixData, 0, matrixData, 0, Float.parseFloat(rawData[i]), 0.0F, 0.0F);
            keyFrames[keyTimes.indexOf(keyTime)].addJointTransform(new JointTransformData(jointName, matrixData));
        }

    }

    private void processZTransforms(String jointName, String[] rawTimes, String[] rawData, List<Float> keyTimes, KeyFrameData[] keyFrames, boolean root) {
        for(int i = 0; i < rawTimes.length; ++i) {
            Float keyTime = Float.parseFloat(rawTimes[i]);
            float[] matrixData = new float[16];
            Matrix.setIdentityM(matrixData, 0);
            Matrix.translateM(matrixData, 0, matrixData, 0, 0.0F, 0.0F, Float.parseFloat(rawData[i]));
            keyFrames[keyTimes.indexOf(keyTime)].addJointTransform(new JointTransformData(jointName, matrixData));
        }

    }

    private void processRotationZTransforms(String jointName, String[] rawTimes, String[] rawData, List<Float> keyTimes, KeyFrameData[] keyFrames, boolean root) {
        for(int i = 0; i < rawTimes.length; ++i) {
            Float keyTime = Float.parseFloat(rawTimes[i]);
            float[] matrixData = new float[16];
            Matrix.setIdentityM(matrixData, 0);
            Matrix.rotateM(matrixData, 0, matrixData, 0, Float.parseFloat(rawData[i]), 0.0F, 1.0F, 0.0F);
            keyFrames[keyTimes.indexOf(keyTime)].addJointTransform(new JointTransformData(jointName, matrixData));
        }

    }

    private String findRootJointName() {
        XmlNode skeleton = this.jointHierarchy.getChild("visual_scene").getChildWithAttribute("node", "id", "Armature");
        if (skeleton == null) {
            skeleton = this.jointHierarchy.getChild("visual_scene").getChildWithAttribute("node", "type", "JOINT");
        }

        return skeleton.getChild("node").getAttribute("id");
    }
}
