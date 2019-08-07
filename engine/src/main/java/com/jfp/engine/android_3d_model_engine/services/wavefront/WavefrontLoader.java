//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.wavefront;

import android.net.Uri;
import android.opengl.GLES20;

import android.util.Log;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

import com.jfp.engine.util.android.ContentUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

public class WavefrontLoader {
    private static final float DUMMY_Z_TC = -5.0F;
    static final boolean INDEXES_START_AT_1 = true;
    private boolean hasTCs3D = false;
    private ArrayList<WavefrontLoader.Tuple3> texCoords;
    private WavefrontLoader.Faces faces;
    private WavefrontLoader.FaceMaterials faceMats;
    private WavefrontLoader.Materials materials;
    private WavefrontLoader.ModelDimensions modelDims;
    private String modelNm;
    private float maxSize;
    int numVerts = 0;
    int numTextures = 0;
    int numNormals = 0;
    int numFaces = 0;
    int numVertsReferences = 0;
    private FloatBuffer vertsBuffer;
    private FloatBuffer normalsBuffer;
    private FloatBuffer textureCoordsBuffer;
    private static final int triangleMode = 6;

    public WavefrontLoader(String nm) {
        this.modelNm = nm;
        this.maxSize = 1.0F;
        this.texCoords = new ArrayList();
        this.faceMats = new WavefrontLoader.FaceMaterials();
        this.modelDims = new WavefrontLoader.ModelDimensions();
    }

    public FloatBuffer getVerts() {
        return this.vertsBuffer;
    }

    public FloatBuffer getNormals() {
        return this.normalsBuffer;
    }

    public ArrayList<WavefrontLoader.Tuple3> getTexCoords() {
        return this.texCoords;
    }

    public WavefrontLoader.Faces getFaces() {
        return this.faces;
    }

    public WavefrontLoader.FaceMaterials getFaceMats() {
        return this.faceMats;
    }

    public WavefrontLoader.Materials getMaterials() {
        return this.materials;
    }

    public WavefrontLoader.ModelDimensions getDimensions() {
        return this.modelDims;
    }

    @Nullable
    public static String getMaterialLib(Uri uri) {
        return getParameter(uri, "mtllib ");
    }

    @Nullable
    public static String getTextureFile(Uri uri) {
        return getParameter(uri, "map_Kd ");
    }

    @RequiresApi(
        api = 19
    )
    @Nullable
    private static String getParameter(Uri uri, String parameter) {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(ContentUtils.getInputStream(uri)));
            Throwable var3 = null;

