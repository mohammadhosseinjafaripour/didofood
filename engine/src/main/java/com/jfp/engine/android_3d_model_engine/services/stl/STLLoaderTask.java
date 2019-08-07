//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.stl;

import android.app.Activity;
import android.net.Uri;
import android.util.Log;
import com.jfp.engine.android_3d_model_engine.model.Object3DData;
import com.jfp.engine.android_3d_model_engine.services.LoaderTask;
import com.jfp.engine.android_3d_model_engine.services.LoaderTask.Callback;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.Faces;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.ModelDimensions;
import java.io.IOException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Collections;
import java.util.List;

public final class STLLoaderTask extends LoaderTask {
    private STLFileReader stlFileReader;

    public STLLoaderTask(Activity parent, Uri uri, Callback callback) {
        super(parent, uri, callback);
    }

    protected List<Object3DData> build() throws IOException {
        this.stlFileReader = new STLFileReader(new URL(this.uri.toString()));
        int totalFaces = this.stlFileReader.getNumOfFacets()[0];
        Log.i("STLLoaderTask", "Num of objects: " + this.stlFileReader.getNumOfObjects());
        Log.i("STLLoaderTask", "Found '" + totalFaces + "' facets");
        Log.i("STLLoaderTask", "Parsing messages: " + this.stlFileReader.getParsingMessages());
        FloatBuffer normalsBuffer = createNativeByteBuffer(totalFaces * 3 * 3 * 4).asFloatBuffer();
        FloatBuffer vertexBuffer = createNativeByteBuffer(totalFaces * 3 * 3 * 4).asFloatBuffer();
        ModelDimensions modelDimensions = new ModelDimensions();
        Object3DData data3D = (new Object3DData(vertexBuffer)).setVertexNormalsArrayBuffer(normalsBuffer);
        data3D.setDimensions(modelDimensions);
        data3D.setDrawUsingArrays(true);
        data3D.setDrawMode(4);
        if (totalFaces > 0) {
            data3D.setFaces(new Faces(totalFaces));
        }

        data3D.setId(this.uri.toString());
        return Collections.singletonList(data3D);
    }

    protected void build(List<Object3DData> datas) throws Exception {
        int counter = 0;

        try {
            Object3DData data = (Object3DData)datas.get(0);
            double[] normal = new double[3];
            double[][] vertices = new double[3][3];
            int normalCounter = 0;
            int vertexCounter = 0;
            FloatBuffer normalsBuffer = data.getVertexNormalsArrayBuffer();
            FloatBuffer vertexBuffer = data.getVertexArrayBuffer();
            ModelDimensions modelDimensions = data.getDimensions();
            int totalFaces = this.stlFileReader.getNumOfFacets()[0];
            boolean first = true;

            while(this.stlFileReader.getNextFacet(normal, vertices) && counter++ < totalFaces) {
                normalsBuffer.put(normalCounter++, (float)normal[0]);
                normalsBuffer.put(normalCounter++, (float)normal[1]);
                normalsBuffer.put(normalCounter++, (float)normal[2]);
                normalsBuffer.put(normalCounter++, (float)normal[0]);
                normalsBuffer.put(normalCounter++, (float)normal[1]);
                normalsBuffer.put(normalCounter++, (float)normal[2]);
                normalsBuffer.put(normalCounter++, (float)normal[0]);
                normalsBuffer.put(normalCounter++, (float)normal[1]);
                normalsBuffer.put(normalCounter++, (float)normal[2]);
                vertexBuffer.put(vertexCounter++, (float)vertices[0][0]);
                vertexBuffer.put(vertexCounter++, (float)vertices[0][1]);
                vertexBuffer.put(vertexCounter++, (float)vertices[0][2]);
                vertexBuffer.put(vertexCounter++, (float)vertices[1][0]);
                vertexBuffer.put(vertexCounter++, (float)vertices[1][1]);
                vertexBuffer.put(vertexCounter++, (float)vertices[1][2]);
                vertexBuffer.put(vertexCounter++, (float)vertices[2][0]);
                vertexBuffer.put(vertexCounter++, (float)vertices[2][1]);
                vertexBuffer.put(vertexCounter++, (float)vertices[2][2]);
                if (first) {
                    modelDimensions.set((float)vertices[0][0], (float)vertices[0][1], (float)vertices[0][2]);
                    first = false;
                }

                modelDimensions.update((float)vertices[0][0], (float)vertices[0][1], (float)vertices[0][2]);
                modelDimensions.update((float)vertices[1][0], (float)vertices[1][1], (float)vertices[1][2]);
                modelDimensions.update((float)vertices[2][0], (float)vertices[2][1], (float)vertices[2][2]);
            }

            Log.i("STLLoaderTask", "Building 3D object...");
            data.centerAndScale(5.0F, new float[]{0.0F, 0.0F, 0.0F});
        } catch (Exception var20) {
            Log.e("STLLoaderTask", "Face '" + counter + "'" + var20.getMessage(), var20);
            throw var20;
        } finally {
            try {
                this.stlFileReader.close();
            } catch (IOException var19) {
                throw var19;
            }
        }
    }

    private static ByteBuffer createNativeByteBuffer(int length) {
        ByteBuffer bb = ByteBuffer.allocateDirect(length);
        bb.order(ByteOrder.nativeOrder());
        return bb;
    }
}
