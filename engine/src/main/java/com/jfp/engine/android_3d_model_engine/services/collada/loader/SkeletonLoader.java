//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.collada.loader;

import android.opengl.Matrix;
import android.util.Log;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.JointData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.SkeletonData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.SkinningData;
import com.jfp.engine.util.math.Math3DUtils;
import com.jfp.engine.util.xml.XmlNode;
import java.util.Iterator;
import java.util.List;

public class SkeletonLoader {
    private final XmlNode visualScene;
    private final SkinningData skinningData;
    private List<String> boneOrder;
    private int jointCount = 0;

    public SkeletonLoader(XmlNode visualSceneNode, SkinningData skinningData) {
        this.visualScene = visualSceneNode.getChild("visual_scene");
        this.skinningData = skinningData;
        this.boneOrder = skinningData.jointOrder;
    }

    public SkeletonData extractBoneData() {
        XmlNode headNode = this.visualScene.getChildWithAttribute("node", "type", "JOINT");
        if (headNode == null) {
            headNode = this.visualScene.getChildWithAttribute("node", "id", "Armature");
        }

        JointData headJoint = this.loadJointData(headNode);
        if (this.jointCount != this.boneOrder.size()) {
            Log.i("SkeletonLoader", "jointCount != boneOrder: " + this.jointCount + " != " + this.boneOrder.size());
        }

        return new SkeletonData(this.jointCount, this.boneOrder.size(), headJoint);
    }

    private JointData loadJointData(XmlNode jointNode) {
        JointData joint = this.extractMainJointData(jointNode);
        Iterator var3 = jointNode.getChildren("node").iterator();

        while(var3.hasNext()) {
            XmlNode childNode = (XmlNode)var3.next();
            joint.addChild(this.loadJointData(childNode));
        }

        return joint;
    }

    private JointData extractMainJointData(XmlNode jointNode) {
        String nameId = jointNode.getAttribute("id");
        int index = this.boneOrder.indexOf(nameId);
        XmlNode jointMatrix = jointNode.getChild("matrix");
        float[] matrix = new float[16];
        float[] inverseBindMatrix;
        if (jointMatrix != null) {
            inverseBindMatrix = Math3DUtils.parseFloat(jointMatrix.getData().trim().split("\\s+"));
            Matrix.transposeM(matrix, 0, inverseBindMatrix, 0);
        } else {
            Matrix.setIdentityM(matrix, 0);
            XmlNode translateNode = jointNode.getChild("translate");
            float[] translate = Math3DUtils.parseFloat(translateNode.getData().trim().split("\\s+"));
            Matrix.translateM(matrix, 0, translate[0], translate[1], translate[2]);
            Iterator var8 = jointNode.getChildren("rotate").iterator();

            while(var8.hasNext()) {
                XmlNode rotateNode = (XmlNode)var8.next();
                float[] rotate = Math3DUtils.parseFloat(rotateNode.getData().trim().split("\\s+"));
                Matrix.rotateM(matrix, 0, rotate[3], rotate[0], rotate[1], rotate[2]);
            }

            XmlNode scaleNode = jointNode.getChild("scale");
            float[] scale = Math3DUtils.parseFloat(scaleNode.getData().trim().split("\\s+"));
            Matrix.scaleM(matrix, 0, scale[0], scale[1], scale[2]);
        }

        ++this.jointCount;
        inverseBindMatrix = null;
        if (index >= 0 && this.skinningData.inverseBindMatrix != null) {
            inverseBindMatrix = new float[16];
            Matrix.transposeM(inverseBindMatrix, 0, this.skinningData.inverseBindMatrix, index * 16);
        }

        return new JointData(index, nameId, matrix, inverseBindMatrix);
    }
}
