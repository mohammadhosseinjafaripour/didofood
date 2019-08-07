//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.collada.loader;

import android.opengl.Matrix;
import android.util.Log;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.SkinningData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.VertexSkinData;
import com.jfp.engine.util.math.Math3DUtils;
import com.jfp.engine.util.xml.XmlNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class SkinLoader {
    private final XmlNode controllersNode;
    private XmlNode skinningData;
    private final int maxWeights;

    public SkinLoader(XmlNode controllersNode, int maxWeights) {
        this.maxWeights = maxWeights;
        this.controllersNode = controllersNode;
    }

    public Map<String, SkinningData> extractSkinData() {
        Map<String, SkinningData> ret = new HashMap();

        String source;
        float[] bindShapeMatrix;
        List vertexWeights;
        float[] inverseBindMatrix;
        List jointsList;
        for(Iterator var2 = this.controllersNode.getChildren("controller").iterator(); var2.hasNext(); ret.put(source, new SkinningData(bindShapeMatrix, jointsList, vertexWeights, inverseBindMatrix))) {
            XmlNode controller = (XmlNode)var2.next();
            XmlNode skinningDataNode = controller.getChild("skin");
            this.skinningData = skinningDataNode;
            source = this.skinningData.getAttribute("source").substring(1);
            bindShapeMatrix = new float[16];
            Matrix.setIdentityM(bindShapeMatrix, 0);
            XmlNode bindShapeMatrixNode = this.skinningData.getChild("bind_shape_matrix");
            if (bindShapeMatrixNode != null) {
                float[] temp = Math3DUtils.parseFloat(bindShapeMatrixNode.getData().trim().split("\\s+"));
                Matrix.transposeM(bindShapeMatrix, 0, temp, 0);
                Log.i("SkinLoader", "Bind shape matrix set");
            }

            jointsList = this.loadJointsList();
            float[] weights = this.loadWeights();
            XmlNode weightsDataNode = this.skinningData.getChild("vertex_weights");
            int[] effectorJointCounts = this.getEffectiveJointsCounts(weightsDataNode);
            vertexWeights = this.getSkinData(weightsDataNode, effectorJointCounts, weights);
            inverseBindMatrix = null;

            try {
                XmlNode joints = this.skinningData.getChild("joints");
                XmlNode inverseBindMatrixNode = joints.getChildWithAttribute("input", "semantic", "INV_BIND_MATRIX");
                String invMatrixString = this.skinningData.getChildWithAttribute("source", "id", inverseBindMatrixNode.getAttribute("source").substring(1)).getChild("float_array").getData();
                Log.i("SkinLoader", "invMatrix: " + invMatrixString.trim());
                inverseBindMatrix = Math3DUtils.parseFloat(invMatrixString.trim().split("\\s+"));
                Log.i("SkinLoader", "Inverse bind matrix available");
            } catch (Exception var17) {
                Log.i("SkinLoader", "No inverse bind matrix available");
            }
        }

        Log.d("SkinLoader", "Skinning datas '" + ret.keySet() + "'");
        return ret;
    }

    private List<String> loadJointsList() {
        XmlNode inputNode = this.skinningData.getChild("vertex_weights");
        String jointDataId = inputNode.getChildWithAttribute("input", "semantic", "JOINT").getAttribute("source").substring(1);
        XmlNode jointsNode = this.skinningData.getChildWithAttribute("source", "id", jointDataId).getChild("Name_array");
        String[] names = jointsNode.getData().trim().split("\\s+");
        List<String> jointsList = new ArrayList();
        Collections.addAll(jointsList, names);
        return jointsList;
    }

    private float[] loadWeights() {
        XmlNode inputNode = this.skinningData.getChild("vertex_weights");
        String weightsDataId = inputNode.getChildWithAttribute("input", "semantic", "WEIGHT").getAttribute("source").substring(1);
        XmlNode weightsNode = this.skinningData.getChildWithAttribute("source", "id", weightsDataId).getChild("float_array");
        String[] rawData = weightsNode.getData().trim().split("\\s+");
        float[] weights = new float[rawData.length];

        for(int i = 0; i < weights.length; ++i) {
            weights[i] = Float.parseFloat(rawData[i]);
        }

        return weights;
    }

    private int[] getEffectiveJointsCounts(XmlNode weightsDataNode) {
        String[] rawData = weightsDataNode.getChild("vcount").getData().trim().split("\\s+");
        int[] counts = new int[rawData.length];

        for(int i = 0; i < rawData.length; ++i) {
            counts[i] = Integer.parseInt(rawData[i]);
        }

        return counts;
    }

    private List<VertexSkinData> getSkinData(XmlNode weightsDataNode, int[] counts, float[] weights) {
        String[] rawData = weightsDataNode.getChild("v").getData().trim().split("\\s+");
        List<VertexSkinData> skinningData = new ArrayList();
        int pointer = 0;
        int[] var7 = counts;
        int var8 = counts.length;

        for(int var9 = 0; var9 < var8; ++var9) {
            int count = var7[var9];
            VertexSkinData skinData = new VertexSkinData();

            for(int i = 0; i < count; ++i) {
                int jointId = Integer.parseInt(rawData[pointer++]);
                int weightId = Integer.parseInt(rawData[pointer++]);
                skinData.addJointEffect(jointId, weights[weightId]);
            }

            skinData.limitJointNumber(this.maxWeights);
            skinningData.add(skinData);
        }

        return skinningData;
    }
}
