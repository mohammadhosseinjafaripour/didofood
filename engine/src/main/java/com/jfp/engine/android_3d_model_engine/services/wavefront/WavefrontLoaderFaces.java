//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.wavefront;

import android.util.Log;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.Tuple3;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;

public class WavefrontLoaderFaces {
    private static final float DUMMY_Z_TC = -5.0F;
    public final int totalFaces;
    public IntBuffer facesVertIdxs;
    public ArrayList<int[]> facesTexIdxs;
    public ArrayList<int[]> facesNormIdxs;
    private FloatBuffer normals;
    private ArrayList<Tuple3> texCoords;
    private int facesLoadCounter;
    private int faceVertexLoadCounter = 0;
    private int verticesReferencesCount;

    public WavefrontLoaderFaces(int numFaces) {
        this.totalFaces = numFaces;
        this.facesLoadCounter = numFaces;
    }

    WavefrontLoaderFaces(int totalFaces, IntBuffer buffer, FloatBuffer vs, FloatBuffer ns, ArrayList<Tuple3> ts) {
        this.totalFaces = totalFaces;
        this.normals = ns;
        this.texCoords = ts;
        this.facesVertIdxs = buffer;
        this.facesTexIdxs = new ArrayList();
        this.facesNormIdxs = new ArrayList();
    }

    public int getSize() {
        return this.totalFaces;
    }

    public boolean loaded() {
        return this.facesLoadCounter == this.totalFaces;
    }

    public boolean addFace(String line) {
        try {
            line = line.substring(2);
            String[] tokens = null;
            if (line.contains("  ")) {
                tokens = line.split(" +");
            } else {
                tokens = line.split(" ");
            }

            int numTokens = tokens.length;
            int[] vt = null;
            int[] vn = null;
            int i = 0;

            for(int faceIndex = 0; i < numTokens; ++faceIndex) {
                if (faceIndex > 2) {
                    faceIndex = 0;
                    ++this.facesLoadCounter;
                    this.verticesReferencesCount += 3;
                    if (vt != null) {
                        this.facesTexIdxs.add(vt);
                    }

                    if (vn != null) {
                        this.facesNormIdxs.add(vn);
                    }

                    vt = null;
                    vn = null;
                    i -= 2;
                }

                String faceToken = null;
                if (faceIndex == 0) {
                    faceToken = tokens[0];
                } else {
                    faceToken = tokens[i];
                }

                String[] faceTokens = faceToken.split("/");
                int numSeps = faceTokens.length;
                int vertIdx = Integer.parseInt(faceTokens[0]);
                if (numSeps > 1) {
                    if (vt == null) {
                        vt = new int[3];
                    }

                    try {
                        vt[faceIndex] = Integer.parseInt(faceTokens[1]);
                    } catch (NumberFormatException var14) {
                        vt[faceIndex] = 0;
                    }
                }

                if (numSeps > 2) {
                    if (vn == null) {
                        vn = new int[3];
                    }

                    try {
                        vn[faceIndex] = Integer.parseInt(faceTokens[2]);
                    } catch (NumberFormatException var13) {
                        vn[faceIndex] = 0;
                    }
                }

                --vertIdx;
                int var10002;
                if (vt != null) {
                    var10002 = vt[faceIndex]--;
                }

                if (vn != null) {
                    var10002 = vn[faceIndex]--;
                }

                this.facesVertIdxs.put(this.faceVertexLoadCounter++, vertIdx);
                ++i;
            }

            if (vt != null) {
                this.facesTexIdxs.add(vt);
            }

            if (vn != null) {
                this.facesNormIdxs.add(vn);
            }

            ++this.facesLoadCounter;
            this.verticesReferencesCount += 3;
            return true;
        } catch (NumberFormatException var15) {
            Log.e("WavefrontLoader", var15.getMessage(), var15);
            return false;
        }
    }

    public int getVerticesReferencesCount() {
        return this.getSize() * 3;
    }

    public IntBuffer getIndexBuffer() {
        return this.facesVertIdxs;
    }
}
