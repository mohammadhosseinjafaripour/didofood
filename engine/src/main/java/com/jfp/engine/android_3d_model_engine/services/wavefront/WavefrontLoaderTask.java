//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.wavefront;

import android.app.Activity;
import android.net.Uri;
import android.util.Log;
import com.jfp.engine.android_3d_model_engine.model.Object3DData;
import com.jfp.engine.android_3d_model_engine.services.LoaderTask;
import com.jfp.engine.android_3d_model_engine.services.Object3DBuilder;
import com.jfp.engine.android_3d_model_engine.services.LoaderTask.Callback;
import com.jfp.engine.util.android.ContentUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

public class WavefrontLoaderTask extends LoaderTask {
    public WavefrontLoaderTask(Activity parent, Uri uri, Callback callback) {
        super(parent, uri, callback);
    }

    protected List<Object3DData> build() throws IOException {
        InputStream params0 = ContentUtils.getInputStream(this.uri);
        WavefrontLoader wfl = new WavefrontLoader("");
        this.publishProgress(new Integer[]{0});
        wfl.analyzeModel(params0);
        params0.close();
        this.publishProgress(new Integer[]{1});
        wfl.allocateBuffers();
        wfl.reportOnModel();
        Object3DData data3D = new Object3DData(wfl.getVerts(), wfl.getNormals(), wfl.getTexCoords(), wfl.getFaces(), wfl.getFaceMats(), wfl.getMaterials());
        data3D.setId(this.uri.getPath());
        data3D.setUri(this.uri);
        data3D.setLoader(wfl);
        data3D.setDrawMode(4);
        data3D.setDimensions(data3D.getLoader().getDimensions());
        return Collections.singletonList(data3D);
    }

    protected void build(List<Object3DData> datas) throws Exception {
        InputStream stream = ContentUtils.getInputStream(this.uri);

        try {
            Object3DData data = (Object3DData)datas.get(0);
            this.publishProgress(new Integer[]{2});
            data.getLoader().loadModel(stream);
            stream.close();
            this.publishProgress(new Integer[]{3});
            data.centerScale();
            data.setScale(new float[]{5.0F, 5.0F, 5.0F});
            data.setDrawMode(4);
            this.publishProgress(new Integer[]{4});
            Object3DBuilder.generateArrays(data);
            this.publishProgress(new Integer[]{5});
        } catch (Exception var4) {
            Log.e("Object3DBuilder", var4.getMessage(), var4);
            throw var4;
        }
    }
}
