//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services;

import com.jfp.engine.android_3d_model_engine.model.Object3DData;
import java.util.List;

public interface LoaderTaskCallback {
    void onStart();

    void onLoadError(Exception var1);

    void onLoadComplete(List<Object3DData> var1);
}
