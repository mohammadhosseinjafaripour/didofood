//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services;

import android.annotation.TargetApi;
import android.app.Activity;
import android.net.Uri;
import android.opengl.Matrix;

import android.util.Log;

import androidx.annotation.RequiresApi;

import com.jfp.engine.android_3d_model_engine.model.AnimatedModel;
import com.jfp.engine.android_3d_model_engine.model.Object3DData;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.Joint;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.FaceMaterials;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.Faces;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.Material;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.Materials;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.Tuple3;
import com.jfp.engine.util.android.ContentUtils;
import com.jfp.engine.util.io.IOUtils;
import com.jfp.engine.util.math.Math3DUtils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Iterator;

public final class Object3DBuilder {
    private static final int COORDS_PER_VERTEX = 3;
    private static float[] DEFAULT_COLOR = new float[]{1.0F, 1.0F, 0.0F, 1.0F};
    static final float[] axisVertexLinesData = new float[]{0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0F, 0.95F, 0.05F, 0.0F, 1.0F, 0.0F, 0.0F, 0.95F, -0.05F, 0.0F, 1.0F, 0.0F, 0.0F, -0.95F, 0.05F, 0.0F, -1.0F, 0.0F, 0.0F, -0.95F, -0.05F, 0.0F, -1.0F, 0.0F, 0.0F, -0.05F, 0.95F, 0.0F, 0.0F, 1.0F, 0.0F, 0.05F, 0.95F, 0.0F, 0.0F, 1.0F, 0.0F, -0.05F, 0.0F, 0.95F, 0.0F, 0.0F, 1.0F, 0.05F, 0.0F, 0.95F, 0.0F, 0.0F, 1.0F, 1.05F, 0.05F, 0.0F, 1.1F, -0.05F, 0.0F, 1.05F, -0.05F, 0.0F, 1.1F, 0.05F, 0.0F, -0.05F, 1.05F, 0.0F, 0.05F, 1.1F, 0.0F, -0.05F, 1.1F, 0.0F, 0.0F, 1.075F, 0.0F, -0.05F, 0.05F, 1.05F, 0.05F, 0.05F, 1.05F, 0.05F, 0.05F, 1.05F, -0.05F, -0.05F, 1.05F, -0.05F, -0.05F, 1.05F, 0.05F, -0.05F, 1.05F};
    static final float[] squarePositionData = new float[]{-0.5F, 0.5F, 0.5F, -0.5F, -0.5F, 0.5F, 0.5F, -0.5F, 0.5F, 0.5F, 0.5F, 0.5F, -0.5F, 0.5F, -0.5F, -0.5F, -0.5F, -0.5F, 0.5F, -0.5F, -0.5F, 0.5F, 0.5F, -0.5F};
    static final int[] squareDrawOrderData = new int[]{0, 1, 2, 0, 2, 3, 7, 6, 5, 4, 7, 5, 4, 0, 3, 7, 4, 3, 1, 5, 6, 2, 1, 6, 4, 5, 1, 0, 4, 1, 3, 2, 6, 7, 3, 6};
    static final float[] cubePositionData = new float[]{-1.0F, 1.0F, 1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, -1.0F, -1.0F, 1.0F, 1.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, -1.0F, 1.0F, 1.0F, 1.0F, -1.0F, 1.0F, -1.0F, 1.0F, 1.0F, -1.0F, -1.0F, 1.0F, 1.0F, -1.0F, 1.0F, 1.0F, -1.0F, 1.0F, -1.0F, -1.0F, -1.0F, 1.0F, -1.0F, 1.0F, -1.0F, -1.0F, -1.0F, -1.0F, -1.0F, -1.0F, 1.0F, -1.0F, -1.0F, 1.0F, -1.0F, -1.0F, -1.0F, -1.0F, -1.0F, 1.0F, 1.0F, -1.0F, -1.0F, -1.0F, -1.0F, -1.0F, 1.0F, -1.0F, 1.0F, 1.0F, -1.0F, 1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, -1.0F, 1.0F, -1.0F, -1.0F, 1.0F, -1.0F, 1.0F, -1.0F, -1.0F, -1.0F, 1.0F, -1.0F, 1.0F, -1.0F, -1.0F, 1.0F, -1.0F, -1.0F, -1.0F};
    static final float[] cubeColorData = new float[]{1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F};
    static final float[] cubeNormalData = new float[]{0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, -1.0F, -1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, -1.0F, 0.0F};
    static final float[] cubeTextureCoordinateData = new float[]{0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.0F};

