//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services;

import android.app.Activity;
import android.app.ProgressDialog;
import android.net.Uri;
import android.os.AsyncTask;
import com.jfp.engine.android_3d_model_engine.model.Object3DData;
import java.util.List;

public abstract class LoaderTask extends AsyncTask<Void, Integer, List<Object3DData>> {
    protected final Uri uri;
    private final LoaderTask.Callback callback;
//    private final ProgressDialog dialog;

    public LoaderTask(Activity parent, Uri uri, LoaderTask.Callback callback) {
        this.uri = uri;
//        this.dialog = new ProgressDialog(parent);
        this.callback = callback;
    }

    protected void onPreExecute() {
        super.onPreExecute();
//        this.dialog.setMessage("Loading...");
//        this.dialog.setCancelable(false);
//        this.dialog.show();
    }

    protected List<Object3DData> doInBackground(Void... params) {
        try {
            this.callback.onStart();
            List<Object3DData> data = this.build();
            this.build(data);
            this.callback.onLoadComplete(data);
            return data;
        } catch (Exception var3) {
            this.callback.onLoadError(var3);
            return null;
        }
    }

    protected abstract List<Object3DData> build() throws Exception;

    protected abstract void build(List<Object3DData> var1) throws Exception;

    protected void onProgressUpdate(Integer... values) {
        super.onProgressUpdate(values);
        switch(values[0]) {
//        case 0:
//            this.dialog.setMessage("Analyzing model...");
//            break;
//        case 1:
//            this.dialog.setMessage("Allocating memory...");
//            break;
//        case 2:
//            this.dialog.setMessage("Loading data...");
//            break;
//        case 3:
//            this.dialog.setMessage("Scaling object...");
//            break;
//        case 4:
//            this.dialog.setMessage("Building 3D model...");
//        case 5:
        }

    }

    protected void onPostExecute(List<Object3DData> data) {
        super.onPostExecute(data);
//        if (this.dialog.isShowing()) {
//            this.dialog.dismiss();
//        }

    }

    public interface Callback {
        void onStart();

        void onLoadError(Exception var1);

        void onLoadComplete(List<Object3DData> var1);
    }
}
