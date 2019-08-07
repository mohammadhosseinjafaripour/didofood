//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.wavefront;

import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.Tuple3;
import java.text.DecimalFormat;

public class WavefrontLoaderModelDimensions {
    public float leftPt = 0.0F;
    public float rightPt = 0.0F;
    public float topPt = 0.0F;
    public float bottomPt = 0.0F;
    public float farPt = 0.0F;
    public float nearPt = 0.0F;
    private DecimalFormat df = new DecimalFormat("0.##");

    public WavefrontLoaderModelDimensions() {
    }

    public void set(float x, float y, float z) {
        this.rightPt = x;
        this.leftPt = x;
        this.topPt = y;
        this.bottomPt = y;
        this.nearPt = z;
        this.farPt = z;
    }

    public void update(float x, float y, float z) {
        if (x > this.rightPt) {
            this.rightPt = x;
        }

        if (x < this.leftPt) {
            this.leftPt = x;
        }

        if (y > this.topPt) {
            this.topPt = y;
        }

        if (y < this.bottomPt) {
            this.bottomPt = y;
        }

        if (z > this.nearPt) {
            this.nearPt = z;
        }

        if (z < this.farPt) {
            this.farPt = z;
        }

    }

    public float getWidth() {
        return this.rightPt - this.leftPt;
    }

    public float getHeight() {
        return this.topPt - this.bottomPt;
    }

    public float getDepth() {
        return this.nearPt - this.farPt;
    }

    public float getLargest() {
        float height = this.getHeight();
        float depth = this.getDepth();
        float largest = this.getWidth();
        if (height > largest) {
            largest = height;
        }

        if (depth > largest) {
            largest = depth;
        }

        return largest;
    }

    public Tuple3 getCenter() {
        float xc = (this.rightPt + this.leftPt) / 2.0F;
        float yc = (this.topPt + this.bottomPt) / 2.0F;
        float zc = (this.nearPt + this.farPt) / 2.0F;
        return new Tuple3(xc, yc, zc);
    }

    public void reportDimensions() {
        Tuple3 center = this.getCenter();
        System.out.println("x Coords: " + this.df.format((double)this.leftPt) + " to " + this.df.format((double)this.rightPt));
        System.out.println("  Mid: " + this.df.format((double)center.getX()) + "; Width: " + this.df.format((double)this.getWidth()));
        System.out.println("y Coords: " + this.df.format((double)this.bottomPt) + " to " + this.df.format((double)this.topPt));
        System.out.println("  Mid: " + this.df.format((double)center.getY()) + "; Height: " + this.df.format((double)this.getHeight()));
        System.out.println("z Coords: " + this.df.format((double)this.nearPt) + " to " + this.df.format((double)this.farPt));
        System.out.println("  Mid: " + this.df.format((double)center.getZ()) + "; Depth: " + this.df.format((double)this.getDepth()));
    }
}
