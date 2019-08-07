//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.collada.loader;

import android.util.Log;
import com.jfp.engine.android_3d_model_engine.animation.Animation;
import com.jfp.engine.android_3d_model_engine.animation.JointTransform;
import com.jfp.engine.android_3d_model_engine.animation.KeyFrame;
import com.jfp.engine.android_3d_model_engine.model.AnimatedModel;
import com.jfp.engine.android_3d_model_engine.model.Object3DData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.AnimatedModelData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.AnimationData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.Joint;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.JointData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.JointTransformData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.KeyFrameData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.MeshData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.SkeletonData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.SkinningData;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.Faces;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.ModelDimensions;
import com.jfp.engine.util.xml.XmlNode;
import com.jfp.engine.util.xml.XmlParser;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class ColladaLoader {
    public ColladaLoader() {
    }

    private static ByteBuffer createNativeByteBuffer(int length) {
        ByteBuffer bb = ByteBuffer.allocateDirect(length);
        bb.order(ByteOrder.nativeOrder());
        return bb;
    }

    public static Object[] buildAnimatedModel(URL url) throws IOException {
        List<Object3DData> ret = new ArrayList();
        InputStream is = url.openStream();
        AnimatedModelData modelData = loadColladaModel(is, 3);
        is.close();
        List<MeshData> meshDataList = modelData.getMeshData();

        AnimatedModel data3D;
        for(Iterator var5 = meshDataList.iterator(); var5.hasNext(); ret.add(data3D)) {
            MeshData meshData = (MeshData)var5.next();
            int totalVertex = meshData.getVertexCount();
            FloatBuffer normalsBuffer = createNativeByteBuffer(totalVertex * 3 * 4).asFloatBuffer();
            FloatBuffer vertexBuffer = createNativeByteBuffer(totalVertex * 3 * 4).asFloatBuffer();
            IntBuffer indexBuffer = createNativeByteBuffer(meshData.getIndices().length * 4).asIntBuffer();
            ModelDimensions modelDimensions = new ModelDimensions();
            data3D = new AnimatedModel(vertexBuffer);
            data3D.setVertexBuffer(vertexBuffer);
            data3D.setVertexNormalsArrayBuffer(normalsBuffer);
            data3D.setTextureFile(meshData.getTexture());
            if (meshData.getTextureCoords() != null) {
                int totalTextures = meshData.getTextureCoords().length;
                FloatBuffer textureBuffer = createNativeByteBuffer(totalTextures * 4).asFloatBuffer();
                textureBuffer.put(meshData.getTextureCoords());
                data3D.setTextureCoordsArrayBuffer(textureBuffer);
            }

            data3D.setDimensions(modelDimensions);
            data3D.setDrawOrder(indexBuffer);
            data3D.setDrawUsingArrays(false);
            data3D.setDrawMode(4);
            FloatBuffer intBuffer;
            if (meshData.getJointIds() != null) {
                intBuffer = createNativeByteBuffer(meshData.getJointIds().length * 4).asFloatBuffer();
                int[] var19 = meshData.getJointIds();
                int var15 = var19.length;

                for(int var16 = 0; var16 < var15; ++var16) {
                    int i = var19[var16];
                    intBuffer.put((float)i);
                }

                data3D.setJointIds(intBuffer);
            }

            if (meshData.getVertexWeights() != null) {
                intBuffer = createNativeByteBuffer(meshData.getVertexWeights().length * 4).asFloatBuffer();
                intBuffer.put(meshData.getVertexWeights());
                data3D.setVertexWeights(intBuffer);
            }
        }

        return new Object[]{modelData, ret};
    }

    public static void populateAnimatedModel(URL url, List<Object3DData> datas, AnimatedModelData modelData) {
        for(int i = 0; i < datas.size(); ++i) {
            Object3DData data = (Object3DData)datas.get(i);
            double[] normal = new double[3];
            double[][] vertices = new double[3][3];
            int normalCounter = 0;
            int vertexCounter = 0;
            FloatBuffer normalsBuffer = data.getVertexNormalsArrayBuffer();
            FloatBuffer vertexBuffer = data.getVertexArrayBuffer();
            IntBuffer indexBuffer = data.getDrawOrder();
            ModelDimensions modelDimensions = data.getDimensions();
            MeshData meshData = (MeshData)modelData.getMeshData().get(i);
            boolean first = true;

            for(int counter = 0; counter < meshData.getVertices().length - 3; counter += 3) {
                if (first) {
                    modelDimensions.set(meshData.getVertices()[counter], meshData.getVertices()[counter + 1], meshData.getVertices()[counter + 2]);
                    first = false;
                }

                modelDimensions.update(meshData.getVertices()[counter], meshData.getVertices()[counter + 1], meshData.getVertices()[counter + 2]);
            }

            Log.i("ColladaLoaderTask", "Building 3D object '" + meshData.getId() + "'...");
            data.setId(meshData.getId());
            vertexBuffer.put(meshData.getVertices());
            normalsBuffer.put(meshData.getNormals());
            data.setVertexColorsArrayBuffer(meshData.getColorsBuffer());
            indexBuffer.put(meshData.getIndices());
            data.setFaces(new Faces(vertexBuffer.capacity() / 3));
            data.setDrawOrder(indexBuffer);
            AnimatedModel data3D = (AnimatedModel)data;

            try {
                SkeletonData skeletonData = modelData.getJointsData();
                Joint headJoint = createJoints(skeletonData.headJoint);
                data3D.setRootJoint(headJoint, skeletonData.jointCount, skeletonData.boneCount, false);
                Animation animation = loadAnimation(url.openStream());
                data3D.doAnimation(animation);
            } catch (Exception var19) {
                Log.e("ColladaLoader", "Problem loading model animation' " + var19.getMessage(), var19);
                data3D.doAnimation((Animation)null);
            }
        }

    }

    public static AnimatedModelData loadColladaModel(InputStream colladaFile, int maxWeights) {
        XmlNode node = null;
        Map<String, SkinningData> skinningData = null;
        SkeletonData jointsData = null;

        try {
            node = XmlParser.parse(colladaFile);
            SkinLoader skinLoader = new SkinLoader(node.getChild("library_controllers"), maxWeights);
            skinningData = skinLoader.extractSkinData();
            if (!skinningData.isEmpty()) {
                SkeletonLoader jointsLoader = new SkeletonLoader(node.getChild("library_visual_scenes"), (SkinningData)skinningData.values().iterator().next());
                jointsData = jointsLoader.extractBoneData();
            }
        } catch (Exception var7) {
            Log.e("ColladaLoader", "Problem loading skinning/skeleton data", var7);
        }

        Log.i("ColladaLoader", "Extracting geometry...");
        GeometryLoader g = new GeometryLoader(node.getChild("library_geometries"), node.getChild("library_materials"), node.getChild("library_effects"), node.getChild("library_images"), skinningData, jointsData);
        List<MeshData> meshData = g.extractModelData();
        return new AnimatedModelData(meshData, jointsData);
    }

    private static Joint createJoints(JointData data) {
        Joint joint = new Joint(data.index, data.nameId, data.bindLocalTransform, data.inverseBindTransform);
        Iterator var2 = data.children.iterator();

        while(var2.hasNext()) {
            JointData child = (JointData)var2.next();
            joint.addChild(createJoints(child));
        }

        return joint;
    }

    static AnimationData loadColladaAnimation(InputStream colladaFile) {
        XmlNode node = XmlParser.parse(colladaFile);
        XmlNode animNode = node.getChild("library_animations");
        XmlNode jointsNode = node.getChild("library_visual_scenes");
        AnimationLoader loader = new AnimationLoader(animNode, jointsNode);
        AnimationData animData = loader.extractAnimation();
        return animData;
    }

    public static Animation loadAnimation(InputStream colladaFile) {
        AnimationData animationData = loadColladaAnimation(colladaFile);
        KeyFrame[] frames = new KeyFrame[animationData.keyFrames.length];

        for(int i = 0; i < frames.length; ++i) {
            frames[i] = createKeyFrame(animationData.keyFrames[i]);
        }

        return new Animation(animationData.lengthSeconds, frames);
    }

    private static KeyFrame createKeyFrame(KeyFrameData data) {
        Map<String, JointTransform> map = new HashMap();
        Iterator var2 = data.jointTransforms.iterator();

        while(var2.hasNext()) {
            JointTransformData jointData = (JointTransformData)var2.next();
            JointTransform jointTransform = new JointTransform(jointData.jointLocalTransform);
            map.put(jointData.jointNameId, jointTransform);
        }

        return new KeyFrame(data.time, map);
    }
}
