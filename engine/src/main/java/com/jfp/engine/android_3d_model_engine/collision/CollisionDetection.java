//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.collision;

import android.opengl.GLU;
import android.util.Log;
import com.jfp.engine.android_3d_model_engine.model.BoundingBox;
import com.jfp.engine.android_3d_model_engine.model.Object3DData;
import com.jfp.engine.util.math.Math3DUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class CollisionDetection {
    public CollisionDetection() {
    }

    public static Object3DData getBoxIntersection(List<Object3DData> objects, int width, int height, float[] modelViewMatrix, float[] modelProjectionMatrix, float windowX, float windowY) {
        float[] nearHit = unProject(width, height, modelViewMatrix, modelProjectionMatrix, windowX, windowY, 0.0F);
        float[] farHit = unProject(width, height, modelViewMatrix, modelProjectionMatrix, windowX, windowY, 1.0F);
        float[] direction = Math3DUtils.substract(farHit, nearHit);
        Math3DUtils.normalize(direction);
        return getBoxIntersection(objects, nearHit, direction);
    }

    private static Object3DData getBoxIntersection(List<Object3DData> objects, float[] p1, float[] direction) {
        float min = 3.4028235E38F;
        Object3DData ret = null;
        Iterator var5 = objects.iterator();

        while(var5.hasNext()) {
            Object3DData obj = (Object3DData)var5.next();
            if (!"Point".equals(obj.getId()) && !"Line".equals(obj.getId())) {
                BoundingBox box = obj.getBoundingBox();
                float[] intersection = getBoxIntersection(p1, direction, box);
                if (intersection[0] > 0.0F && intersection[0] <= intersection[1] && intersection[0] < min) {
                    min = intersection[0];
                    ret = obj;
                }
            }
        }

        if (ret != null) {
            Log.i("CollisionDetection", "Collision detected '" + ret.getId() + "' distance: " + min);
        }

        return ret;
    }

    private static boolean isBoxIntersection(float[] origin, float[] dir, BoundingBox b) {
        float[] intersection = getBoxIntersection(origin, dir, b);
        return intersection[0] > 0.0F && intersection[0] < intersection[1];
    }

    private static float[] getBoxIntersection(float[] origin, float[] dir, BoundingBox b) {
        float[] tMin = Math3DUtils.divide(Math3DUtils.substract(b.getMin(), origin), dir);
        float[] tMax = Math3DUtils.divide(Math3DUtils.substract(b.getMax(), origin), dir);
        float[] t1 = Math3DUtils.min(tMin, tMax);
        float[] t2 = Math3DUtils.max(tMin, tMax);
        float tNear = Math.max(Math.max(t1[0], t1[1]), t1[2]);
        float tFar = Math.min(Math.min(t2[0], t2[1]), t2[2]);
        return new float[]{tNear, tFar};
    }

    private static float[] unProject(int width, int height, float[] modelViewMatrix, float[] modelProjectionMatrix, float rx, float ry, float rz) {
        float[] xyzw = new float[]{0.0F, 0.0F, 0.0F, 0.0F};
        ry = (float)height - ry;
        int[] viewport = new int[]{0, 0, width, height};
        GLU.gluUnProject(rx, ry, rz, modelViewMatrix, 0, modelProjectionMatrix, 0, viewport, 0, xyzw, 0);
        xyzw[0] /= xyzw[3];
        xyzw[1] /= xyzw[3];
        xyzw[2] /= xyzw[3];
        xyzw[3] = 1.0F;
        return xyzw;
    }

    public static float[] getTriangleIntersection(List<Object3DData> objects, int width, int height, float[] modelViewMatrix, float[] modelProjectionMatrix, float windowX, float windowY) {
        float[] nearHit = unProject(width, height, modelViewMatrix, modelProjectionMatrix, windowX, windowY, 0.0F);
        float[] farHit = unProject(width, height, modelViewMatrix, modelProjectionMatrix, windowX, windowY, 1.0F);
        float[] direction = Math3DUtils.substract(farHit, nearHit);
        Math3DUtils.normalize(direction);
        Object3DData intersected = getBoxIntersection(objects, nearHit, direction);
        if (intersected != null) {
            Log.d("CollisionDetection", "intersected: " + intersected.getId());
            Octree octree;
            synchronized(intersected) {
                octree = intersected.getOctree();
                if (octree == null) {
                    octree = Octree.build(intersected);
                    intersected.setOctree(octree);
                }
            }

            float intersection = getTriangleIntersectionForOctree(octree, nearHit, direction);
            if (intersection != -1.0F) {
                float[] intersectionPoint = Math3DUtils.add(nearHit, Math3DUtils.multiply(direction, intersection));
                Log.d("CollisionDetection", "Interaction point: " + Arrays.toString(intersectionPoint));
                return intersectionPoint;
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    private static float getTriangleIntersectionForOctree(Octree octree, float[] rayOrigin, float[] rayDirection) {
        if (!isBoxIntersection(rayOrigin, rayDirection, octree.boundingBox)) {
            Log.d("CollisionDetection", "No octree intersection");
            return -1.0F;
        } else {
            Octree selected = null;
            float min = 3.4028235E38F;
            Octree[] var5 = octree.getChildren();
            int var6 = var5.length;

            for(int var7 = 0; var7 < var6; ++var7) {
                Octree child = var5[var7];
                if (child != null) {
                    float intersection = getTriangleIntersectionForOctree(child, rayOrigin, rayDirection);
                    if (intersection != -1.0F && intersection < min) {
                        Log.d("CollisionDetection", "Octree intersection: " + intersection);
                        min = intersection;
                        selected = child;
                    }
                }
            }

            float[] selectedTriangle = null;
            Iterator var13 = octree.getTriangles().iterator();

            while(var13.hasNext()) {
                float[] triangle = (float[])var13.next();
                float[] vertex0 = new float[]{triangle[0], triangle[1], triangle[2]};
                float[] vertex1 = new float[]{triangle[4], triangle[5], triangle[6]};
                float[] vertex2 = new float[]{triangle[8], triangle[9], triangle[10]};
                float intersection = getTriangleIntersection(rayOrigin, rayDirection, vertex0, vertex1, vertex2);
                if (intersection != -1.0F && intersection < min) {
                    min = intersection;
                    selectedTriangle = triangle;
                    selected = octree;
                }
            }

            if (min != 3.4028235E38F) {
                Log.d("CollisionDetection", "Intersection at distance: " + min);
                Log.d("CollisionDetection", "Intersection at triangle: " + Arrays.toString(selectedTriangle));
                Log.d("CollisionDetection", "Intersection at octree: " + selected);
                return min;
            } else {
                return -1.0F;
            }
        }
    }

    private static float getTriangleIntersection(float[] rayOrigin, float[] rayVector, float[] vertex0, float[] vertex1, float[] vertex2) {
        float EPSILON = 1.0E-7F;
        float[] edge1 = Math3DUtils.substract(vertex1, vertex0);
        float[] edge2 = Math3DUtils.substract(vertex2, vertex0);
        float[] h = Math3DUtils.crossProduct(rayVector, edge2);
        float a = Math3DUtils.dotProduct(edge1, h);
        if (a > -EPSILON && a < EPSILON) {
            return -1.0F;
        } else {
            float f = 1.0F / a;
            float[] s = Math3DUtils.substract(rayOrigin, vertex0);
            float u = f * Math3DUtils.dotProduct(s, h);
            if ((double)u >= 0.0D && (double)u <= 1.0D) {
                float[] q = Math3DUtils.crossProduct(s, edge1);
                float v = f * Math3DUtils.dotProduct(rayVector, q);
                if ((double)v >= 0.0D && (double)(u + v) <= 1.0D) {
                    float t = f * Math3DUtils.dotProduct(edge2, q);
                    if (t > EPSILON) {
                        Log.d("CollisionDetection", "Triangle intersection at: " + t);
                        return t;
                    } else {
                        return -1.0F;
                    }
                } else {
                    return -1.0F;
                }
            } else {
                return -1.0F;
            }
        }
    }
}
