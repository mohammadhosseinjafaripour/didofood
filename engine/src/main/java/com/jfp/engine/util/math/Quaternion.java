//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.util.math;

public class Quaternion {
    private float x;
    private float y;
    private float z;
    private float w;

    public Quaternion(float x, float y, float z, float w) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
        this.normalize();
    }

    public void normalize() {
        float mag = (float)Math.sqrt((double)(this.w * this.w + this.x * this.x + this.y * this.y + this.z * this.z));
        this.w /= mag;
        this.x /= mag;
        this.y /= mag;
        this.z /= mag;
    }

    public float[] toRotationMatrix(float[] matrix) {
        float xy = this.x * this.y;
        float xz = this.x * this.z;
        float xw = this.x * this.w;
        float yz = this.y * this.z;
        float yw = this.y * this.w;
        float zw = this.z * this.w;
        float xSquared = this.x * this.x;
        float ySquared = this.y * this.y;
        float zSquared = this.z * this.z;
        matrix[0] = 1.0F - 2.0F * (ySquared + zSquared);
        matrix[1] = 2.0F * (xy - zw);
        matrix[2] = 2.0F * (xz + yw);
        matrix[3] = 0.0F;
        matrix[4] = 2.0F * (xy + zw);
        matrix[5] = 1.0F - 2.0F * (xSquared + zSquared);
        matrix[6] = 2.0F * (yz - xw);
        matrix[7] = 0.0F;
        matrix[8] = 2.0F * (xz - yw);
        matrix[9] = 2.0F * (yz + xw);
        matrix[10] = 1.0F - 2.0F * (xSquared + ySquared);
        matrix[11] = 0.0F;
        matrix[12] = 0.0F;
        matrix[13] = 0.0F;
        matrix[14] = 0.0F;
        matrix[15] = 1.0F;
        return matrix;
    }

    public static Quaternion fromMatrix(float[] matrix) {
        float diagonal = matrix[0] + matrix[5] + matrix[10];
        float w;
        float x;
        float y;
        float z;
        float y4;
        if (diagonal > 0.0F) {
            y4 = (float)(Math.sqrt((double)(diagonal + 1.0F)) * 2.0D);
            w = y4 / 4.0F;
            x = (matrix[9] - matrix[6]) / y4;
            y = (matrix[2] - matrix[8]) / y4;
            z = (matrix[4] - matrix[1]) / y4;
        } else if (matrix[0] > matrix[5] && matrix[0] > matrix[10]) {
            y4 = (float)(Math.sqrt((double)(1.0F + matrix[0] - matrix[5] - matrix[10])) * 2.0D);
            w = (matrix[9] - matrix[6]) / y4;
            x = y4 / 4.0F;
            y = (matrix[1] + matrix[4]) / y4;
            z = (matrix[2] + matrix[8]) / y4;
        } else if (matrix[5] > matrix[10]) {
            y4 = (float)(Math.sqrt((double)(1.0F + matrix[5] - matrix[0] - matrix[10])) * 2.0D);
            w = (matrix[2] - matrix[8]) / y4;
            x = (matrix[1] + matrix[4]) / y4;
            y = y4 / 4.0F;
            z = (matrix[6] + matrix[9]) / y4;
        } else {
            y4 = (float)(Math.sqrt((double)(1.0F + matrix[10] - matrix[0] - matrix[5])) * 2.0D);
            w = (matrix[4] - matrix[1]) / y4;
            x = (matrix[2] + matrix[8]) / y4;
            y = (matrix[6] + matrix[9]) / y4;
            z = y4 / 4.0F;
        }

        return new Quaternion(x, y, z, w);
    }

    public static Quaternion interpolate(Quaternion a, Quaternion b, float blend) {
        Quaternion result = new Quaternion(0.0F, 0.0F, 0.0F, 1.0F);
        float dot = a.w * b.w + a.x * b.x + a.y * b.y + a.z * b.z;
        float blendI = 1.0F - blend;
        if (dot < 0.0F) {
            result.w = blendI * a.w + blend * -b.w;
            result.x = blendI * a.x + blend * -b.x;
            result.y = blendI * a.y + blend * -b.y;
            result.z = blendI * a.z + blend * -b.z;
        } else {
            result.w = blendI * a.w + blend * b.w;
            result.x = blendI * a.x + blend * b.x;
            result.y = blendI * a.y + blend * b.y;
            result.z = blendI * a.z + blend * b.z;
        }

        result.normalize();
        return result;
    }

    public static void interpolate(Quaternion a, Quaternion b, float blend, float[] output) {
        Quaternion result = new Quaternion(0.0F, 0.0F, 0.0F, 1.0F);
        float dot = a.w * b.w + a.x * b.x + a.y * b.y + a.z * b.z;
        float blendI = 1.0F - blend;
        if (dot < 0.0F) {
            result.w = blendI * a.w + blend * -b.w;
            result.x = blendI * a.x + blend * -b.x;
            result.y = blendI * a.y + blend * -b.y;
            result.z = blendI * a.z + blend * -b.z;
        } else {
            result.w = blendI * a.w + blend * b.w;
            result.x = blendI * a.x + blend * b.x;
            result.y = blendI * a.y + blend * b.y;
            result.z = blendI * a.z + blend * b.z;
        }

        result.normalize();
        result.toRotationMatrix(output);
    }

    public String toString() {
        return "Quaternion{x=" + this.x + ", y=" + this.y + ", z=" + this.z + ", w=" + this.w + '}';
    }
}
