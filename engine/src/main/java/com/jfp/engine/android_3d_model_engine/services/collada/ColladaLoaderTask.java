//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.collada;

import android.app.Activity;
import android.net.Uri;
import com.jfp.engine.android_3d_model_engine.model.Object3DData;
import com.jfp.engine.android_3d_model_engine.services.LoaderTask;
import com.jfp.engine.android_3d_model_engine.services.LoaderTask.Callback;
import com.jfp.engine.android_3d_model_engine.services.collada.entities.AnimatedModelData;
import com.jfp.engine.android_3d_model_engine.services.collada.loader.ColladaLoader;
import java.io.IOException;
import java.net.URL;
import java.util.List;

public class ColladaLoaderTask extends LoaderTask {
    AnimatedModelData modelData;

    public ColladaLoaderTask(Activity parent, Uri uri, Callback callback) {
        super(parent, uri, callback);
    }

    protected List<Object3DData> build() throws IOException {
        Object[] ret = ColladaLoader.buildAnimatedModel(new URL(this.uri.toString()));
        List<Object3DData> datas = (List)ret[1];
        this.modelData = (AnimatedModelData)ret[0];
        return datas;
    }

    protected void build(List<Object3DData> datas) throws Exception {
        ColladaLoader.populateAnimatedModel(new URL(this.uri.toString()), datas, this.modelData);
        if (datas.size() == 1) {
            ((Object3DData)datas.get(0)).centerAndScale(5.0F, new float[]{0.0F, 0.0F, 0.0F});
        } else {
            Object3DData.centerAndScale(datas, 5.0F, new float[]{0.0F, 0.0F, 0.0F});
        }

    }
}
