//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.util.android;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build.VERSION;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.File;

public class AndroidUtils {
    public AndroidUtils() {
    }

    @TargetApi(16)
    public static boolean checkPermission(Activity context, String permission, int callback) {
        if (VERSION.SDK_INT < 16) {
            return true;
        } else if (checkPermission(context, permission)) {
            return true;
        } else {
            requestPermission(context, permission, callback);
            return false;
        }
    }

    public static boolean checkPermission(Activity context, String permission) {
        int permissionCheck = ContextCompat.checkSelfPermission(context, permission);
        return permissionCheck == 0;
    }

    public static void requestPermission(Activity context, String permission, int callback) {
        ActivityCompat.requestPermissions(context, new String[]{permission}, callback);
    }

    public static void openUrl(Activity activity, String url) {
        Intent i = new Intent("android.intent.action.VIEW");
        i.setData(Uri.parse(url));
        activity.startActivity(i);
    }

    @FunctionalInterface
    public interface Callback {
        void onClick(File var1);
    }
}
