//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.util.android;

import android.app.AlertDialog.Builder;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.widget.Toast;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AssetUtils {
    public AssetUtils() {
    }

    public static void createChooserDialog(Context context, String title, CharSequence message, String folder, String fileRegex, AssetUtils.Callback callback) {
        Builder builder = new Builder(context);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.setNegativeButton("Cancel", (dialog, which) -> {
            callback.onClick((String)null);
        });

        try {
            String[] fileList = listFiles(context, folder, fileRegex);
            builder.setItems(fileList, (dialog, which) -> {
                String selectedFile = fileList[which];
                callback.onClick(folder + "/" + selectedFile);
            });
        } catch (IOException var8) {
            Toast.makeText(context, "Error listing assets from " + folder, 1).show();
        }

        builder.create().show();
    }

    private static String[] listFiles(Context context, String folder, String fileRegex) throws IOException {
        List<String> ret = new ArrayList();
        String[] list = context.getAssets().list(folder);
        String[] var5 = list;
        int var6 = list.length;

        for(int var7 = 0; var7 < var6; ++var7) {
            String asset = var5[var7];
            if (asset.matches(fileRegex)) {
                ret.add(asset);
            }
        }

        return (String[])ret.toArray(new String[0]);
    }

    private static String[] getFilenames(File upLevelFile, List<File> files) {
        String[] filenames = new String[files.size()];

        for(int i = 0; i < files.size(); ++i) {
            if (files.get(i) != null && upLevelFile != files.get(i)) {
                filenames[i] = ((File)files.get(i)).getName();
            } else {
                filenames[i] = "..";
            }
        }

        return filenames;
    }

    @FunctionalInterface
    public interface Callback {
        void onClick(String var1);
    }
}
