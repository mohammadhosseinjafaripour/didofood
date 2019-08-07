//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.wavefront;

import android.util.Log;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.Material;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.Tuple3;
import java.io.BufferedReader;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class WavefrontLoaderMaterials {
    public Map<String, Material> materials;
    public String mfnm;

    private WavefrontLoaderMaterials(String mtlFnm) {
        this.materials = new LinkedHashMap();
        this.mfnm = mtlFnm;
    }

    public void readMaterials(BufferedReader br) {
        Log.v("materials", "Reading material...");

        try {
            Material currMaterial = null;

            String line;
            while((line = br.readLine()) != null) {
                line = line.trim();
                if (line.length() != 0) {
                    String name;
                    if (line.startsWith("newmtl ")) {
                        if (currMaterial != null) {
                            this.materials.put(currMaterial.getName(), currMaterial);
                        }

                        name = line.substring(7);
                        Log.d("Loader", "New material found: " + name);
                        currMaterial = new Material(name);
                    } else if (line.startsWith("map_Kd ")) {
                        name = line.substring(7);
                        Log.d("Loader", "New texture found: " + name);
                        currMaterial.setTexture(name);
                    } else if (line.startsWith("Ka ")) {
                        currMaterial.setKa(this.readTuple3(line));
                    } else if (line.startsWith("Kd ")) {
                        currMaterial.setKd(this.readTuple3(line));
                    } else if (line.startsWith("Ks ")) {
                        currMaterial.setKs(this.readTuple3(line));
                    } else {
                        float val;
                        if (line.startsWith("Ns ")) {
                            val = Float.valueOf(line.substring(3));
                            currMaterial.setNs(val);
                        } else if (line.charAt(0) == 'd') {
                            val = Float.valueOf(line.substring(2));
                            currMaterial.setD(val);
                        } else if (line.startsWith("Tr ")) {
                            val = Float.valueOf(line.substring(3));
                            currMaterial.setD(1.0F - val);
                        } else if (!line.startsWith("illum ") && line.charAt(0) != '#') {
                            System.out.println("Ignoring MTL line: " + line);
                        }
                    }
                }
            }

            if (currMaterial != null) {
                this.materials.put(currMaterial.getName(), currMaterial);
            }
        } catch (Exception var5) {
            Log.e("materials", var5.getMessage(), var5);
        }

    }

    private Tuple3 readTuple3(String line) {
        StringTokenizer tokens = new StringTokenizer(line, " ");
        tokens.nextToken();

        try {
            float x = Float.parseFloat(tokens.nextToken());
            float y = Float.parseFloat(tokens.nextToken());
            float z = Float.parseFloat(tokens.nextToken());
            return new Tuple3(x, y, z);
        } catch (NumberFormatException var6) {
            System.out.println(var6.getMessage());
            return null;
        }
    }

    public void showMaterials() {
        if (this.materials != null && !this.materials.isEmpty()) {
            Log.i("WavefrontLoader", "No. of materials: " + this.materials.size());
            Iterator var1 = this.materials.values().iterator();

            while(var1.hasNext()) {
                Material m = (Material)var1.next();
                m.showMaterial();
            }

        } else {
            Log.i("WavefrontLoader", "No materials available");
        }
    }

    public Material getMaterial(String name) {
        return (Material)this.materials.get(name);
    }
}