    public Object3DBuilder() {
    }

    public static Object3DData buildPoint(float[] point) {
        return (new Object3DData(createNativeByteBuffer(point.length * 4).asFloatBuffer().put(point))).setDrawMode(0).setId("Point");
    }

    public static Object3DData buildLine(float[] line) {
        return (new Object3DData(createNativeByteBuffer(line.length * 4).asFloatBuffer().put(line))).setDrawMode(1).setId("Line").setFaces(new Faces(0));
    }

    public static Object3DData buildAxis() {
        return (new Object3DData(createNativeByteBuffer(axisVertexLinesData.length * 4).asFloatBuffer().put(axisVertexLinesData))).setDrawMode(1).setFaces(new Faces(0));
    }

    public static Object3DData buildCubeV1() {
        return (new Object3DData(createNativeByteBuffer(cubePositionData.length * 4).asFloatBuffer().put(cubePositionData))).setDrawMode(4).setId("cubeV1").centerAndScale(1.0F).setFaces(new Faces(8));
    }

    public static Object3DData buildCubeV1_with_normals() {
        return (new Object3DData(createNativeByteBuffer(cubePositionData.length * 4).asFloatBuffer().put(cubePositionData))).setVertexColorsArrayBuffer(createNativeByteBuffer(cubeColorData.length * 4).asFloatBuffer().put(cubeColorData)).setVertexNormalsArrayBuffer(createNativeByteBuffer(cubeNormalData.length * 4).asFloatBuffer().put(cubeNormalData)).setDrawMode(4).setId("cubeV1_light").centerAndScale(1.0F).setFaces(new Faces(8));
    }

    public static Object3DData buildSquareV2() {
        IntBuffer drawBuffer = createNativeByteBuffer(squareDrawOrderData.length * 4).asIntBuffer().put(squareDrawOrderData);
        FloatBuffer vertexBuffer = createNativeByteBuffer(squarePositionData.length * 4).asFloatBuffer().put(squarePositionData);
        return (new Object3DData(vertexBuffer, drawBuffer.asReadOnlyBuffer())).setDrawMode(4).setId("cubeV2").centerAndScale(1.0F).setFaces(new Faces(8)).setDrawOrder(drawBuffer).setVertexArrayBuffer(vertexBuffer);
    }

    public static Object3DData buildCubeV3(byte[] textureData) {
        return (new Object3DData(createNativeByteBuffer(cubePositionData.length * 4).asFloatBuffer().put(cubePositionData), createNativeByteBuffer(cubeTextureCoordinateData.length * 4).asFloatBuffer().put(cubeTextureCoordinateData).asReadOnlyBuffer(), textureData)).setDrawMode(4).setId("cubeV3").centerAndScale(1.0F).setFaces(new Faces(8));
    }

    public static Object3DData buildCubeV4(byte[] textureData) {
        return (new Object3DData(createNativeByteBuffer(cubePositionData.length * 4).asFloatBuffer().put(cubePositionData), createNativeByteBuffer(cubeColorData.length * 4).asFloatBuffer().put(cubeColorData).asReadOnlyBuffer(), createNativeByteBuffer(cubeTextureCoordinateData.length * 4).asFloatBuffer().put(cubeTextureCoordinateData).asReadOnlyBuffer(), textureData)).setDrawMode(4).setId("cubeV4").centerAndScale(1.0F).setFaces(new Faces(8));
    }

    @RequiresApi(
            api = 19
    )
    public static Object3DData loadV5(Activity activity, Uri modelUri) {
        try {
            InputStream is = (new URL(modelUri.toString())).openStream();
            WavefrontLoader wfl = new WavefrontLoader(modelUri.toString());
            wfl.analyzeModel(is);
            is.close();
            wfl.allocateBuffers();
            is = (new URL(modelUri.toString())).openStream();
            wfl.loadModel(is);
            is.close();
            Object3DData data3D = new Object3DData(wfl.getVerts(), wfl.getNormals(), wfl.getTexCoords(), wfl.getFaces(), wfl.getFaceMats(), wfl.getMaterials());
            data3D.setId(modelUri.toString());
            data3D.setUri(modelUri);
            data3D.setDimensions(wfl.getDimensions());
            data3D.centerScale();
            data3D.setDrawMode(4);
            generateArrays(data3D);
            return data3D;
        } catch (IOException var5) {
            throw new RuntimeException(var5);
        }
    }

