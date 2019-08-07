//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.drawer;

import android.opengl.GLES20;
import com.jfp.engine.android_3d_model_engine.model.AnimatedModel;
import com.jfp.engine.android_3d_model_engine.model.Object3DData;
import com.jfp.engine.util.android.GLUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Object3DV9 extends Object3DImpl {
    private static final String vertexShaderCode = "const int MAX_JOINTS = 60;\nconst int MAX_WEIGHTS = 3;\nuniform mat4 u_MVPMatrix;      \nattribute vec4 a_Position;     \nattribute vec3 in_jointIndices;\nattribute vec3 in_weights;\nuniform mat4 jointTransforms[MAX_JOINTS];\nuniform mat4 u_MVMatrix;\nuniform vec3 u_LightPos;\nattribute vec3 a_Normal;\nuniform vec4 vColor;\nvarying vec4 v_Color;\nattribute vec2 a_TexCoordinate;\nvarying vec2 v_TexCoordinate;\nvoid main()                    \n{                              \n  vec4 totalLocalPos = vec4(0.0);\n    mat4 jointTransform = jointTransforms[int(in_jointIndices[0])];\n    vec4 posePosition = jointTransform * a_Position;\n    totalLocalPos += posePosition * in_weights[0];\n    jointTransform = jointTransforms[int(in_jointIndices[1])];\n    posePosition = jointTransform * a_Position;\n    totalLocalPos += posePosition * in_weights[1];\n    jointTransform = jointTransforms[int(in_jointIndices[2])];\n    posePosition = jointTransform * a_Position;\n    totalLocalPos += posePosition * in_weights[2];\n  gl_Position = u_MVPMatrix * totalLocalPos;\n  gl_PointSize = 2.5;         \n   vec3 modelViewVertex = vec3(u_MVMatrix * a_Position);\n             vec3 lightVector = normalize(u_LightPos - modelViewVertex);\n       vec3 modelViewNormal = vec3(u_MVMatrix * vec4(a_Normal, 0.0));\n    float diffuse = max(dot(modelViewNormal, lightVector), 0.1);\n      float distance = length(u_LightPos - modelViewVertex);\n            diffuse = diffuse * (1.0 / (1.0 + (0.05 * distance * distance)));\n  diffuse = diffuse + 0.5;   v_Color = vColor * diffuse;\n   v_Color[3] = vColor[3];\n  v_TexCoordinate = a_TexCoordinate;\n}                              \n";
    private static final String fragmentShaderCode = "precision mediump float;\nvarying vec4 v_Color;\nuniform sampler2D u_Texture;\nvarying vec2 v_TexCoordinate;\nvoid main() {\n  gl_FragColor = v_Color * texture2D(u_Texture, v_TexCoordinate);\n}";

    public Object3DV9() {
        super("V9", "const int MAX_JOINTS = 60;\nconst int MAX_WEIGHTS = 3;\nuniform mat4 u_MVPMatrix;      \nattribute vec4 a_Position;     \nattribute vec3 in_jointIndices;\nattribute vec3 in_weights;\nuniform mat4 jointTransforms[MAX_JOINTS];\nuniform mat4 u_MVMatrix;\nuniform vec3 u_LightPos;\nattribute vec3 a_Normal;\nuniform vec4 vColor;\nvarying vec4 v_Color;\nattribute vec2 a_TexCoordinate;\nvarying vec2 v_TexCoordinate;\nvoid main()                    \n{                              \n  vec4 totalLocalPos = vec4(0.0);\n    mat4 jointTransform = jointTransforms[int(in_jointIndices[0])];\n    vec4 posePosition = jointTransform * a_Position;\n    totalLocalPos += posePosition * in_weights[0];\n    jointTransform = jointTransforms[int(in_jointIndices[1])];\n    posePosition = jointTransform * a_Position;\n    totalLocalPos += posePosition * in_weights[1];\n    jointTransform = jointTransforms[int(in_jointIndices[2])];\n    posePosition = jointTransform * a_Position;\n    totalLocalPos += posePosition * in_weights[2];\n  gl_Position = u_MVPMatrix * totalLocalPos;\n  gl_PointSize = 2.5;         \n   vec3 modelViewVertex = vec3(u_MVMatrix * a_Position);\n             vec3 lightVector = normalize(u_LightPos - modelViewVertex);\n       vec3 modelViewNormal = vec3(u_MVMatrix * vec4(a_Normal, 0.0));\n    float diffuse = max(dot(modelViewNormal, lightVector), 0.1);\n      float distance = length(u_LightPos - modelViewVertex);\n            diffuse = diffuse * (1.0 / (1.0 + (0.05 * distance * distance)));\n  diffuse = diffuse + 0.5;   v_Color = vColor * diffuse;\n   v_Color[3] = vColor[3];\n  v_TexCoordinate = a_TexCoordinate;\n}                              \n", "precision mediump float;\nvarying vec4 v_Color;\nuniform sampler2D u_Texture;\nvarying vec2 v_TexCoordinate;\nvoid main() {\n  gl_FragColor = v_Color * texture2D(u_Texture, v_TexCoordinate);\n}", new String[]{"a_Position", "in_jointIndices", "in_weights", "a_Normal", "a_TexCoordinate"});
    }

    public void draw(Object3DData obj, float[] pMatrix, float[] vMatrix, int drawMode, int drawSize, int textureId, float[] lightPos) {
        AnimatedModel animatedModel = (AnimatedModel)obj;
        GLES20.glUseProgram(this.mProgram);
        int in_weightsHandle = GLES20.glGetAttribLocation(this.mProgram, "in_weights");
        GLUtil.checkGlError("glGetAttribLocation");
        if (in_weightsHandle < 0) {
            throw new RuntimeException("handle 'in_weights' not found");
        } else {
            GLES20.glEnableVertexAttribArray(in_weightsHandle);
            GLUtil.checkGlError("glEnableVertexAttribArray");
            animatedModel.getVertexWeights().position(0);
            GLES20.glVertexAttribPointer(in_weightsHandle, 3, 5126, false, 0, animatedModel.getVertexWeights());
            GLUtil.checkGlError("glVertexAttribPointer");
            int in_jointIndicesHandle = GLES20.glGetAttribLocation(this.mProgram, "in_jointIndices");
            GLUtil.checkGlError("glGetAttribLocation");
            if (in_jointIndicesHandle < 0) {
                throw new RuntimeException("handle 'in_jointIndicesHandle' not found");
            } else {
                GLES20.glEnableVertexAttribArray(in_jointIndicesHandle);
                GLUtil.checkGlError("glEnableVertexAttribArray");
                animatedModel.getJointIds().position(0);
                GLES20.glVertexAttribPointer(in_jointIndicesHandle, 3, 5126, false, 0, animatedModel.getJointIds());
                GLUtil.checkGlError("glVertexAttribPointer");
                float[][] jointTransformsArray = animatedModel.getJointTransforms();
                List<Integer> handles = new ArrayList();

                for(int i = 0; i < jointTransformsArray.length; ++i) {
                    float[] jointTransform = jointTransformsArray[i];
                    int jointTransformsHandle = GLES20.glGetUniformLocation(this.mProgram, "jointTransforms[" + i + "]");
                    if (jointTransformsHandle < 0) {
                        throw new RuntimeException("handle 'jointTransformsHandle[" + i + "]' not found");
                    }

                    GLUtil.checkGlError("glGetUniformLocation");
                    GLES20.glUniformMatrix4fv(jointTransformsHandle, 1, false, jointTransform, 0);
                    handles.add(jointTransformsHandle);
                }

                super.draw(obj, pMatrix, vMatrix, drawMode, drawSize, textureId, lightPos);
                GLES20.glDisableVertexAttribArray(in_weightsHandle);
                GLES20.glDisableVertexAttribArray(in_jointIndicesHandle);

                int var17;
                for(Iterator var16 = handles.iterator(); var16.hasNext(); var17 = (Integer)var16.next()) {
                }

            }
        }
    }

    protected boolean supportsNormals() {
        return true;
    }

    protected boolean supportsLighting() {
        return true;
    }

    protected boolean supportsMvMatrix() {
        return true;
    }

    protected boolean supportsTextures() {
        return true;
    }
}
