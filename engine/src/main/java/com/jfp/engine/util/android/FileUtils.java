//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.util.android;

import android.os.Build.VERSION;
import android.os.Environment;
import android.util.Log;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class FileUtils {
    public FileUtils() {
    }

    public static boolean isExternalStorageReadable() {
        String state = Environment.getExternalStorageState();
        return "mounted".equals(state) || "mounted_ro".equals(state);
    }


    private static File addParentFile(File folder, List<File> fileList) {
        File parentFile = null;
        if (folder != null) {
            if (!Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).equals(folder) && !Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).equals(folder) && !Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).equals(folder) && (VERSION.SDK_INT < 19 || !Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).equals(folder)) && (!isExternalStorageReadable() || !Environment.getExternalStorageDirectory().equals(folder))) {
                parentFile = folder.getParentFile();
            }

            fileList.add(0, parentFile);
        }

        return parentFile;
    }

    private static List<File> listFiles(File folder, String fileRegex) {
        List<File> ret = new ArrayList();
        if (folder == null) {
            ret.add(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
            ret.add(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES));
            ret.add(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM));
            if (VERSION.SDK_INT >= 19) {
                ret.add(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS));
            }

            if (isExternalStorageReadable()) {
                ret.add(Environment.getExternalStorageDirectory());
            }

            ret.add(new File("/"));
            Iterator it = ret.iterator();

            while (it.hasNext()) {
                if (!((File) it.next()).exists()) {
                    it.remove();
                }
            }
        } else {
            Log.i("FileUtils", "Listing files... " + folder.getAbsolutePath());

            try {
                File[] children = folder.listFiles((file) -> {
                    return !file.isHidden() && file.exists() && (file.isDirectory() || file.getName().matches(fileRegex));
                });
                if (children != null) {
                    ret.addAll(Arrays.asList(children));
                }
            } catch (Exception var4) {
                Log.e("FileUtils", "Error opening directory " + folder.getAbsolutePath());
            }
        }

        Collections.sort(ret, (o1, o2) -> {
            return o1.getName().compareToIgnoreCase(o2.getName());
        });
        return ret;
    }

    private static String[] getFilenames(File upLevelFile, List<File> files) {
        String[] filenames = new String[files.size()];

        for (int i = 0; i < files.size(); ++i) {
            if (files.get(i) != null && upLevelFile != files.get(i)) {
                filenames[i] = ((File) files.get(i)).getName();
                if ("".equals(filenames[i])) {
                    filenames[i] = "/";
                }
            } else {
                filenames[i] = "..";
            }
        }

        return filenames;
    }
}
