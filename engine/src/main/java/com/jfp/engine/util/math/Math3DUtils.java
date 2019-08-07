//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.util.math;

import android.opengl.Matrix;
import java.util.Locale;

public class Math3DUtils {
    public Math3DUtils() {
    }

    public static float[] calculateFaceNormal2(float[] v0, float[] v1, float[] v2) {
        float[] va = new float[]{v1[0] - v0[0], v1[1] - v0[1], v1[2] - v0[2]};
        float[] vb = new float[]{v2[0] - v0[0], v2[1] - v0[1], v2[2] - v0[2]};
        float[] n = new float[]{va[1] * vb[2] - va[2] * vb[1], va[2] * vb[0] - va[0] * vb[2], va[0] * vb[1] - va[1] * vb[0]};
        float modul = Matrix.length(n[0], n[1], n[2]);
        float[] vn = new float[]{n[0] / modul, n[1] / modul, n[2] / modul};
        return vn;
    }

    public static float[][] calculateFaceNormal(float[] v0, float[] v1, float[] v2) {
        float[] va = new float[]{v1[0] - v0[0], v1[1] - v0[1], v1[2] - v0[2]};
        float[] vb = new float[]{v2[0] - v0[0], v2[1] - v0[1], v2[2] - v0[2]};
        float[] n = new float[]{va[1] * vb[2] - va[2] * vb[1], va[2] * vb[0] - va[0] * vb[2], va[0] * vb[1] - va[1] * vb[0]};
        float modul = Matrix.length(n[0], n[1], n[2]);
        float[] vn = new float[]{n[0] / modul, n[1] / modul, n[2] / modul};
        float[] faceCenter = calculateFaceCenter(v0, v1, v2);
        float[] vn2 = new float[]{faceCenter[0] + vn[0], faceCenter[1] + vn[1], faceCenter[2] + vn[2]};
        String msg = "fNormal(" + v0[0] + "," + v0[1] + "," + v0[2] + "#" + v1[0] + "," + v1[1] + "," + v1[2] + "#" + v2[0] + "," + v2[1] + "," + v2[2] + ")#normal(" + vn[0] + "," + vn[1] + "," + vn[2] + ") center(" + faceCenter[0] + "," + faceCenter[1] + "," + faceCenter[2] + ") to(" + vn2[0] + "," + vn2[1] + "," + vn2[2] + ")";
        return new float[][]{faceCenter, vn2};
    }

    public static float[] calculateFaceCenter(float[] v0, float[] v1, float[] v2) {
        return new float[]{(v0[0] + v1[0] + v2[0]) / 3.0F, (v0[1] + v1[1] + v2[1]) / 3.0F, (v0[2] + v1[2] + v2[2]) / 3.0F};
    }

    /** @deprecated */
    public static float calculateDistanceOfIntersection(float[] rayPoint1, float[] rayPoint2, float[] target, float precision) {
        float raySteps = 100.0F;
        float objHalfWidth = precision / 2.0F;
        float length = Matrix.length(rayPoint2[0] - rayPoint1[0], rayPoint2[1] - rayPoint1[1], rayPoint2[2] - rayPoint1[2]);
        float lengthDiff = length / raySteps;
        float xDif = (rayPoint2[0] - rayPoint1[0]) / raySteps;
        float yDif = (rayPoint2[1] - rayPoint1[1]) / raySteps;
        float zDif = (rayPoint2[2] - rayPoint1[2]) / raySteps;

        for(int i = 0; (float)i < raySteps; ++i) {
            if (rayPoint1[0] + xDif * (float)i > target[0] - objHalfWidth && rayPoint1[0] + xDif * (float)i < target[0] + objHalfWidth && rayPoint1[1] + yDif * (float)i > target[1] - objHalfWidth && rayPoint1[1] + yDif * (float)i < target[1] + objHalfWidth && rayPoint1[2] + zDif * (float)i > target[2] - objHalfWidth && rayPoint1[2] + zDif * (float)i < target[2] + objHalfWidth) {
                return (float)i * lengthDiff;
            }
        }

        return -1.0F;
    }

    public static float[] substract(float[] a, float[] b) {
        return new float[]{a[0] - b[0], a[1] - b[1], a[2] - b[2]};
    }

    public static float[] divide(float[] a, float[] b) {
        return new float[]{a[0] / b[0], a[1] / b[1], a[2] / b[2]};
    }

    public static float[] divide(float[] a, float b) {
        return new float[]{a[0] / b, a[1] / b, a[2] / b};
    }

    public static float[] min(float[] a, float[] b) {
        return new float[]{Math.min(a[0], b[0]), Math.min(a[1], b[1]), Math.min(a[2], b[2])};
    }

    public static float[] max(float[] a, float[] b) {
        return new float[]{Math.max(a[0], b[0]), Math.max(a[1], b[1]), Math.max(a[2], b[2])};
    }

    public static void normalize(float[] a) {
        float length = Matrix.length(a[0], a[1], a[2]);
        a[0] /= length;
        a[1] /= length;
        a[2] /= length;
    }

    public static float[] crossProduct(float[] a, float[] b) {
        float x = a[1] * b[2] - a[2] * b[1];
        float y = a[2] * b[0] - a[0] * b[2];
        float z = a[0] * b[1] - a[1] * b[0];
        return new float[]{x, y, z};
    }

    public static float dotProduct(float[] a, float[] b) {
        return a[0] * b[0] + a[1] * b[1] + a[2] * b[2];
    }

    public static float[] multiply(float[] a, float t) {
        return new float[]{a[0] * t, a[1] * t, a[2] * t};
    }

    public static float[] add(float[] a, float[] b) {
        return new float[]{a[0] + b[0], a[1] + b[1], a[2] + b[2]};
    }

    public static String toString(float[] matrix, int indent) {
        StringBuilder ret = new StringBuilder();

        for(int i = 0; i < 4; ++i) {
            ret.append("\n");

            int j;
            for(j = 0; j < indent; ++j) {
                ret.append(" ");
            }

            for(j = 0; j < 4; ++j) {
                if (matrix[j * 4 + i] >= 0.0F) {
                    ret.append("+");
                }

                ret.append(String.format(Locale.getDefault(), "%.3f", matrix[j * 4 + i]));
                ret.append("  ");
            }
        }

        return ret.toString();
    }

    public static float[] parseFloat(String[] rawData) {
        float[] matrixData = new float[rawData.length];

        for(int i = 0; i < rawData.length; ++i) {
            matrixData[i] = Float.parseFloat(rawData[i]);
        }

        return matrixData;
    }
}