            while(true) {
                String var5;
                try {
                    String line;
                    if ((line = br.readLine()) == null) {
                        return null;
                    }

                    line = line.trim();
                    if (!line.startsWith(parameter)) {
                        continue;
                    }

                    var5 = line.substring(parameter.length());
                } catch (Throwable var16) {
                    var3 = var16;
                    throw var16;
                } finally {
                    if (br != null) {
                        if (var3 != null) {
                            try {
                                br.close();
                            } catch (Throwable var15) {
                                var3.addSuppressed(var15);
                            }
                        } else {
                            br.close();
                        }
                    }

                }

                return var5;
            }
        } catch (IOException var18) {
            Log.e("WavefrontLoader", "Problem reading file '" + uri + "': " + var18.getMessage(), var18);
            throw new RuntimeException(var18);
        }
    }

    public void analyzeModel(InputStream is) {
        int lineNum = 0;
        BufferedReader br = null;

        try {
            br = new BufferedReader(new InputStreamReader(is));

            String line;
            while((line = br.readLine()) != null) {
                ++lineNum;
                line = line.trim();
                if (line.length() > 0) {
                    if (line.startsWith("v ")) {
                        ++this.numVerts;
                    } else if (line.startsWith("vt")) {
                        ++this.numTextures;
                    } else if (line.startsWith("vn")) {
                        ++this.numNormals;
                    } else if (line.startsWith("f ")) {
                        int faceSize;
                        if (line.contains("  ")) {
                            faceSize = line.split(" +").length - 1;
                        } else {
                            faceSize = line.split(" ").length - 1;
                        }

                        this.numFaces += faceSize - 2;
                        this.numVertsReferences += (faceSize - 2) * 3;
                    } else if (line.startsWith("mtllib ")) {
                        this.materials = new WavefrontLoader.Materials(line.substring(7));
                    } else if (!line.startsWith("usemtl ") && line.charAt(0) != 'g' && line.charAt(0) != 's' && line.charAt(0) != '#' && line.charAt(0) != 'o') {
                        System.out.println("Ignoring line " + lineNum + " : " + line);
                    }
                }
            }
        } catch (IOException var13) {
            StringBuilder var10001 = (new StringBuilder()).append("Problem reading line '");
            ++lineNum;
            Log.e("WavefrontLoader", var10001.append(lineNum).append("'").toString());
            Log.e("WavefrontLoader", var13.getMessage(), var13);
            throw new RuntimeException(var13);
        } finally {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException var12) {
                    Log.e("WavefrontLoader", var12.getMessage(), var12);
                }
            }

        }

        Log.i("WavefrontLoader", "Number of vertices:" + this.numVerts);
        Log.i("WavefrontLoader", "Number of faces:" + this.numFaces);
    }

    public void allocateBuffers() {
        this.vertsBuffer = createNativeByteBuffer(this.numVerts * 3 * 4).asFloatBuffer();
        if (this.numNormals > 0) {
            this.normalsBuffer = createNativeByteBuffer(this.numNormals * 3 * 4).asFloatBuffer();
        }

        this.textureCoordsBuffer = createNativeByteBuffer(this.numTextures * 3 * 4).asFloatBuffer();
        if (this.numFaces > 0) {
            IntBuffer buffer = createNativeByteBuffer(this.numFaces * 3 * 4).asIntBuffer();
            this.faces = new WavefrontLoader.Faces(this.numFaces, buffer, this.vertsBuffer, this.normalsBuffer, this.texCoords);
        }

    }

    public void loadModel(InputStream is) {
        BufferedReader br = null;

        try {
            br = new BufferedReader(new InputStreamReader(is));
            this.readModel(br);
        } finally {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException var9) {
                    var9.printStackTrace();
                }
            }

        }

    }

    private static ByteBuffer createNativeByteBuffer(int length) {
        ByteBuffer bb = ByteBuffer.allocateDirect(length);
        bb.order(ByteOrder.nativeOrder());
        return bb;
    }

    private void readModel(BufferedReader br) {
        boolean isLoaded = true;
        int lineNum = 0;
        boolean isFirstCoord = true;
        boolean isFirstTC = true;
        int numFaces = 0;
        int vertNumber = 0;
        int var9 = 0;

        String line;
        try {
            while((line = br.readLine()) != null) {
                ++lineNum;
                line = line.trim();
                if (line.length() > 0) {
                    if (line.startsWith("v ")) {
                        isLoaded = this.addVert(this.vertsBuffer, vertNumber++ * 3, line, isFirstCoord, this.modelDims) && isLoaded;
                        if (isFirstCoord) {
                            isFirstCoord = false;
                        }
                    } else if (line.startsWith("vt")) {
                        isLoaded = this.addTexCoord(line, isFirstTC) && isLoaded;
                        if (isFirstTC) {
                            isFirstTC = false;
                        }
                    } else if (line.startsWith("vn")) {
                        isLoaded = this.addVert(this.normalsBuffer, var9++ * 3, line, isFirstCoord, (WavefrontLoader.ModelDimensions)null) && isLoaded;
                    } else if (!line.startsWith("f ")) {
                        if (!line.startsWith("mtllib ")) {
                            if (line.startsWith("usemtl ")) {
                                this.faceMats.addUse(numFaces, line.substring(7));
                            } else if (line.charAt(0) != 'g' && line.charAt(0) != 's' && line.charAt(0) != '#' && line.charAt(0) != 'o') {
                                System.out.println("Ignoring line " + lineNum + " : " + line);
                            }
                        }
                    } else {
                        isLoaded = this.faces.addFace(line) && isLoaded;
                        ++numFaces;
                    }
                }
            }
        } catch (IOException var11) {
            Log.e("WavefrontLoader", var11.getMessage(), var11);
            throw new RuntimeException(var11);
        }

        if (!isLoaded) {
            Log.e("WavefrontLoader", "Error loading model");
        }

    }

    private boolean addVert(FloatBuffer buffer, int offset, String line, boolean isFirstCoord, WavefrontLoader.ModelDimensions dimensions) {
        float x = 0.0F;
        float y = 0.0F;
        float z = 0.0F;

        try {
            String[] tokens = null;
            if (line.contains("  ")) {
                tokens = line.split(" +");
            } else {
                tokens = line.split(" ");
            }

            x = Float.parseFloat(tokens[1]);
            y = Float.parseFloat(tokens[2]);
            z = Float.parseFloat(tokens[3]);
            if (dimensions != null) {
                if (isFirstCoord) {
                    this.modelDims.set(x, y, z);
                } else {
                    this.modelDims.update(x, y, z);
                }
            }

            boolean var10 = true;
            return var10;
        } catch (NumberFormatException var14) {
            Log.e("WavefrontLoader", var14.getMessage());
        } finally {
            buffer.put(offset, x).put(offset + 1, y).put(offset + 2, z);
        }

        return false;
    }

    private boolean addTexCoord(String line, boolean isFirstTC) {
        if (isFirstTC) {
            this.hasTCs3D = this.checkTC3D(line);
            System.out.println("Using 3D tex coords: " + this.hasTCs3D);
        }

        WavefrontLoader.Tuple3 texCoord = this.readTCTuple(line);
        if (texCoord != null) {
            this.texCoords.add(texCoord);
            return true;
        } else {
            return false;
        }
    }

    private boolean checkTC3D(String line) {
        String[] tokens = line.split("\\s+");
        return tokens.length == 4;
    }

    private WavefrontLoader.Tuple3 readTCTuple(String line) {
        StringTokenizer tokens = new StringTokenizer(line, " ");
        tokens.nextToken();

        try {
            float x = Float.parseFloat(tokens.nextToken());
            float y = Float.parseFloat(tokens.nextToken());
            float z = -5.0F;
            if (this.hasTCs3D) {
                z = Float.parseFloat(tokens.nextToken());
            }

            return new WavefrontLoader.Tuple3(x, y, z);
        } catch (NumberFormatException var6) {
            System.out.println(var6.getMessage());
            return null;
        }
    }

    public void reportOnModel() {
        Log.i("WavefrontLoader", "No. of vertices: " + this.vertsBuffer.capacity() / 3);
        Log.i("WavefrontLoader", "No. of normal coords: " + this.numNormals);
        Log.i("WavefrontLoader", "No. of tex coords: " + this.numTextures);
        Log.i("WavefrontLoader", "No. of faces: " + this.numFaces);
        this.modelDims.reportDimensions();
        if (this.materials != null) {
            this.materials.showMaterials();
        }

        this.faceMats.showUsedMaterials();
    }

    public static class FaceMaterials {
        private HashMap<Integer, String> faceMats = new HashMap();
        private HashMap<String, Integer> matCount = new HashMap();

        public FaceMaterials() {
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

    public static class Faces {
        private static final float DUMMY_Z_TC = -5.0F;
        public final int totalFaces;
        public IntBuffer facesVertIdxs;
        public ArrayList<int[]> facesTexIdxs;
        public ArrayList<int[]> facesNormIdxs;
        private FloatBuffer normals;
        private ArrayList<WavefrontLoader.Tuple3> texCoords;
        private int facesLoadCounter;
        private int faceVertexLoadCounter = 0;
        private int verticesReferencesCount;

        public Faces(int numFaces) {
            this.totalFaces = numFaces;
            this.facesLoadCounter = numFaces;
        }

        Faces(int totalFaces, IntBuffer buffer, FloatBuffer vs, FloatBuffer ns, ArrayList<WavefrontLoader.Tuple3> ts) {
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

    public static class Material {
        private String name;
        private WavefrontLoader.Tuple3 ka;
        private WavefrontLoader.Tuple3 kd;
        private WavefrontLoader.Tuple3 ks;
        private float ns;
        private float d;
        private String texFnm;
        private String texture;

        public Material(String nm) {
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

        public void setKa(WavefrontLoader.Tuple3 t) {
            this.ka = t;
        }

        public WavefrontLoader.Tuple3 getKa() {
            return this.ka;
        }

        public void setKd(WavefrontLoader.Tuple3 t) {
            this.kd = t;
        }

        public WavefrontLoader.Tuple3 getKd() {
            return this.kd;
        }

        public float[] getKdColor() {
            return this.kd == null ? null : new float[]{this.kd.getX(), this.kd.getY(), this.kd.getZ(), this.getD()};
        }

        public void setKs(WavefrontLoader.Tuple3 t) {
            this.ks = t;
        }

        public WavefrontLoader.Tuple3 getKs() {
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

    public static class Materials {
        public Map<String, WavefrontLoader.Material> materials;
        public String mfnm;

        private Materials(String mtlFnm) {
            this.materials = new LinkedHashMap();
            this.mfnm = mtlFnm;
        }

        public void readMaterials(BufferedReader br) {
            Log.v("materials", "Reading material...");

            try {
                WavefrontLoader.Material currMaterial = null;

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
                            currMaterial = new WavefrontLoader.Material(name);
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

        private WavefrontLoader.Tuple3 readTuple3(String line) {
            StringTokenizer tokens = new StringTokenizer(line, " ");
            tokens.nextToken();

            try {
                float x = Float.parseFloat(tokens.nextToken());
                float y = Float.parseFloat(tokens.nextToken());
                float z = Float.parseFloat(tokens.nextToken());
                return new WavefrontLoader.Tuple3(x, y, z);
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
                    WavefrontLoader.Material m = (WavefrontLoader.Material)var1.next();
                    m.showMaterial();
                }

            } else {
                Log.i("WavefrontLoader", "No materials available");
            }
        }

        public WavefrontLoader.Material getMaterial(String name) {
            return (WavefrontLoader.Material)this.materials.get(name);
        }
    }

    public static class ModelDimensions {
        public float leftPt = 0.0F;
        public float rightPt = 0.0F;
        public float topPt = 0.0F;
        public float bottomPt = 0.0F;
        public float farPt = 0.0F;
        public float nearPt = 0.0F;
        private DecimalFormat df = new DecimalFormat("0.##");

        public ModelDimensions() {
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

        public WavefrontLoader.Tuple3 getCenter() {
            float xc = (this.rightPt + this.leftPt) / 2.0F;
            float yc = (this.topPt + this.bottomPt) / 2.0F;
            float zc = (this.nearPt + this.farPt) / 2.0F;
            return new WavefrontLoader.Tuple3(xc, yc, zc);
        }

        public void reportDimensions() {
            WavefrontLoader.Tuple3 center = this.getCenter();
            System.out.println("x Coords: " + this.df.format((double)this.leftPt) + " to " + this.df.format((double)this.rightPt));
            System.out.println("  Mid: " + this.df.format((double)center.getX()) + "; Width: " + this.df.format((double)this.getWidth()));
            System.out.println("y Coords: " + this.df.format((double)this.bottomPt) + " to " + this.df.format((double)this.topPt));
            System.out.println("  Mid: " + this.df.format((double)center.getY()) + "; Height: " + this.df.format((double)this.getHeight()));
            System.out.println("z Coords: " + this.df.format((double)this.nearPt) + " to " + this.df.format((double)this.farPt));
            System.out.println("  Mid: " + this.df.format((double)center.getZ()) + "; Depth: " + this.df.format((double)this.getDepth()));
        }
    }

    public static class Tuple3 {
        private float x;
        private float y;
        private float z;

        public Tuple3(float xc, float yc, float zc) {
            this.x = xc;
            this.y = yc;
            this.z = zc;
        }

        public String toString() {
            return "( " + this.x + ", " + this.y + ", " + this.z + " )";
        }

        public void setX(float xc) {
            this.x = xc;
        }

        public float getX() {
            return this.x;
        }

        public void setY(float yc) {
            this.y = yc;
        }

        public float getY() {
            return this.y;
        }

        public void setZ(float zc) {
            this.z = zc;
        }

        public float getZ() {
            return this.z;
        }
    }
}
