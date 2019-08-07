//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.drawer;

import android.util.Log;
import com.jfp.engine.android_3d_model_engine.model.AnimatedModel;
import com.jfp.engine.android_3d_model_engine.model.Object3D;
import com.jfp.engine.android_3d_model_engine.model.Object3DData;
import java.io.IOException;

public class DrawerFactory {
    private Object3D object3dv1;
    private Object3D object3dv2;
    private Object3D object3dv3;
    private Object3D object3dv4;
    private Object3D object3dv5;
    private Object3D object3dv6;
    private Object3D object3dv7;
    private Object3D object3dv8;
    private Object3D object3dv9;
    private Object3D object3dv91;
    private Object3D object3dv10;
    private Object3D object3dv11;
    private Object3D object3dv12;

    public DrawerFactory() {
    }

    public Object3D getBoundingBoxDrawer() {
        return this.object3dv2;
    }

    public Object3D getFaceNormalsDrawer() {
        return this.object3dv1;
    }

    public Object3D getPointDrawer() {
        if (this.object3dv1 == null) {
            this.object3dv1 = new Object3DV1();
        }

        return this.object3dv1;
    }

    public Object3D getDrawer(Object3DData obj, boolean usingTextures, boolean usingLights, boolean usingAnimation) throws IOException {
        if (this.object3dv2 == null) {
            try {
                this.getPointDrawer();
                this.object3dv2 = new Object3DV2();
                this.object3dv3 = new Object3DV3();
                this.object3dv4 = new Object3DV4();
                this.object3dv5 = new Object3DV5();
                this.object3dv6 = new Object3DV6();
                this.object3dv7 = new Object3DV7();
                this.object3dv8 = new Object3DV8();
                this.object3dv9 = new Object3DV9();
                this.object3dv91 = new Object3DV91();
                this.object3dv10 = new Object3DV10();
                this.object3dv11 = new Object3DV11();
                this.object3dv12 = new Object3DV12();
            } catch (Exception var9) {
                Log.e("Object3DBuilder", "Error creating drawer: " + var9.getMessage(), var9);
            }
        }

        boolean isAnimated = usingAnimation && obj instanceof AnimatedModel && ((AnimatedModel)obj).getAnimation() != null;
        boolean isUsingLights = usingLights && (obj.getNormals() != null || obj.getVertexNormalsArrayBuffer() != null);
        boolean isTextured = usingTextures && obj.getTextureData() != null && obj.getTextureCoordsArrayBuffer() != null;
        boolean isColoured = obj.getVertexColorsArrayBuffer() != null;
        if (isAnimated) {
            if (isUsingLights) {
                if (isTextured) {
                    if (!isColoured) {
                        return this.object3dv9;
                    } else {
                        Log.w("Object3DBuilder", "No drawer for this object");
                        return null;
                    }
                } else {
                    return isColoured ? this.object3dv11 : this.object3dv10;
                }
            } else if (isTextured) {
                if (!isColoured) {
                    return this.object3dv91;
                } else {
                    Log.w("Object3DBuilder", "No drawer for this object");
                    return null;
                }
            } else if (!isColoured) {
                return this.object3dv12;
            } else {
                Log.w("Object3DBuilder", "No drawer for this object");
                return null;
            }
        } else if (isUsingLights) {
            if (isTextured) {
                return isColoured ? this.object3dv6 : this.object3dv8;
            } else {
                return isColoured ? this.object3dv5 : this.object3dv7;
            }
        } else if (isTextured) {
            return isColoured ? this.object3dv4 : this.object3dv3;
        } else {
            return isColoured ? this.object3dv2 : this.object3dv1;
        }
    }
}