    @TargetApi(19)
    @RequiresApi(
            api = 19
    )
    public static Object3DData generateArrays(Object3DData obj) throws IOException {
        Log.i("Object3DBuilder", "Generating arrays for " + obj.getId());
        Faces faces = obj.getFaces();
        FaceMaterials faceMats = obj.getFaceMats();
        Materials materials = obj.getMaterials();
        if (faces == null) {
            Log.i("Object3DBuilder", "No faces. Not generating arrays");
            return obj;
        } else {
            Log.i("Object3DBuilder", "Allocating vertex array buffer... Vertices (" + faces.getVerticesReferencesCount() + ")");
            FloatBuffer vertexArrayBuffer = createNativeByteBuffer(faces.getVerticesReferencesCount() * 3 * 4).asFloatBuffer();
            obj.setVertexArrayBuffer(vertexArrayBuffer);
            obj.setDrawUsingArrays(true);
            Log.i("Object3DBuilder", "Populating vertex array...");
            FloatBuffer vertexBuffer = obj.getVerts();
            IntBuffer indexBuffer = faces.getIndexBuffer();

            for (int i = 0; i < faces.getVerticesReferencesCount(); ++i) {
                vertexArrayBuffer.put(i * 3, vertexBuffer.get(indexBuffer.get(i) * 3));
                vertexArrayBuffer.put(i * 3 + 1, vertexBuffer.get(indexBuffer.get(i) * 3 + 1));
                vertexArrayBuffer.put(i * 3 + 2, vertexBuffer.get(indexBuffer.get(i) * 3 + 2));
            }

            Log.i("Object3DBuilder", "Allocating vertex normals buffer... Total normals (" + faces.facesNormIdxs.size() + ")");
            FloatBuffer vertexNormalsArrayBuffer = createNativeByteBuffer(faces.getSize() * 3 * 3 * 4).asFloatBuffer();
            obj.setVertexNormalsArrayBuffer(vertexNormalsArrayBuffer);
            FloatBuffer vertexNormalsBuffer = obj.getNormals();
            float[] currentColor;
            int i;
            if (vertexNormalsBuffer != null && vertexNormalsBuffer.capacity() > 0) {
                Log.i("Object3DBuilder", "Populating normals buffer...");

                for (int n = 0; n < faces.facesNormIdxs.size(); ++n) {
                    int[] normal = (int[]) faces.facesNormIdxs.get(n);

                    for (i = 0; i < normal.length; ++i) {
                        vertexNormalsArrayBuffer.put(n * 9 + i * 3, vertexNormalsBuffer.get(normal[i] * 3));
                        vertexNormalsArrayBuffer.put(n * 9 + i * 3 + 1, vertexNormalsBuffer.get(normal[i] * 3 + 1));
                        vertexNormalsArrayBuffer.put(n * 9 + i * 3 + 2, vertexNormalsBuffer.get(normal[i] * 3 + 2));
                    }
                }
            } else {
                Log.i("Object3DBuilder", "Model without normals. Calculating [" + faces.getIndexBuffer().capacity() / 3 + "] normals...");
                float[] v0 = new float[3];
                float[] v1 = new float[3];
                currentColor = new float[3];

                for (i = 0; i < faces.getIndexBuffer().capacity(); i += 3) {
                    try {
                        v0[0] = vertexBuffer.get(faces.getIndexBuffer().get(i) * 3);
                        v0[1] = vertexBuffer.get(faces.getIndexBuffer().get(i) * 3 + 1);
                        v0[2] = vertexBuffer.get(faces.getIndexBuffer().get(i) * 3 + 2);
                        v1[0] = vertexBuffer.get(faces.getIndexBuffer().get(i + 1) * 3);
                        v1[1] = vertexBuffer.get(faces.getIndexBuffer().get(i + 1) * 3 + 1);
                        v1[2] = vertexBuffer.get(faces.getIndexBuffer().get(i + 1) * 3 + 2);
                        currentColor[0] = vertexBuffer.get(faces.getIndexBuffer().get(i + 2) * 3);
                        currentColor[1] = vertexBuffer.get(faces.getIndexBuffer().get(i + 2) * 3 + 1);
                        currentColor[2] = vertexBuffer.get(faces.getIndexBuffer().get(i + 2) * 3 + 2);
                        float[] normal = Math3DUtils.calculateFaceNormal2(v0, v1, currentColor);
                        vertexNormalsArrayBuffer.put(i * 3, normal[0]);
                        vertexNormalsArrayBuffer.put(i * 3 + 1, normal[1]);
                        vertexNormalsArrayBuffer.put(i * 3 + 2, normal[2]);
                        vertexNormalsArrayBuffer.put(i * 3 + 3, normal[0]);
                        vertexNormalsArrayBuffer.put(i * 3 + 4, normal[1]);
                        vertexNormalsArrayBuffer.put(i * 3 + 5, normal[2]);
                        vertexNormalsArrayBuffer.put(i * 3 + 6, normal[0]);
                        vertexNormalsArrayBuffer.put(i * 3 + 7, normal[1]);
                        vertexNormalsArrayBuffer.put(i * 3 + 8, normal[2]);
                    } catch (BufferOverflowException var31) {
                        throw new RuntimeException("Error calculating normal for face [" + i / 3 + "]");
                    }
                }
            }

            FloatBuffer colorArrayBuffer = null;
            if (materials != null) {
                Log.i("Object3DBuilder", "Reading materials...");

                try {
                    InputStream inputStream = ContentUtils.getInputStream(materials.mfnm);
                    Throwable var43 = null;

                    try {
                        BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));
                        materials.readMaterials(br);
                        materials.showMaterials();
                        br.close();
                    } catch (Throwable var30) {
                        var43 = var30;
                        throw var30;
                    } finally {
                        if (inputStream != null) {
                            if (var43 != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable var29) {
                                    var43.addSuppressed(var29);
                                }
                            } else {
                                inputStream.close();
                            }
                        }

                    }
                } catch (Exception var34) {
                    Log.e("Object3DBuilder", "Couldn't load material file " + materials.mfnm + ". " + var34.getMessage(), var34);
                    obj.addError(materials.mfnm + ":" + var34.getMessage());
                }
            }

            Material mat;
            if (materials != null && !faceMats.isEmpty()) {
                Log.i("Object3DBuilder", "Processing face materials...");
                colorArrayBuffer = createNativeByteBuffer(4 * faces.getVerticesReferencesCount() * 4).asFloatBuffer();
                boolean anyOk = false;
                currentColor = DEFAULT_COLOR;

                for (i = 0; i < faces.getSize(); ++i) {
                    if (faceMats.findMaterial(i) != null) {
                        mat = materials.getMaterial(faceMats.findMaterial(i));
                        if (mat != null) {
                            currentColor = mat.getKdColor() != null ? mat.getKdColor() : currentColor;
                            anyOk = anyOk || mat.getKdColor() != null;
                        }
                    }

                    colorArrayBuffer.put(currentColor);
                    colorArrayBuffer.put(currentColor);
                    colorArrayBuffer.put(currentColor);
                }

                if (!anyOk) {
                    Log.i("Object3DBuilder", "Using single color.");
                    colorArrayBuffer = null;
                }
            }

            obj.setVertexColorsArrayBuffer(colorArrayBuffer);
            String texture = null;
            byte[] textureData = null;
            if (materials != null && !materials.materials.isEmpty()) {
                Iterator var46 = materials.materials.values().iterator();

                while (var46.hasNext()) {
                    mat = (Material) var46.next();
                    if (mat.getTexture() != null) {
                        texture = mat.getTexture();
                        break;
                    }
                }

                if (texture != null) {
                    Log.i("Object3DBuilder", "Loading texture " + texture);
                    InputStream is = ContentUtils.getInputStream(texture);
                    if (is != null) {
                        textureData = IOUtils.read(is);
                        is.close();
                    } else {
                        obj.addError("Texture '" + texture + "' not found in provided files");
                    }
                } else {
                    Log.i("Object3DBuilder", "Found material(s) but no texture");
                }
            } else {
                Log.i("Object3DBuilder", "No materials -> No texture");
            }

            ArrayList<Tuple3> texCoords = obj.getTexCoords();
            if (texCoords != null && texCoords.size() > 0) {
                Log.i("Object3DBuilder", "Allocating/populating texture buffer (flipTexCoord:" + obj.isFlipTextCoords() + ")...");
                FloatBuffer textureCoordsBuffer = createNativeByteBuffer(texCoords.size() * 2 * 4).asFloatBuffer();
                Iterator var14 = texCoords.iterator();

                while (var14.hasNext()) {
                    Tuple3 texCor = (Tuple3) var14.next();
                    textureCoordsBuffer.put(texCor.getX());
                    textureCoordsBuffer.put(obj.isFlipTextCoords() ? 1.0F - texCor.getY() : texCor.getY());
                }

                Log.i("Object3DBuilder", "Populating texture array buffer...");
                FloatBuffer textureCoordsArraysBuffer = createNativeByteBuffer(2 * faces.getVerticesReferencesCount() * 4).asFloatBuffer();
                obj.setTextureCoordsArrayBuffer(textureCoordsArraysBuffer);

                try {
                    boolean anyTextureOk = false;
                    String currentTexture = null;
                    Log.i("Object3DBuilder", "Populating texture array buffer...");
                    int counter = 0;

                    for (i = 0; i < faces.facesTexIdxs.size(); ++i) {
                        if (!faceMats.isEmpty() && faceMats.findMaterial(i) != null) {
                            mat = materials.getMaterial(faceMats.findMaterial(i));
                            if (mat != null && mat.getTexture() != null) {
                                currentTexture = mat.getTexture();
                            }
                        }

                        boolean textureOk = false;
                        if (currentTexture != null && currentTexture.equals(texture)) {
                            textureOk = true;
                        }

                        int[] text = (int[]) faces.facesTexIdxs.get(i);

                        for (int j = 0; j < text.length; ++j) {
                            if (textureData != null && !textureOk) {
                                textureCoordsArraysBuffer.put(counter++, 0.0F);
                                textureCoordsArraysBuffer.put(counter++, 0.0F);
                            } else if (text[j] * 2 >= 0 && text[j] * 2 < textureCoordsBuffer.limit()) {
                                anyTextureOk = true;
                                textureCoordsArraysBuffer.put(counter++, textureCoordsBuffer.get(text[j] * 2));
                                textureCoordsArraysBuffer.put(counter++, textureCoordsBuffer.get(text[j] * 2 + 1));
                            } else {
                                Log.v("Object3DBuilder", "Wrong texture for face " + i);
                                textureCoordsArraysBuffer.put(counter++, 0.0F);
                                textureCoordsArraysBuffer.put(counter++, 0.0F);
                            }
                        }
                    }

                    if (!anyTextureOk) {
                        Log.i("Object3DBuilder", "Texture is wrong. Applying global texture");
                        counter = 0;

                        for (i = 0; i < faces.facesTexIdxs.size(); ++i) {
                            int[] text = (int[]) faces.facesTexIdxs.get(i);

                            for (i = 0; i < text.length; ++i) {
                                textureCoordsArraysBuffer.put(counter++, textureCoordsBuffer.get(text[i] * 2));
                                textureCoordsArraysBuffer.put(counter++, textureCoordsBuffer.get(text[i] * 2 + 1));
                            }
                        }
                    }
                } catch (Exception var32) {
                    Log.e("Object3DBuilder", "Failure to load texture coordinates", var32);
                }
            }

            obj.setTextureData(textureData);
            return obj;
        }
    }

    public static Object3DData buildBoundingBox(Object3DData obj) {
        BoundingBoxBuilder boundingBox = new BoundingBoxBuilder(obj.getBoundingBox(), obj.getColor());
        return (new Object3DData(boundingBox.getVertices())).setDrawModeList(boundingBox.getDrawModeList()).setVertexColorsArrayBuffer(boundingBox.getColors()).setDrawOrder(boundingBox.getDrawOrder()).setDrawMode(boundingBox.getDrawMode()).setColor(obj.getColor()).setId(obj.getId() + "_boundingBox");
    }

    public static Object3DData buildWireframe(Object3DData objData) {
        IntBuffer wireframeDrawOrder;
        int i;
        if (objData.getDrawOrder() != null) {
            try {
                Log.i("Object3DBuilder", "Building wireframe...");
                IntBuffer drawBuffer = objData.getDrawOrder();
                wireframeDrawOrder = createNativeByteBuffer(drawBuffer.capacity() * 2 * 4).asIntBuffer();

                for (i = 0; i < drawBuffer.capacity(); i += 3) {
                    int v0 = drawBuffer.get(i);
                    int v1 = drawBuffer.get(i + 1);
                    int v2 = drawBuffer.get(i + 2);
                    if (objData.isDrawUsingArrays()) {
                        v0 = i;
                        v1 = i + 1;
                        v2 = i + 2;
                    }

                    wireframeDrawOrder.put(v0);
                    wireframeDrawOrder.put(v1);
                    wireframeDrawOrder.put(v1);
                    wireframeDrawOrder.put(v2);
                    wireframeDrawOrder.put(v2);
                    wireframeDrawOrder.put(v0);
                }

                if (objData instanceof AnimatedModel) {
                    AnimatedModel object3DData = new AnimatedModel(objData.getVertexArrayBuffer());
                    object3DData.setVertexBuffer(objData.getVertexBuffer()).setDrawOrder(wireframeDrawOrder).setVertexNormalsArrayBuffer(objData.getVertexNormalsArrayBuffer()).setColor(objData.getColor()).setVertexColorsArrayBuffer(objData.getVertexColorsArrayBuffer()).setTextureCoordsArrayBuffer(objData.getTextureCoordsArrayBuffer()).setPosition(objData.getPosition()).setRotation(objData.getRotation()).setScale(objData.getScale()).setDrawMode(1).setDrawUsingArrays(false);
                    object3DData.setVertexWeights(((AnimatedModel) objData).getVertexWeights());
                    object3DData.setJointIds(((AnimatedModel) objData).getJointIds());
                    object3DData.setRootJoint(((AnimatedModel) objData).getRootJoint(), ((AnimatedModel) objData).getJointCount(), ((AnimatedModel) objData).getBoneCount(), false);
                    object3DData.doAnimation(((AnimatedModel) objData).getAnimation());
                    return object3DData;
                }

                return (new Object3DData(objData.getVertexArrayBuffer())).setVertexBuffer(objData.getVertexBuffer()).setDrawOrder(wireframeDrawOrder).setVertexNormalsArrayBuffer(objData.getVertexNormalsArrayBuffer()).setColor(objData.getColor()).setVertexColorsArrayBuffer(objData.getVertexColorsArrayBuffer()).setTextureCoordsArrayBuffer(objData.getTextureCoordsArrayBuffer()).setPosition(objData.getPosition()).setRotation(objData.getRotation()).setScale(objData.getScale()).setDrawMode(1).setDrawUsingArrays(false);
            } catch (Exception var7) {
                Log.e("Object3DBuilder", var7.getMessage(), var7);
            }
        } else if (objData.getVertexArrayBuffer() != null) {
            Log.i("Object3DBuilder", "Building wireframe...");
            FloatBuffer vertexBuffer = objData.getVertexArrayBuffer();
            wireframeDrawOrder = createNativeByteBuffer(vertexBuffer.capacity() / 3 * 2 * 4).asIntBuffer();

            for (i = 0; i < vertexBuffer.capacity() / 3; i += 3) {
                wireframeDrawOrder.put(i);
                wireframeDrawOrder.put(i + 1);
                wireframeDrawOrder.put(i + 1);
                wireframeDrawOrder.put(i + 2);
                wireframeDrawOrder.put(i + 2);
                wireframeDrawOrder.put(i);
            }

            return (new Object3DData(objData.getVertexArrayBuffer())).setVertexBuffer(objData.getVertexBuffer()).setDrawOrder(wireframeDrawOrder).setVertexNormalsArrayBuffer(objData.getVertexNormalsArrayBuffer()).setColor(objData.getColor()).setVertexColorsArrayBuffer(objData.getVertexColorsArrayBuffer()).setTextureCoordsArrayBuffer(objData.getTextureCoordsArrayBuffer()).setPosition(objData.getPosition()).setRotation(objData.getRotation()).setScale(objData.getScale()).setDrawMode(1).setDrawUsingArrays(false);
        }

        return objData;
    }

    public static Object3DData buildWireframe_from_original(Object3DData objData) {
        try {
            IntBuffer drawOrder = createNativeByteBuffer(objData.getFaces().getIndexBuffer().capacity() * 2 * 4).asIntBuffer();

            for (int i = 0; i < objData.getFaces().getIndexBuffer().capacity(); i += 3) {
                drawOrder.put(objData.getFaces().getIndexBuffer().get(i));
                drawOrder.put(objData.getFaces().getIndexBuffer().get(i + 1));
                drawOrder.put(objData.getFaces().getIndexBuffer().get(i + 1));
                drawOrder.put(objData.getFaces().getIndexBuffer().get(i + 2));
                drawOrder.put(objData.getFaces().getIndexBuffer().get(i + 2));
                drawOrder.put(objData.getFaces().getIndexBuffer().get(i));
            }

            return (new Object3DData(objData.getVertexBuffer())).setDrawOrder(drawOrder).setVertexNormalsArrayBuffer(objData.getVertexNormalsBuffer()).setColor(objData.getColor()).setDrawMode(1);
        } catch (Exception var3) {
            Log.e("Object3DBuilder", var3.getMessage(), var3);
            return objData;
        }
    }

    public static Object3DData buildFaceNormals(Object3DData obj) {
        if (obj.getDrawMode() != 4) {
            return null;
        } else {
            FloatBuffer vertexBuffer = obj.getVertexArrayBuffer() != null ? obj.getVertexArrayBuffer() : obj.getVertexBuffer();
            if (vertexBuffer == null) {
                Log.v("Builder", "Generating face normals for '" + obj.getId() + "' I found that there is no vertex data");
                return null;
            } else {
                IntBuffer drawBuffer = obj.getDrawOrder();
                FloatBuffer normalsLines;
                int i;
                if (drawBuffer != null) {
                    Log.v("Builder", "Generating face normals for '" + obj.getId() + "' using indices...");
                    i = 6 * (drawBuffer.capacity() / 3) * 4;
                    normalsLines = createNativeByteBuffer(i).asFloatBuffer();
                    drawBuffer.position(0);

                    for (i = 0; i < drawBuffer.capacity(); i += 3) {
                        int v1 = drawBuffer.get() * 3;
                        int v2 = drawBuffer.get() * 3;
                        int v3 = drawBuffer.get() * 3;
                        float[][] normalLine = Math3DUtils.calculateFaceNormal(new float[]{vertexBuffer.get(v1), vertexBuffer.get(v1 + 1), vertexBuffer.get(v1 + 2)}, new float[]{vertexBuffer.get(v2), vertexBuffer.get(v2 + 1), vertexBuffer.get(v2 + 2)}, new float[]{vertexBuffer.get(v3), vertexBuffer.get(v3 + 1), vertexBuffer.get(v3 + 2)});
                        normalsLines.put(normalLine[0]).put(normalLine[1]);
                    }
                } else {
                    if (vertexBuffer.capacity() % 9 != 0) {
                        Log.v("Builder", "Generating face normals for '" + obj.getId() + "' I found that vertices are not multiple of 9 (3*3): " + vertexBuffer.capacity());
                        return null;
                    }

                    Log.v("Builder", "Generating face normals for '" + obj.getId() + "'...");
                    normalsLines = createNativeByteBuffer(6 * vertexBuffer.capacity() / 9 * 4).asFloatBuffer();
                    vertexBuffer.position(0);

                    for (i = 0; i < vertexBuffer.capacity() / 3 / 3; ++i) {
                        float[][] normalLine = Math3DUtils.calculateFaceNormal(new float[]{vertexBuffer.get(), vertexBuffer.get(), vertexBuffer.get()}, new float[]{vertexBuffer.get(), vertexBuffer.get(), vertexBuffer.get()}, new float[]{vertexBuffer.get(), vertexBuffer.get(), vertexBuffer.get()});
                        normalsLines.put(normalLine[0]).put(normalLine[1]);
                        String var11 = normalLine[0][0] + "," + normalLine[0][1] + "," + normalLine[0][2] + "-" + normalLine[1][0] + "," + normalLine[1][1] + "," + normalLine[1][2];
                    }
                }

                return (new Object3DData(normalsLines)).setDrawMode(1).setColor(obj.getColor()).setPosition(obj.getPosition()).setVersion(1);
            }
        }
    }

    public static AnimatedModel buildSkeleton(AnimatedModel animatedModel) {
        float[] identity = new float[16];
        Matrix.setIdentityM(identity, 0);
        AnimatedModel skeleton = new AnimatedModel(createNativeByteBuffer(animatedModel.getJointCount() * 3 * 3 * 4).asFloatBuffer());
        skeleton.setVertexNormalsArrayBuffer(createNativeByteBuffer(animatedModel.getJointCount() * 3 * 3 * 4).asFloatBuffer());
        skeleton.setDrawMode(4);
        skeleton.setRootJoint(animatedModel.getRootJoint().clone(), animatedModel.getJointCount(), animatedModel.getBoneCount(), true);
        skeleton.setJointIds(createNativeByteBuffer(skeleton.getJointCount() * 3 * 3 * 4).asFloatBuffer());
        skeleton.doAnimation(animatedModel.getAnimation());
        skeleton.setVertexWeights(createNativeByteBuffer(skeleton.getJointCount() * 3 * 3 * 4).asFloatBuffer());
        skeleton.setPosition(animatedModel.getPosition());
        skeleton.setScale(animatedModel.getScale());
        Log.i("Object3DBuilder", "Building " + skeleton.getJointCount() + " bones...");
        buildBones(skeleton, skeleton.getRootJoint(), identity, new float[]{0.0F, 0.0F, 0.0F}, -1, animatedModel.getVertexBuffer());
        skeleton.setId(animatedModel.getId() + "-skeleton");
        return skeleton;
    }

    private static void buildBones(AnimatedModel animatedModel, Joint joint, float[] parentTransform, float[] parentPoint, int parentJoinIndex, FloatBuffer vertexBuffer) {
        float[] point = new float[4];
        float[] transform = new float[16];
        Matrix.multiplyMM(transform, 0, parentTransform, 0, joint.getBindLocalTransform(), 0);
        Matrix.multiplyMV(point, 0, transform, 0, new float[]{0.0F, 0.0F, 0.0F, 1.0F}, 0);
        float[] v = Math3DUtils.substract(point, parentPoint);
        float[] point1 = new float[]{point[0], point[1], point[2] - Matrix.length(v[0], v[1], v[2]) * 0.05F};
        float[] point2 = new float[]{point[0], point[1], point[2] + Matrix.length(v[0], v[1], v[2]) * 0.05F};
        float[] normal = Math3DUtils.calculateFaceNormal2(parentPoint, point1, point2);
        animatedModel.getVertexArrayBuffer().put(parentPoint[0]);
        animatedModel.getVertexArrayBuffer().put(parentPoint[1]);
        animatedModel.getVertexArrayBuffer().put(parentPoint[2]);
        animatedModel.getVertexArrayBuffer().put(point1[0]);
        animatedModel.getVertexArrayBuffer().put(point1[1]);
        animatedModel.getVertexArrayBuffer().put(point1[2]);
        animatedModel.getVertexArrayBuffer().put(point2[0]);
        animatedModel.getVertexArrayBuffer().put(point2[1]);
        animatedModel.getVertexArrayBuffer().put(point2[2]);
        animatedModel.getVertexNormalsArrayBuffer().put(normal);
        animatedModel.getVertexNormalsArrayBuffer().put(normal);
        animatedModel.getVertexNormalsArrayBuffer().put(normal);
        animatedModel.getJointIds().put((float) parentJoinIndex);
        animatedModel.getJointIds().put((float) parentJoinIndex);
        animatedModel.getJointIds().put((float) parentJoinIndex);

        int i;
        for (i = 3; i < 9; ++i) {
            animatedModel.getJointIds().put((float) joint.getIndex());
        }

        for (i = 0; i < 9; i += 3) {
            animatedModel.getVertexWeights().put(parentJoinIndex >= 0 ? 1.0F : 0.0F);
            animatedModel.getVertexWeights().put(0.0F);
            animatedModel.getVertexWeights().put(0.0F);
        }

        Iterator var14 = joint.getChildren().iterator();

        while (var14.hasNext()) {
            Joint child = (Joint) var14.next();
            buildBones(animatedModel, child, transform, point, joint.getIndex(), vertexBuffer);
        }

    }

    private static ByteBuffer createNativeByteBuffer(int length) {
        ByteBuffer bb = ByteBuffer.allocateDirect(length);
        bb.order(ByteOrder.nativeOrder());
        return bb;
    }
}
