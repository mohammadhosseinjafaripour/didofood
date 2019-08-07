//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.collision;

import android.opengl.Matrix;
import android.util.Log;
import com.jfp.engine.android_3d_model_engine.model.BoundingBox;
import com.jfp.engine.android_3d_model_engine.model.Object3DData;
import com.jfp.engine.util.math.Math3DUtils;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Octree {
    final BoundingBox boundingBox;
    private final List<float[]> pending = new ArrayList();
    private final List<float[]> triangles = new ArrayList();
    private final Octree[] children = new Octree[8];

    private Octree(BoundingBox box) {
        this.boundingBox = box;
    }

    private void addChild(int octant, BoundingBox boundingBox, float[] triangle) {
        if (this.children[octant] == null) {
            this.children[octant] = new Octree(boundingBox);
        }

        this.children[octant].pending.add(triangle);
    }

    public Octree[] getChildren() {
        return this.children;
    }

    public List<float[]> getTriangles() {
        return this.triangles;
    }

    private void subdivide() {
        Octree[] var1 = this.children;
        int var2 = var1.length;

        for(int var3 = 0; var3 < var2; ++var3) {
            Octree child = var1[var3];
            if (child != null) {
                subdivide(child);
            }
        }

    }

    static Octree build(Object3DData object) {
        Log.i("Octree", "Building octree for " + object.getId());
        Octree ret = new Octree(object.getBoundingBox());
        if (object.getDrawOrder() == null) {
            FloatBuffer buffer = object.getVertexArrayBuffer().asReadOnlyBuffer();
            List<float[]> triangles = new ArrayList(buffer.capacity() / 3 * 4);
            float[] modelMatrix = object.getModelMatrix();

            for(int i = 0; i < buffer.capacity(); i += 9) {
                float[] triangle = new float[]{buffer.get(), buffer.get(), buffer.get(), 1.0F, buffer.get(), buffer.get(), buffer.get(), 1.0F, buffer.get(), buffer.get(), buffer.get(), 1.0F};
                Matrix.multiplyMV(triangle, 0, modelMatrix, 0, triangle, 0);
                Matrix.multiplyMV(triangle, 4, modelMatrix, 0, triangle, 4);
                Matrix.multiplyMV(triangle, 8, modelMatrix, 0, triangle, 8);
                triangles.add(triangle);
            }

            ret.pending.addAll(triangles);
        } else {
            IntBuffer drawOrder = object.getDrawOrder().asReadOnlyBuffer();
            FloatBuffer buffer = object.getVertexBuffer().asReadOnlyBuffer();
            List<float[]> triangles = new ArrayList(drawOrder.capacity() / 3 * 4);
            float[] modelMatrix = object.getModelMatrix();

            for(int i = 0; i < drawOrder.capacity(); i += 3) {
                float[] triangle = new float[]{buffer.get(drawOrder.get(i)), buffer.get(drawOrder.get(i) + 1), buffer.get(drawOrder.get(i) + 2), 1.0F, buffer.get(drawOrder.get(i + 1)), buffer.get(drawOrder.get(i + 1) + 1), buffer.get(drawOrder.get(i + 1) + 2), 1.0F, buffer.get(drawOrder.get(i + 2)), buffer.get(drawOrder.get(i + 2) + 1), buffer.get(drawOrder.get(i + 2) + 2), 1.0F};
                Matrix.multiplyMV(triangle, 0, modelMatrix, 0, triangle, 0);
                Matrix.multiplyMV(triangle, 4, modelMatrix, 0, triangle, 4);
                Matrix.multiplyMV(triangle, 8, modelMatrix, 0, triangle, 8);
                triangles.add(triangle);
            }

            ret.pending.addAll(triangles);
        }

        subdivide(ret);
        return ret;
    }

    private static void subdivide(Octree octree) {
        Log.d("Octree", "Subdividing octree (" + octree.boundingBox + "): " + octree.pending.size());
        float[] min = octree.boundingBox.getMin();
        float[] max = octree.boundingBox.getMax();
        float[] mid = Math3DUtils.divide(Math3DUtils.add(max, min), 2.0F);
        BoundingBox[] octant = new BoundingBox[8];
        float xMin = min[0];
        float yMin = min[1];
        float zMin = min[2];
        float xMax = mid[0];
        float yMax = mid[1];
        float zMax = mid[2];
        octant[0] = new BoundingBox("octree0", xMin, xMax, yMin, yMax, zMin, zMax);
        xMin = mid[0];
        yMin = min[1];
        zMin = min[2];
        xMax = max[0];
        yMax = mid[1];
        zMax = mid[2];
        octant[1] = new BoundingBox("octree1", xMin, xMax, yMin, yMax, zMin, zMax);
        xMin = min[0];
        yMin = mid[1];
        zMin = min[2];
        xMax = mid[0];
        yMax = max[1];
        zMax = mid[2];
        octant[2] = new BoundingBox("octree2", xMin, xMax, yMin, yMax, zMin, zMax);
        xMin = mid[0];
        yMin = mid[1];
        zMin = min[2];
        xMax = max[0];
        yMax = max[1];
        zMax = mid[2];
        octant[3] = new BoundingBox("octree3", xMin, xMax, yMin, yMax, zMin, zMax);
        xMin = min[0];
        yMin = min[1];
        zMin = mid[2];
        xMax = mid[0];
        yMax = mid[1];
        zMax = max[2];
        octant[4] = new BoundingBox("octree4", xMin, xMax, yMin, yMax, zMin, zMax);
        xMin = mid[0];
        yMin = min[1];
        zMin = mid[2];
        xMax = max[0];
        yMax = mid[1];
        zMax = max[2];
        octant[5] = new BoundingBox("octree5", xMin, xMax, yMin, yMax, zMin, zMax);
        xMin = min[0];
        yMin = mid[1];
        zMin = mid[2];
        xMax = mid[0];
        yMax = max[1];
        zMax = max[2];
        octant[6] = new BoundingBox("octree6", xMin, xMax, yMin, yMax, zMin, zMax);
        xMin = mid[0];
        yMin = mid[1];
        zMin = mid[2];
        xMax = max[0];
        yMax = max[1];
        zMax = max[2];
        octant[7] = new BoundingBox("octree7", xMin, xMax, yMin, yMax, zMin, zMax);
        boolean anyInOctant = false;

        for(Iterator it = octree.pending.iterator(); it.hasNext(); it.remove()) {
            float[] triangle = (float[])it.next();
            boolean inOctant = false;

            for(int i = 0; i < 8; ++i) {
                int inside = octant[i].insideBounds(triangle[0], triangle[1], triangle[2]) ? 1 : 0;
                inside += octant[i].insideBounds(triangle[4], triangle[5], triangle[6]) ? 1 : 0;
                inside += octant[i].insideBounds(triangle[8], triangle[9], triangle[10]) ? 1 : 0;
                if (inside == 3) {
                    inOctant = true;
                    octree.addChild(i, octant[i], triangle);
                    anyInOctant = true;
                }
            }

            if (!inOctant) {
                octree.triangles.add(triangle);
            }
        }

        if (anyInOctant) {
            if ((double)((mid[0] + min[0]) / 2.0F) > 0.01D && (double)((mid[1] + min[1]) / 2.0F) > 0.01D && (double)((mid[2] + min[2]) / 2.0F) > 0.01D) {
                octree.subdivide();
            } else {
                Octree[] var17 = octree.children;
                int var18 = var17.length;

                for(int var19 = 0; var19 < var18; ++var19) {
                    Octree child = var17[var19];
                    if (child != null) {
                        child.triangles.addAll(child.pending);
                    }
                }
            }
        }

    }
}
