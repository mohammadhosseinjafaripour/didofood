//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.util.android;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog.Builder;
import android.content.Context;
import android.content.Intent;
import android.content.DialogInterface.OnClickListener;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build.VERSION;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class ContentUtils {
    private static Map<String, Uri> documentsProvided = new HashMap();
    private static ThreadLocal<Activity> currentActivity = new ThreadLocal();
    private static File currentDir = null;

    public ContentUtils() {
    }

    public static void printTouchCapabilities(PackageManager packageManager) {
        if (packageManager.hasSystemFeature("android.hardware.touchscreen.multitouch")) {
            Log.i("utils", "System supports multitouch (2 fingers)");
        }

        if (packageManager.hasSystemFeature("android.hardware.touchscreen.multitouch.distinct")) {
            Log.i("utils", "System supports advanced multitouch (multiple fingers)");
        }

    }


    private static Activity getCurrentActivity() {
        return (Activity)currentActivity.get();
    }

    public static void setCurrentDir(File file) {
        currentDir = file;
    }

    public static void clearDocumentsProvided() {
        documentsProvided.clear();
    }

    public static void provideAssets(Activity activity) {
        documentsProvided.clear();

        try {
            String[] var1 = activity.getAssets().list("models");
            int var2 = var1.length;

            for(int var3 = 0; var3 < var2; ++var3) {
                String document = var1[var3];
                documentsProvided.put(document, Uri.parse("assets://assets/models/" + document));
            }
        } catch (IOException var5) {
            Log.e("ContentUtils", "Error listing assets from models folder", var5);
        }

    }

    public static void addUri(String name, Uri uri) {
        documentsProvided.put(name, uri);
        Log.i("ContentUtils", "Added (" + name + ") " + uri);
    }

    public static Uri getUri(String name) {
        return (Uri)documentsProvided.get(name);
    }

    public static InputStream getInputStream(String path) throws IOException {
        Uri uri = getUri(path);
        if (uri == null && currentDir != null) {
            uri = Uri.parse("file://" + (new File(currentDir, path)).getAbsolutePath());
        }

        if (uri != null) {
            return getInputStream(uri);
        } else {
            Log.w("ContentUtils", "Media not found: " + path);
            Log.w("ContentUtils", "Available media: " + documentsProvided);
            return null;
        }
    }

    public static InputStream getInputStream(URI uri) throws IOException {
        return getInputStream(Uri.parse(uri.toString()));
    }

    public static InputStream getInputStream(Uri uri) throws IOException {
        Log.i("ContentUtils", "Opening stream " + uri.getPath());
        if (uri.getScheme().equals("assets")) {
            Log.i("ContentUtils", "Opening asset: " + uri.getPath());
            return getCurrentActivity().getAssets().open(uri.getPath().substring(1));
        } else {
            return !uri.getScheme().equals("http") && !uri.getScheme().equals("https") ? getCurrentActivity().getContentResolver().openInputStream(uri) : (new URL(uri.toString())).openStream();
        }
    }

    public static Intent createGetContentIntent(String mimeType) {
        boolean isKitKat = VERSION.SDK_INT >= 19;
        return isKitKat ? createGetMultipleContentIntent(mimeType) : createGetSingleContentIntent(mimeType);
    }

    @TargetApi(19)
    private static Intent createGetMultipleContentIntent(String mimeType) {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.setType(mimeType);
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        intent.addCategory("android.intent.category.OPENABLE");
        return intent;
    }

    @TargetApi(19)
    private static Intent createGetSingleContentIntent(String mimeType) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType(mimeType);
        intent.addCategory("android.intent.category.OPENABLE");
        return intent;
    }

    public static void showDialog(Activity activity, String title, CharSequence message, String positiveButtonLabel, String negativeButtonLabel, OnClickListener listener) {
        Builder builder = new Builder(activity);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.setPositiveButton(positiveButtonLabel, listener);
        builder.setNegativeButton(negativeButtonLabel, listener);
        builder.create().show();
    }

    public static void showListDialog(Activity activity, String title, String[] options, OnClickListener listener) {
        Builder builder = new Builder(activity);
        builder.setTitle(title).setItems(options, listener);
        builder.create().show();
    }

    public static void setThreadActivity(Activity currentActivity) {
        Log.i("ContentUtils", "Current activity thread: " + Thread.currentThread().getName());
        ContentUtils.currentActivity.set(currentActivity);
    }

    public static void createChooserDialog(Context context, String title, CharSequence message, List<String> fileListAssets, String fileRegex, com.jfp.engine.util.android.AssetUtils.Callback callback) {
        Builder builder = new Builder(context);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.setNegativeButton("Cancel", (dialog, which) -> {
            callback.onClick((String)null);
        });
        List<String> fileListModels = new ArrayList();
        Iterator var8 = fileListAssets.iterator();

        while(var8.hasNext()) {
            String file = (String)var8.next();
            if (file.matches(fileRegex)) {
                fileListModels.add(file);
            }
        }

        String[] fileListArray = new String[fileListModels.size()];

        for(int i = 0; i < fileListModels.size(); ++i) {
            String model = (String)fileListModels.get(i);
            fileListArray[i] = model.substring(model.lastIndexOf("/") + 1);
        }

        builder.setItems(fileListArray, (dialog, which) -> {
            documentsProvided.clear();
            Iterator var5 = fileListAssets.iterator();

            while(var5.hasNext()) {
                String asset = (String)var5.next();
                documentsProvided.put(asset.substring(asset.lastIndexOf("/") + 1), Uri.parse(asset));
            }

            callback.onClick((String)fileListModels.get(which));
        });
        builder.create().show();
    }

    public static List<String> getIndex(String indexURL) {
        try {
            List<String> ret = new ArrayList();
            InputStream is = (new URL(indexURL)).openStream();
            Throwable var3 = null;

            try {
                BufferedReader br = new BufferedReader(new InputStreamReader(is));

                String line;
                while((line = br.readLine()) != null) {
                    ret.add(line);
                }
            } catch (Throwable var14) {
                var3 = var14;
                throw var14;
            } finally {
                if (is != null) {
                    if (var3 != null) {
                        try {
                            is.close();
                        } catch (Throwable var13) {
                            var3.addSuppressed(var13);
                        }
                    } else {
                        is.close();
                    }
                }

            }

            return ret;
        } catch (IOException var16) {
            Log.e("ContentUtils", "Error listing assets from " + indexURL, var16);
            return null;
        }
    }

    @FunctionalInterface
    public interface Callback {
        void onClick(String var1);
    }
}
