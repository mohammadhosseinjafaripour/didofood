//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.model;

import android.net.Uri;
import android.opengl.Matrix;
import android.util.Log;
import com.jfp.engine.android_3d_model_engine.collision.Octree;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.FaceMaterials;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.Faces;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.Materials;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.ModelDimensions;
import com.jfp.engine.android_3d_model_engine.services.wavefront.WavefrontLoader.Tuple3;
import com.jfp.engine.util.math.Math3DUtils;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Object3DData {
    private int version = 5;
    private Uri uri;
    private String id;
    private boolean drawUsingArrays = false;
    private boolean flipTextCoords = true;
    private boolean isVisible = true;
    private float[] color;
    private int drawMode = 0;
    private int drawSize;
    private FloatBuffer vertexBuffer = null;
    private FloatBuffer vertexNormalsBuffer = null;
    private IntBuffer drawOrderBuffer = null;
    private ShortBuffer shortDrawOrderBuffer = null;
    private ArrayList<Tuple3> texCoords;
    private Faces faces;
    private FaceMaterials faceMats;
    private Materials materials;
    private String textureFile;
    private FloatBuffer vertexArrayBuffer = null;
    private FloatBuffer vertexColorsArrayBuffer = null;
    private FloatBuffer vertexNormalsArrayBuffer = null;
    private FloatBuffer textureCoordsArrayBuffer = null;
    private List<int[]> drawModeList = null;
    private byte[] textureData = null;
    private List<InputStream> textureStreams = null;
    private BoundingBox boundingBox;
    protected float[] position = new float[]{0.0F, 0.0F, 0.0F};
    protected float[] rotation = new float[]{0.0F, 0.0F, 0.0F};
    protected float[] scale = new float[]{1.0F, 1.0F, 1.0F};
    protected float[] modelMatrix = new float[16];
    private boolean changed;
    private ModelDimensions modelDimensions;
    private WavefrontLoader loader;
    private Octree octree;
    private List<String> errors;

    public Object3DData(FloatBuffer vertexArrayBuffer) {
        Matrix.setIdentityM(this.modelMatrix, 0);
        this.octree = null;
        this.errors = new ArrayList();
        this.vertexArrayBuffer = vertexArrayBuffer;
        this.version = 1;
    }

    public Object3DData(FloatBuffer vertexBuffer, IntBuffer drawOrder) {
        Matrix.setIdentityM(this.modelMatrix, 0);
        this.octree = null;
        this.errors = new ArrayList();
        this.vertexBuffer = vertexBuffer;
        this.drawOrderBuffer = drawOrder;
        this.version = 2;
    }

    public Object3DData(FloatBuffer vertexArrayBuffer, FloatBuffer textureCoordsArrayBuffer, byte[] texData) {
        Matrix.setIdentityM(this.modelMatrix, 0);
        this.octree = null;
        this.errors = new ArrayList();
        this.vertexArrayBuffer = vertexArrayBuffer;
        this.textureCoordsArrayBuffer = textureCoordsArrayBuffer;
        this.textureData = texData;
        this.version = 3;
    }

    public Object3DData(FloatBuffer vertexArrayBuffer, FloatBuffer vertexColorsArrayBuffer, FloatBuffer textureCoordsArrayBuffer, byte[] texData) {
        Matrix.setIdentityM(this.modelMatrix, 0);
        this.octree = null;
        this.errors = new ArrayList();
        this.vertexArrayBuffer = vertexArrayBuffer;
        this.vertexColorsArrayBuffer = vertexColorsArrayBuffer;
        this.textureCoordsArrayBuffer = textureCoordsArrayBuffer;
        this.textureData = texData;
        this.version = 4;
    }

    public Object3DData(FloatBuffer verts, FloatBuffer normals, ArrayList<Tuple3> texCoords, Faces faces, FaceMaterials faceMats, Materials materials) {
        Matrix.setIdentityM(this.modelMatrix, 0);
        this.octree = null;
        this.errors = new ArrayList();
        this.vertexBuffer = verts;
        this.vertexNormalsBuffer = normals;
        this.texCoords = texCoords;
        this.faces = faces;
        this.faceMats = faceMats;
        this.materials = materials;
    }

    public void setLoader(WavefrontLoader loader) {
        this.loader = loader;
    }

    public WavefrontLoader getLoader() {
        return this.loader;
    }

    public void setDimensions(ModelDimensions modelDimensions) {
        this.modelDimensions = modelDimensions;
    }

    public ModelDimensions getDimensions() {
        return this.modelDimensions;
    }

    public void setOctree(Octree octree) {
        this.octree = octree;
    }

    public Octree getOctree() {
        return this.octree;
    }

    public Object3DData setFaces(Faces faces) {
        this.faces = faces;
        this.drawOrderBuffer = faces.getIndexBuffer();
        return this;
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public void setVisible(boolean isVisible) {
        this.isVisible = isVisible;
    }

    public int getVersion() {
        return this.version;
    }

    public Object3DData setVersion(int version) {
        this.version = version;
        return this;
    }

    public boolean isChanged() {
        return this.changed;
    }

    public Object3DData setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public float[] getColor() {
        return this.color;
    }

    public float[] getColorInverted() {
        return this.getColor() != null && this.getColor().length == 4 ? new float[]{1.0F - this.getColor()[0], 1.0F - this.getColor()[1], 1.0F - this.getColor()[2], 1.0F} : null;
    }

    public Object3DData setColor(float[] color) {
        this.color = color;
        return this;
    }

    public int getDrawMode() {
        return this.drawMode;
    }

    public Object3DData setDrawMode(int drawMode) {
        this.drawMode = drawMode;
        return this;
    }

    public int getDrawSize() {
        return this.drawSize;
    }

    public byte[] getTextureData() {
        return this.textureData;
    }

    public void setTextureData(byte[] textureData) {
        this.textureData = textureData;
    }

    public Object3DData setPosition(float[] position) {
        this.position = position;
        this.updateModelMatrix();
        return this;
    }

    public float[] getPosition() {
        return this.position;
    }

    public float getPositionX() {
        return this.position != null ? this.position[0] : 0.0F;
    }

    public float getPositionY() {
        return this.position != null ? this.position[1] : 0.0F;
    }

    public float getPositionZ() {
        return this.position != null ? this.position[2] : 0.0F;
    }

    public float[] getRotation() {
        return this.rotation;
    }

    public float getRotationX() {
        return this.rotation[0];
    }

    public float getRotationY() {
        return this.rotation[1];
    }

    public float getRotationZ() {
        return this.rotation[2];
    }

    public Object3DData setScale(float[] scale) {
        this.scale = scale;
        this.updateModelMatrix();
        return this;
    }

    public float[] getScale() {
        return this.scale;
    }

    public float getScaleX() {
        return this.getScale()[0];
    }

    public float getScaleY() {
        return this.getScale()[1];
    }

    public float getScaleZ() {
        return this.getScale()[2];
    }

    public Object3DData setRotation(float[] rotation) {
        this.rotation = rotation;
        this.updateModelMatrix();
        return this;
    }

    public Object3DData setRotationY(float rotY) {
        this.rotation[1] = rotY;
        this.updateModelMatrix();
        return this;
    }

    private void updateModelMatrix() {
        Matrix.setIdentityM(this.modelMatrix, 0);
        Matrix.setRotateM(this.modelMatrix, 0, this.getRotationX(), 1.0F, 0.0F, 0.0F);
        Matrix.setRotateM(this.modelMatrix, 0, this.getRotationY(), 0.0F, 1.0F, 0.0F);
        Matrix.setRotateM(this.modelMatrix, 0, this.getRotationY(), 0.0F, 0.0F, 1.0F);
        Matrix.scaleM(this.modelMatrix, 0, this.getScaleX(), this.getScaleY(), this.getScaleZ());
        Matrix.translateM(this.modelMatrix, 0, this.getPositionX(), this.getPositionY(), this.getPositionZ());
    }

    public float[] getModelMatrix() {
        return this.modelMatrix;
    }

    public IntBuffer getDrawOrder() {
        return this.drawOrderBuffer;
    }

    public ShortBuffer getDrawOrderAsShort() {
        if (this.shortDrawOrderBuffer == null) {
            this.shortDrawOrderBuffer = createNativeByteBuffer(this.drawOrderBuffer.capacity() * 2).asShortBuffer();

            for(int i = 0; i < this.drawOrderBuffer.capacity(); ++i) {
                this.shortDrawOrderBuffer.put((short)this.drawOrderBuffer.get(i));
            }
        }

        return this.shortDrawOrderBuffer;
    }

    public Object3DData setDrawOrder(IntBuffer drawBuffer) {
        this.drawOrderBuffer = drawBuffer;
        return this;
    }

    public void setUri(Uri uri) {
        this.uri = uri;
    }

    public Uri getUri() {
        return this.uri;
    }

    public boolean isDrawUsingArrays() {
        return this.drawUsingArrays;
    }

    public boolean isFlipTextCoords() {
        return this.flipTextCoords;
    }

    public void setFlipTextCoords(boolean flipTextCoords) {
        this.flipTextCoords = flipTextCoords;
    }

    public Object3DData setDrawUsingArrays(boolean drawUsingArrays) {
        this.drawUsingArrays = drawUsingArrays;
        return this;
    }

    public FloatBuffer getVerts() {
        return this.vertexBuffer;
    }

    public FloatBuffer getNormals() {
        return this.vertexNormalsBuffer;
    }

    public ArrayList<Tuple3> getTexCoords() {
        return this.texCoords;
    }

    public Faces getFaces() {
        return this.faces;
    }

    public FaceMaterials getFaceMats() {
        return this.faceMats;
    }

    public Materials getMaterials() {
        return this.materials;
    }

    public FloatBuffer getVertexBuffer() {
        return this.vertexBuffer;
    }

    public Object3DData setVertexBuffer(FloatBuffer vertexBuffer) {
        this.vertexBuffer = vertexBuffer;
        return this;
    }

    public FloatBuffer getVertexNormalsBuffer() {
        return this.vertexNormalsBuffer;
    }

    public Object3DData setVertexNormalsBuffer(FloatBuffer vertexNormalsBuffer) {
        this.vertexNormalsBuffer = vertexNormalsBuffer;
        return this;
    }

    public FloatBuffer getVertexArrayBuffer() {
        return this.vertexArrayBuffer;
    }

    public Object3DData setVertexArrayBuffer(FloatBuffer vertexArrayBuffer) {
        this.vertexArrayBuffer = vertexArrayBuffer;
        return this;
    }

    public FloatBuffer getVertexNormalsArrayBuffer() {
        return this.vertexNormalsArrayBuffer;
    }

    public Object3DData setVertexNormalsArrayBuffer(FloatBuffer vertexNormalsArrayBuffer) {
        this.vertexNormalsArrayBuffer = vertexNormalsArrayBuffer;
        return this;
    }

    public FloatBuffer getTextureCoordsArrayBuffer() {
        return this.textureCoordsArrayBuffer;
    }

    public Object3DData setTextureCoordsArrayBuffer(FloatBuffer textureCoordsArrayBuffer) {
        this.textureCoordsArrayBuffer = textureCoordsArrayBuffer;
        return this;
    }

    public List<int[]> getDrawModeList() {
        return this.drawModeList;
    }

    public Object3DData setDrawModeList(List<int[]> drawModeList) {
        this.drawModeList = drawModeList;
        return this;
    }

    public FloatBuffer getVertexColorsArrayBuffer() {
        return this.vertexColorsArrayBuffer;
    }

    public Object3DData setVertexColorsArrayBuffer(FloatBuffer vertexColorsArrayBuffer) {
        this.vertexColorsArrayBuffer = vertexColorsArrayBuffer;
        return this;
    }

    public void setTextureFile(String textureFile) {
        this.textureFile = textureFile;
    }

    public String getTextureFile() {
        return this.textureFile;
    }

    public Object3DData centerAndScale(float maxSize) {
        float leftPt = 3.4028235E38F;
        float rightPt = 1.4E-45F;
        float topPt = 1.4E-45F;
        float bottomPt = 3.4028235E38F;
        float farPt = 3.4028235E38F;
        float nearPt = 1.4E-45F;
        FloatBuffer vertexBuffer = this.getVertexArrayBuffer() != null ? this.getVertexArrayBuffer() : this.getVertexBuffer();
        if (vertexBuffer == null) {
            Log.v("Object3DData", "Scaling for '" + this.getId() + "' I found that there is no vertex data");
            return this;
        } else {
            Log.i("Object3DData", "Calculating dimensions for '" + this.getId() + "...");

            for(int i = 0; i < vertexBuffer.capacity(); i += 3) {
                if (vertexBuffer.get(i) > rightPt) {
                    rightPt = vertexBuffer.get(i);
                } else if (vertexBuffer.get(i) < leftPt) {
                    leftPt = vertexBuffer.get(i);
                }

                if (vertexBuffer.get(i + 1) > topPt) {
                    topPt = vertexBuffer.get(i + 1);
                } else if (vertexBuffer.get(i + 1) < bottomPt) {
                    bottomPt = vertexBuffer.get(i + 1);
                }

                if (vertexBuffer.get(i + 2) > nearPt) {
                    nearPt = vertexBuffer.get(i + 2);
                } else if (vertexBuffer.get(i + 2) < farPt) {
                    farPt = vertexBuffer.get(i + 2);
                }
            }

            Log.i("Object3DData", "Dimensions for '" + this.getId() + " (X left, X right): (" + leftPt + "," + rightPt + ")");
            Log.i("Object3DData", "Dimensions for '" + this.getId() + " (Y top, Y bottom): (" + topPt + "," + bottomPt + ")");
            Log.i("Object3DData", "Dimensions for '" + this.getId() + " (Z near, Z far): (" + nearPt + "," + farPt + ")");
            float xc = (rightPt + leftPt) / 2.0F;
            float yc = (topPt + bottomPt) / 2.0F;
            float zc = (nearPt + farPt) / 2.0F;
            float height = topPt - bottomPt;
            float depth = nearPt - farPt;
            float largest = rightPt - leftPt;
            if (height > largest) {
                largest = height;
            }

            if (depth > largest) {
                largest = depth;
            }

            Log.i("Object3DData", "Largest dimension [" + largest + "]");
            float scaleFactor = 1.0F;
            if (largest != 0.0F) {
                scaleFactor = maxSize / largest;
            }

            Log.i("Object3DData", "Centering & scaling '" + this.getId() + "' to (" + xc + "," + yc + "," + zc + ") scale: '" + scaleFactor + "'");

            for(int i = 0; i < vertexBuffer.capacity(); i += 3) {
                float x = vertexBuffer.get(i);
                float y = vertexBuffer.get(i + 1);
                float z = vertexBuffer.get(i + 2);
                x = (x - xc) * scaleFactor;
                y = (y - yc) * scaleFactor;
                z = (z - zc) * scaleFactor;
                vertexBuffer.put(i, x);
                vertexBuffer.put(i + 1, y);
                vertexBuffer.put(i + 2, z);
            }

            return this;
        }
    }

    public Object3DData centerAndScaleAndExplode(float maxSize, float explodeFactor) {
        if (this.drawMode != 4) {
            Log.i("Object3DData", "Cant explode '" + this.getId() + " because its not made of triangles...");
            return this;
        } else {
            float leftPt = 3.4028235E38F;
            float rightPt = 1.4E-45F;
            float topPt = 1.4E-45F;
            float bottomPt = 3.4028235E38F;
            float farPt = 3.4028235E38F;
            float nearPt = 1.4E-45F;
            FloatBuffer vertexBuffer = this.getVertexArrayBuffer() != null ? this.getVertexArrayBuffer() : this.getVertexBuffer();
            if (vertexBuffer == null) {
                Log.v("Object3DData", "Scaling for '" + this.getId() + "' I found that there is no vertex data");
                return this;
            } else {
                Log.i("Object3DData", "Calculating dimensions for '" + this.getId() + "...");

                for(int i = 0; i < vertexBuffer.capacity(); i += 3) {
                    if (vertexBuffer.get(i) > rightPt) {
                        rightPt = vertexBuffer.get(i);
                    } else if (vertexBuffer.get(i) < leftPt) {
                        leftPt = vertexBuffer.get(i);
                    }

                    if (vertexBuffer.get(i + 1) > topPt) {
                        topPt = vertexBuffer.get(i + 1);
                    } else if (vertexBuffer.get(i + 1) < bottomPt) {
                        bottomPt = vertexBuffer.get(i + 1);
                    }

                    if (vertexBuffer.get(i + 2) > nearPt) {
                        nearPt = vertexBuffer.get(i + 2);
                    } else if (vertexBuffer.get(i + 2) < farPt) {
                        farPt = vertexBuffer.get(i + 2);
                    }
                }

                float xc = (rightPt + leftPt) / 2.0F;
                float yc = (topPt + bottomPt) / 2.0F;
                float zc = (nearPt + farPt) / 2.0F;
                float height = topPt - bottomPt;
                float depth = nearPt - farPt;
                float largest = rightPt - leftPt;
                if (height > largest) {
                    largest = height;
                }

                if (depth > largest) {
                    largest = depth;
                }

                float scaleFactor = 1.0F;
                if (largest != 0.0F) {
                    scaleFactor = maxSize / largest;
                }

                Log.i("Object3DData", "Exploding '" + this.getId() + "' to '" + xc + "," + yc + "," + zc + "' '" + scaleFactor + "'");
                FloatBuffer vertexBufferNew = createNativeByteBuffer(vertexBuffer.capacity() * 4).asFloatBuffer();

                int i;
                float x1;
                float y1;
                float z1;
                for(i = 0; i < vertexBuffer.capacity(); i += 3) {
                    x1 = vertexBuffer.get(i);
                    y1 = vertexBuffer.get(i + 1);
                    z1 = vertexBuffer.get(i + 2);
                    x1 = (x1 - xc) * scaleFactor;
                    y1 = (y1 - yc) * scaleFactor;
                    z1 = (z1 - zc) * scaleFactor;
                    vertexBuffer.put(i, x1);
                    vertexBuffer.put(i + 1, y1);
                    vertexBuffer.put(i + 2, z1);
                    vertexBufferNew.put(i, x1 * explodeFactor);
                    vertexBufferNew.put(i + 1, y1 * explodeFactor);
                    vertexBufferNew.put(i + 2, z1 * explodeFactor);
                }

                if (this.drawOrderBuffer != null) {
                    Log.e("Object3DData", "Cant explode object composed of indexes '" + this.getId() + "'");
                    return this;
                } else {
                    for(i = 0; i < vertexBuffer.capacity(); i += 9) {
                        x1 = vertexBuffer.get(i);
                        y1 = vertexBuffer.get(i + 1);
                        z1 = vertexBuffer.get(i + 2);
                        float x2 = vertexBuffer.get(i + 3);
                        float y2 = vertexBuffer.get(i + 4);
                        float z2 = vertexBuffer.get(i + 5);
                        float x3 = vertexBuffer.get(i + 6);
                        float y3 = vertexBuffer.get(i + 7);
                        float z3 = vertexBuffer.get(i + 8);
                        float[] center1 = Math3DUtils.calculateFaceCenter(new float[]{x1, y1, z1}, new float[]{x2, y2, z2}, new float[]{x3, y3, z3});
                        float xe1 = vertexBufferNew.get(i);
                        float ye1 = vertexBufferNew.get(i + 1);
                        float ze1 = vertexBufferNew.get(i + 2);
                        float xe2 = vertexBufferNew.get(i + 3);
                        float ye2 = vertexBufferNew.get(i + 4);
                        float ze2 = vertexBufferNew.get(i + 5);
                        float xe3 = vertexBufferNew.get(i + 6);
                        float ye3 = vertexBufferNew.get(i + 7);
                        float ze3 = vertexBufferNew.get(i + 8);
                        float[] center2 = Math3DUtils.calculateFaceCenter(new float[]{xe1, ye1, ze1}, new float[]{xe2, ye2, ze2}, new float[]{xe3, ye3, ze3});
                        vertexBuffer.put(i + 0, x1 + (center2[0] - center1[0]));
                        vertexBuffer.put(i + 1, y1 + (center2[1] - center1[1]));
                        vertexBuffer.put(i + 2, z1 + (center2[2] - center1[2]));
                        vertexBuffer.put(i + 3, x2 + (center2[0] - center1[0]));
                        vertexBuffer.put(i + 4, y2 + (center2[1] - center1[1]));
                        vertexBuffer.put(i + 5, z2 + (center2[2] - center1[2]));
                        vertexBuffer.put(i + 6, x3 + (center2[0] - center1[0]));
                        vertexBuffer.put(i + 7, y3 + (center2[1] - center1[1]));
                        vertexBuffer.put(i + 8, z3 + (center2[2] - center1[2]));
                    }

                    return this;
                }
            }
        }
    }

    private static ByteBuffer createNativeByteBuffer(int length) {
        ByteBuffer bb = ByteBuffer.allocateDirect(length);
        bb.order(ByteOrder.nativeOrder());
        return bb;
    }

    public BoundingBox getBoundingBox() {
        FloatBuffer vertexBuffer = this.getVertexBuffer();
        if (vertexBuffer == null) {
            vertexBuffer = this.getVertexArrayBuffer();
        }

        if (this.boundingBox == null) {
            this.boundingBox = BoundingBox.create(this.getId() + "_BoundingBox", vertexBuffer, this.getModelMatrix());
        }

        return this.boundingBox;
    }

    public void center(float[] newPosition) {
        Tuple3 center = this.modelDimensions.getCenter();
        this.setPosition(new float[]{-center.getX() + newPosition[0], -center.getY() + newPosition[1], -center.getZ() + newPosition[2]});
    }

    public void centerAndScale(float newScale, float[] newPosition) {
        float scaleFactor = 1.0F;
        float largest = this.modelDimensions.getLargest();
        if (largest != 0.0F) {
            scaleFactor = 1.0F / largest;
        }

        this.setScale(new float[]{scaleFactor * newScale, scaleFactor * newScale, scaleFactor * newScale});
        Tuple3 center = this.modelDimensions.getCenter();
        this.setPosition(new float[]{-center.getX() + newPosition[0], -center.getY() + newPosition[1], -center.getZ() + newPosition[2]});
    }

    public static void centerAndScale(List<Object3DData> datas, float newScale, float[] newPosition) {
        float maxRight = ((Object3DData)datas.get(0)).getDimensions().rightPt;
        float maxLeft = ((Object3DData)datas.get(0)).getDimensions().leftPt;
        float maxTop = ((Object3DData)datas.get(0)).getDimensions().topPt;
        float maxBottom = ((Object3DData)datas.get(0)).getDimensions().bottomPt;
        float maxNear = ((Object3DData)datas.get(0)).getDimensions().nearPt;
        float maxFar = ((Object3DData)datas.get(0)).getDimensions().farPt;

        float lengthY;
        float lengthZ;
        float maxTop2;
        float maxBottom2;
        float maxNear2;
        float maxFar2;
        for(int i = 1; i < datas.size(); ++i) {
            lengthY = ((Object3DData)datas.get(i)).getDimensions().rightPt;
            lengthZ = ((Object3DData)datas.get(i)).getDimensions().leftPt;
            maxTop2 = ((Object3DData)datas.get(i)).getDimensions().topPt;
            maxBottom2 = ((Object3DData)datas.get(i)).getDimensions().bottomPt;
            maxNear2 = ((Object3DData)datas.get(i)).getDimensions().nearPt;
            maxFar2 = ((Object3DData)datas.get(i)).getDimensions().farPt;
            if (lengthY > maxRight) {
                maxRight = lengthY;
            }

            if (lengthZ < maxLeft) {
                maxLeft = lengthZ;
            }

            if (maxTop2 > maxTop) {
                maxTop = maxTop2;
            }

            if (maxBottom2 < maxBottom) {
                maxBottom = maxBottom2;
            }

            if (maxNear2 > maxNear) {
                maxNear = maxNear2;
            }

            if (maxFar2 < maxFar) {
                maxFar = maxFar2;
            }
        }

        float lengthX = maxRight - maxLeft;
        lengthY = maxTop - maxBottom;
        lengthZ = maxNear - maxFar;
        maxTop2 = lengthX;
        if (lengthY > lengthX) {
            maxTop2 = lengthY;
        }

        if (lengthZ > maxTop2) {
            maxTop2 = lengthZ;
        }

        maxBottom2 = (maxRight + maxLeft) / 2.0F;
        maxNear2 = (maxTop + maxBottom) / 2.0F;
        maxFar2 = (maxNear + maxFar) / 2.0F;
        float scaleFactor = 1.0F / maxTop2 * newScale;
        float translationX = -maxBottom2 + newPosition[0];
        float translationY = -maxNear2 + newPosition[1];
        float translationZ = -maxFar2 + newPosition[2];
        Iterator var20 = datas.iterator();

        while(var20.hasNext()) {
            Object3DData data = (Object3DData)var20.next();
            data.setPosition(new float[]{translationX, translationY, translationZ});
            data.setScale(new float[]{scaleFactor, scaleFactor, scaleFactor});
        }

    }

    /** @deprecated */
    @Deprecated
    public void centerScale() {
        float scaleFactor = 1.0F;
        float largest = this.modelDimensions.getLargest();
        if (largest != 0.0F) {
            scaleFactor = 1.0F / largest;
        }

        Log.i("Object3DData", "Scaling model with factor: " + scaleFactor + ". Largest: " + largest);
        Tuple3 center = this.modelDimensions.getCenter();
        Log.i("Object3DData", "Objects actual position: " + center.toString());
        FloatBuffer vertexBuffer = this.getVertexBuffer() != null ? this.getVertexBuffer() : this.getVertexArrayBuffer();

        for(int i = 0; i < vertexBuffer.capacity() / 3; ++i) {
            float x0 = vertexBuffer.get(i * 3);
            float y0 = vertexBuffer.get(i * 3 + 1);
            float z0 = vertexBuffer.get(i * 3 + 2);
            float x = (x0 - center.getX()) * scaleFactor;
            vertexBuffer.put(i * 3, x);
            float y = (y0 - center.getY()) * scaleFactor;
            vertexBuffer.put(i * 3 + 1, y);
            float z = (z0 - center.getZ()) * scaleFactor;
            vertexBuffer.put(i * 3 + 2, z);
        }

    }

    public void addError(String error) {
        this.errors.add(error);
    }

    public List<String> getErrors() {
        return this.errors;
    }
}
