//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.collada.loader;

import android.opengl.Matrix;
import android.util.Log;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.JointData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.MeshData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.SkeletonData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.SkinningData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.Vector2f;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.Vector3f;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.Vector4f;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.Vertex;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.VertexSkinData;
import com.jfp.engine.util.xml.XmlNode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class GeometryLoader {
    private final XmlNode geometryNode;
    private final XmlNode materialsData;
    private final XmlNode effectsData;
    private final XmlNode imagesNode;
    private Map<String, SkinningData> skinningDataMap;
    private SkeletonData skeletonData;
    private float[] verticesArray;
    private float[] normalsArray;
    private float[] texturesArray;
    private int[] indicesArray;
    private int[] jointIdsArray;
    private float[] weightsArray;
    private FloatBuffer colorsBuffer;
    List<Vertex> vertices = new ArrayList();
    List<Vector2f> textures = new ArrayList();
    List<Vector3f> normals = new ArrayList();
    List<Integer> indices = new ArrayList();
    List<float[]> colors = new ArrayList();

    public GeometryLoader(XmlNode geometryNode, XmlNode materialsNode, XmlNode effectsNode, XmlNode imagesNode, Map<String, SkinningData> skinningData, SkeletonData skeletonData) {
        this.skinningDataMap = skinningData;
        this.geometryNode = geometryNode;
        this.materialsData = materialsNode;
        this.imagesNode = imagesNode;
        this.effectsData = effectsNode;
        this.skeletonData = skeletonData;
    }

    public List<MeshData> extractModelData() {
        List<MeshData> ret = new ArrayList();
        Iterator var2 = this.geometryNode.getChildren("geometry").iterator();

        while(var2.hasNext()) {
            XmlNode geometry = (XmlNode)var2.next();
            this.vertices.clear();
            this.normals.clear();
            this.textures.clear();
            this.indices.clear();
            this.colors.clear();
            String geometryId = geometry.getAttribute("id");
            Log.i("GeometryLoader", "Loading geometry '" + geometryId + "'");
            XmlNode meshData = geometry.getChild("mesh");
            this.readRawData(meshData, geometryId);
            List<XmlNode> polys = meshData.getChildren("polylist");
            String texture = null;
            Iterator var8 = polys.iterator();

            while(var8.hasNext()) {
                XmlNode poly = (XmlNode)var8.next();
                String material = poly.getAttribute("material");
                float[] color = this.getMaterialColor(material);
                texture = color == null ? this.getTexture(material) : null;
                this.assembleVertices(poly, color);
            }

            List<XmlNode> triangless = meshData.getChildren("triangles");
            Iterator var16 = triangless.iterator();

            while(var16.hasNext()) {
                XmlNode triangles = (XmlNode)var16.next();
                String material = triangles.getAttribute("material");
                float[] color = this.getMaterialColor(material);
                texture = color == null ? this.getTexture(material) : null;
                this.assembleVertices(triangles, color);
            }

            Log.i("GeometryLoader", "Texture '" + texture + "'");
            this.removeUnusedVertices();
            this.initArrays(geometryId);
            this.convertDataToArrays();
            this.convertIndicesListToArray();
            ret.add(new MeshData(geometryId, this.verticesArray, this.texturesArray, this.normalsArray, this.colorsBuffer, texture, this.indicesArray, this.jointIdsArray, this.weightsArray));
        }

        return ret;
    }

    private void readRawData(XmlNode meshData, String geometryId) {
        this.readPositions(meshData, geometryId);
        XmlNode polylist = meshData.getChild("polylist");
        XmlNode triangles = meshData.getChild("triangles");
        String normalsId = null;
        String texCoordsId = null;
        XmlNode normals;
        if (polylist != null) {
            normalsId = polylist.getChildWithAttribute("input", "semantic", "NORMAL").getAttribute("source").substring(1);
            normals = polylist.getChildWithAttribute("input", "semantic", "TEXCOORD");
            if (normals != null) {
                texCoordsId = normals.getAttribute("source").substring(1);
            }
        } else if (triangles != null) {
            normals = triangles.getChildWithAttribute("input", "semantic", "NORMAL");
            if (normals != null) {
                normalsId = normals.getAttribute("source").substring(1);
            }

            XmlNode childWithAttribute = triangles.getChildWithAttribute("input", "semantic", "TEXCOORD");
            if (childWithAttribute != null) {
                texCoordsId = childWithAttribute.getAttribute("source").substring(1);
            }
        }

        if (normalsId != null) {
            this.readNormals(meshData, normalsId);
        }

        if (texCoordsId != null) {
            this.readTextureCoords(meshData, texCoordsId);
        } else {
            Log.i("GeometryLoader", "No texture data found for '" + geometryId + "'");
        }

    }

    private JointData getJointData(JointData jointData, String geometryId) {
        if (geometryId.equals(jointData.meshId)) {
            return jointData;
        } else {
            Iterator var3 = jointData.children.iterator();

            JointData candidate;
            do {
                if (!var3.hasNext()) {
                    return null;
                }

                JointData childJointData = (JointData)var3.next();
                candidate = this.getJointData(childJointData, geometryId);
            } while(candidate == null);

            return candidate;
        }
    }

    private void readPositions(XmlNode meshData, String geometryId) {
        String positionsId = meshData.getChild("vertices").getChild("input").getAttribute("source").substring(1);
        XmlNode positionsData = meshData.getChildWithAttribute("source", "id", positionsId).getChild("float_array");
        int count = Integer.parseInt(positionsData.getAttribute("count"));
        String[] posData = positionsData.getData().trim().split("\\s+");

        for(int i = 0; i < count / 3; ++i) {
            float x = Float.parseFloat(posData[i * 3]);
            float y = Float.parseFloat(posData[i * 3 + 1]);
            float z = Float.parseFloat(posData[i * 3 + 2]);
            float[] positionV = new float[]{x, y, z, 1.0F};
            VertexSkinData weightsData = this.skinningDataMap != null && this.skinningDataMap.containsKey(geometryId) ? (VertexSkinData)((SkinningData)this.skinningDataMap.get(geometryId)).verticesSkinData.get(this.vertices.size()) : null;
            if (this.skinningDataMap.containsKey(geometryId)) {
                float[] bindShapeMatrix = ((SkinningData)this.skinningDataMap.get(geometryId)).bindShapeMatrix;
                float[] bindShaped = new float[16];
                Matrix.multiplyMV(bindShaped, 0, bindShapeMatrix, 0, positionV, 0);
                positionV = bindShaped;
            }

            if (weightsData == null && this.skeletonData != null) {
                JointData jointData = this.getJointData(this.skeletonData.headJoint, geometryId);
                if (jointData != null) {
                    weightsData = new VertexSkinData();
                    weightsData.addJointEffect(jointData.index, 1.0F);
                    weightsData.limitJointNumber(3);
                }
            }

            this.vertices.add(this.vertices.size(), new Vertex(this.vertices.size(), new Vector3f(positionV[0], positionV[1], positionV[2]), weightsData));
        }

        Log.i("GeometryLoader", "Vertex count: " + this.vertices.size());
    }

    private void readNormals(XmlNode meshData, String normalsId) {
        XmlNode normalsData = meshData.getChildWithAttribute("source", "id", normalsId).getChild("float_array");
        int count = Integer.parseInt(normalsData.getAttribute("count"));
        String[] normData = normalsData.getData().trim().split("\\s+");

        for(int i = 0; i < count / 3; ++i) {
            float x = Float.parseFloat(normData[i * 3]);
            float y = Float.parseFloat(normData[i * 3 + 1]);
            float z = Float.parseFloat(normData[i * 3 + 2]);
            Vector4f norm = new Vector4f(x, y, z, 0.0F);
            norm = new Vector4f(norm.toArray());
            this.normals.add(new Vector3f(norm.x, norm.y, norm.z));
        }

    }

    private void readTextureCoords(XmlNode meshData, String texCoordsId) {
        XmlNode texCoordsData = meshData.getChildWithAttribute("source", "id", texCoordsId).getChild("float_array");
        int count = Integer.parseInt(texCoordsData.getAttribute("count"));
        String[] texData = texCoordsData.getData().trim().split("\\s+");

        for(int i = 0; i < count / 2; ++i) {
            float s = Float.parseFloat(texData[i * 2]);
            float t = Float.parseFloat(texData[i * 2 + 1]);
            this.textures.add(new Vector2f(s, t));
        }

    }

    private void assembleVertices(XmlNode poly, float[] color) {
        int typeCount = 0;
        Iterator var4 = poly.getChildren("input").iterator();

        while(var4.hasNext()) {
            XmlNode input = (XmlNode)var4.next();
            int offset = Integer.valueOf(input.getAttribute("offset")) + 1;
            if (offset > typeCount) {
                typeCount = offset;
            }
        }

        Log.i("GeometryLoader", "Loading polygon. Stride: " + typeCount);
        XmlNode texcoordSemantic = poly.getChildWithAttribute("input", "semantic", "TEXCOORD");
        int texcoordOffset = texcoordSemantic != null ? Integer.parseInt(texcoordSemantic.getAttribute("offset")) : -1;
        String[] indexData = poly.getChild("p").getData().trim().split("\\s+");

        for(int i = 0; i < indexData.length / typeCount; ++i) {
            int positionIndex = Integer.parseInt(indexData[i * typeCount]);
            int normalIndex = Integer.parseInt(indexData[i * typeCount + 1]);
            int texCoordIndex = -1;
            if (texcoordOffset != -1) {
                texCoordIndex = Integer.parseInt(indexData[i * typeCount + texcoordOffset]);
            }

            this.processVertex(positionIndex, normalIndex, texCoordIndex, color);
        }

    }

    private Vertex processVertex(int posIndex, int normIndex, int texIndex, float[] color) {
        Vertex currentVertex = (Vertex)this.vertices.get(posIndex);
        if (!currentVertex.isSet()) {
            currentVertex.setTextureIndex(texIndex);
            currentVertex.setNormalIndex(normIndex);
            this.indices.add(posIndex);
            if (color != null) {
                this.colors.add(color);
            }

            return currentVertex;
        } else {
            return this.dealWithAlreadyProcessedVertex(currentVertex, texIndex, normIndex, color);
        }
    }

    private float[] getMaterialColor(String material) {
        try {
            XmlNode materialNode = this.materialsData.getChildWithAttribute("material", "id", material);
            XmlNode instanceEffectNode = materialNode.getChild("instance_effect");
            String instanceEffectId = instanceEffectNode.getAttribute("url").substring(1);
            XmlNode effect = this.effectsData.getChildWithAttribute("effect", "id", instanceEffectId);
            XmlNode profile_common = effect.getChild("profile_COMMON");
            XmlNode technique = profile_common.getChild("technique");
            XmlNode lambert = technique.getChild("lambert");
            if (lambert == null) {
                lambert = technique.getChild("phong");
            }

            XmlNode diffuse = lambert.getChild("diffuse");
            XmlNode colorNode = diffuse.getChild("color");
            if (colorNode != null) {
                String[] color = colorNode.getData().trim().split("\\s+");
                return new float[]{Float.valueOf(color[0]), Float.valueOf(color[1]), Float.valueOf(color[2]), Float.valueOf(color[3])};
            } else {
                return null;
            }
        } catch (Exception var12) {
            Log.e("GeometryLoader", "No color found for material '" + material + "'", var12);
            return null;
        }
    }

    private String getTexture(String material) {
        try {
            XmlNode materialNode = this.materialsData.getChildWithAttribute("material", "id", material);
            XmlNode instanceEffectNode = materialNode.getChild("instance_effect");
            String instanceEffectId = instanceEffectNode.getAttribute("url").substring(1);
            XmlNode effect = this.effectsData.getChildWithAttribute("effect", "id", instanceEffectId);
            XmlNode profile_common = effect.getChild("profile_COMMON");
            XmlNode technique = profile_common.getChild("technique");
            XmlNode lambert = technique.getChild("lambert");
            if (lambert == null) {
                lambert = technique.getChild("phong");
            }

            XmlNode diffuse = lambert.getChild("diffuse");
            XmlNode textureNode = diffuse.getChild("texture");
            if (textureNode != null) {
                String texture = textureNode.getAttribute("texture");
                XmlNode newParamNode = profile_common.getChildWithAttribute("newparam", "sid", texture);
                String image;
                if (newParamNode != null) {
                    image = newParamNode.getChild("sampler2D").getChild("source").getData();
                    newParamNode = profile_common.getChildWithAttribute("newparam", "sid", image);
                    String imageRef = newParamNode.getChildWithAttribute("surface", "type", "2D").getChild("init_from").getData();
                    image = this.imagesNode.getChildWithAttribute("image", "id", imageRef).getChild("init_from").getData();
                    return image;
                } else {
                    image = this.imagesNode.getChildWithAttribute("image", "id", texture).getChild("init_from").getData();
                    return image;
                }
            } else {
                return null;
            }
        } catch (Exception var16) {
            Log.e("GeometryLoader", "No texture found for material '" + material + "'", var16);
            return null;
        }
    }

    private int[] convertIndicesListToArray() {
        this.indicesArray = new int[this.indices.size()];

        for(int i = 0; i < this.indicesArray.length; ++i) {
            this.indicesArray[i] = (Integer)this.indices.get(i);
        }

        return this.indicesArray;
    }

    private float convertDataToArrays() {
        float furthestPoint = 0.0F;
        int gw = 0;
        int gj = 0;

        for(int i = 0; i < this.vertices.size(); ++i) {
            Vertex currentVertex = (Vertex)this.vertices.get(i);
            if (currentVertex.getLength() > furthestPoint) {
                furthestPoint = currentVertex.getLength();
            }

            Vector3f position = currentVertex.getPosition();
            if (this.textures != null && !this.textures.isEmpty()) {
                Vector2f textureCoord = (Vector2f)this.textures.get(currentVertex.getTextureIndex());
                this.texturesArray[i * 2] = textureCoord.x;
                this.texturesArray[i * 2 + 1] = 1.0F - textureCoord.y;
            }

            this.verticesArray[i * 3] = position.x;
            this.verticesArray[i * 3 + 1] = position.y;
            this.verticesArray[i * 3 + 2] = position.z;
            if (this.normals != null && !this.normals.isEmpty()) {
                Vector3f normalVector = (Vector3f)this.normals.get(currentVertex.getNormalIndex());
                this.normalsArray[i * 3] = normalVector.x;
                this.normalsArray[i * 3 + 1] = normalVector.y;
                this.normalsArray[i * 3 + 2] = normalVector.z;
            }

            VertexSkinData weights = currentVertex.getWeightsData();
            if (weights != null) {
                int w;
                for(w = 0; w < weights.jointIds.size(); ++w) {
                    this.jointIdsArray[gj++] = (Integer)weights.jointIds.get(w);
                }

                for(w = 0; w < weights.weights.size(); ++w) {
                    this.weightsArray[gw++] = (Float)weights.weights.get(w);
                }
            }
        }

        Iterator var9 = this.colors.iterator();

        while(var9.hasNext()) {
            float[] color = (float[])var9.next();
            this.colorsBuffer.put(color);
        }

        return furthestPoint;
    }

    private Vertex dealWithAlreadyProcessedVertex(Vertex previousVertex, int newTextureIndex, int newNormalIndex, float[] color) {
        if (previousVertex.hasSameTextureAndNormal(newTextureIndex, newNormalIndex)) {
            this.indices.add(previousVertex.getIndex());
            return previousVertex;
        } else {
            Vertex anotherVertex = previousVertex.getDuplicateVertex();
            if (anotherVertex != null) {
                return this.dealWithAlreadyProcessedVertex(anotherVertex, newTextureIndex, newNormalIndex, color);
            } else {
                Vertex duplicateVertex = new Vertex(this.vertices.size(), previousVertex.getPosition(), previousVertex.getWeightsData());
                duplicateVertex.setTextureIndex(newTextureIndex);
                duplicateVertex.setNormalIndex(newNormalIndex);
                previousVertex.setDuplicateVertex(duplicateVertex);
                this.vertices.add(duplicateVertex);
                this.indices.add(duplicateVertex.getIndex());
                if (color != null) {
                    this.colors.add(color);
                }

                return duplicateVertex;
            }
        }
    }

    private void initArrays(String geometryId) {
        this.verticesArray = new float[this.vertices.size() * 3];
        if (this.textures != null && !this.textures.isEmpty()) {
            this.texturesArray = new float[this.vertices.size() * 2];
        }

        this.normalsArray = new float[this.vertices.size() * 3];
        if (this.skinningDataMap != null && this.skinningDataMap.containsKey(geometryId) || ((Vertex)this.vertices.get(0)).getWeightsData() != null) {
            this.jointIdsArray = new int[this.vertices.size() * ((Vertex)this.vertices.get(0)).getWeightsData().jointIds.size()];
            this.weightsArray = new float[this.vertices.size() * ((Vertex)this.vertices.get(0)).getWeightsData().weights.size()];
        }

        if (!this.colors.isEmpty()) {
            this.colorsBuffer = createNativeByteBuffer(this.colors.size() * 4 * 4).asFloatBuffer();
        }

    }

    private void removeUnusedVertices() {
        Iterator var1 = this.vertices.iterator();

        while(var1.hasNext()) {
            Vertex vertex = (Vertex)var1.next();
            vertex.averageTangents();
            if (!vertex.isSet()) {
                vertex.setTextureIndex(0);
                vertex.setNormalIndex(0);
            }
        }

    }

    private static ByteBuffer createNativeByteBuffer(int length) {
        ByteBuffer bb = ByteBuffer.allocateDirect(length);
        bb.order(ByteOrder.nativeOrder());
        return bb;
    }
}
