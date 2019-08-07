//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.wavefront;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class WavefrontLoaderFaceMaterials {
    private HashMap<Integer, String> faceMats = new HashMap();
    private HashMap<String, Integer> matCount = new HashMap();

    public WavefrontLoaderFaceMaterials() {
    }

    public void addUse(int faceIdx, String matName) {
        if (this.faceMats.containsKey(faceIdx)) {
            System.out.println("Face index " + faceIdx + " changed to use material " + matName);
        }

        this.faceMats.put(faceIdx, matName);
        if (this.matCount.containsKey(matName)) {
            int i = (Integer)this.matCount.get(matName) + 1;
            this.matCount.put(matName, i);
        } else {
            this.matCount.put(matName, 1);
        }

    }

    public String findMaterial(int faceIdx) {
        return (String)this.faceMats.get(faceIdx);
    }

    public void showUsedMaterials() {
        System.out.println("No. of materials used: " + this.faceMats.size());
        Set<String> keys = this.matCount.keySet();
        Iterator iter = keys.iterator();

        while(iter.hasNext()) {
            String matName = (String)iter.next();
            int count = (Integer)this.matCount.get(matName);
            System.out.print(matName + ": " + count);
            System.out.println();
        }

    }

    public boolean isEmpty() {
        return this.faceMats.isEmpty() || this.matCount.isEmpty();
    }
}
