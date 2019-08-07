//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.wavefront;

import android.opengl.GLES20;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.Tuple3;

public class WavefrontLoaderMaterial {
    private String name;
    private Tuple3 ka;
    private Tuple3 kd;
    private Tuple3 ks;
    private float ns;
    private float d;
    private String texFnm;
    private String texture;

    public WavefrontLoaderMaterial(String nm) {
        this.name = nm;
        this.d = 1.0F;
        this.ns = 0.0F;
        this.ka = null;
        this.kd = null;
        this.ks = null;
        this.texFnm = null;
        this.texture = null;
    }

    public void showMaterial() {
        System.out.println(this.name);
        if (this.ka != null) {
            System.out.println("  Ka: " + this.ka.toString());
        }

        if (this.kd != null) {
            System.out.println("  Kd: " + this.kd.toString());
        }

        if (this.ks != null) {
            System.out.println("  Ks: " + this.ks.toString());
        }

        if (this.ns != 0.0F) {
            System.out.println("  Ns: " + this.ns);
        }

        if (this.d != 1.0F) {
            System.out.println("  d: " + this.d);
        }

        if (this.texFnm != null) {
            System.out.println("  Texture file: " + this.texFnm);
        }

    }

    public boolean hasName(String nm) {
        return this.name.equals(nm);
    }

    public void setD(float val) {
        this.d = val;
    }

    public float getD() {
        return this.d;
    }

    public void setNs(float val) {
        this.ns = val;
    }

    public float getNs() {
        return this.ns;
    }

    public void setKa(Tuple3 t) {
        this.ka = t;
    }

    public Tuple3 getKa() {
        return this.ka;
    }

    public void setKd(Tuple3 t) {
        this.kd = t;
    }

    public Tuple3 getKd() {
        return this.kd;
    }

    public float[] getKdColor() {
        return this.kd == null ? null : new float[]{this.kd.getX(), this.kd.getY(), this.kd.getZ(), this.getD()};
    }

    public void setKs(Tuple3 t) {
        this.ks = t;
    }

    public Tuple3 getKs() {
        return this.ks;
    }

    public void setMaterialColors(GLES20 gl) {
    }

    public void setTexture(String t) {
        this.texture = t;
    }

    public String getTexture() {
        return this.texture;
    }

    String getName() {
        return this.name;
    }
}
