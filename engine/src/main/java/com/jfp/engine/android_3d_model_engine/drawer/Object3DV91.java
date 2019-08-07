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
import java.util.List;

class Object3DV91 extends Object3DImpl {
    private static final String vertexShaderCode = "const int MAX_JOINTS = 60;\nuniform mat4 u_MVPMatrix;      \nattribute vec4 a_Position;     \nattribute vec3 in_jointIndices;\nattribute vec3 in_weights;\nuniform mat4 jointTransforms[MAX_JOINTS];\nuniform vec4 vColor;\nvarying vec4 v_Color;\nattribute vec2 a_TexCoordinate;\nvarying vec2 v_TexCoordinate;\nvoid main()                    \n{                              \n  vec4 totalLocalPos = vec4(0.0);\n    mat4 jointTransform = jointTransforms[int(in_jointIndices[0])];\n    vec4 posePosition = jointTransform * a_Position;\n    totalLocalPos += posePosition * in_weights[0];\n    jointTransform = jointTransforms[int(in_jointIndices[1])];\n    posePosition = jointTransform * a_Position;\n    totalLocalPos += posePosition * in_weights[1];\n    jointTransform = jointTransforms[int(in_jointIndices[2])];\n    posePosition = jointTransform * a_Position;\n    totalLocalPos += posePosition * in_weights[2];\n  gl_Position = u_MVPMatrix * totalLocalPos;\n  gl_PointSize = 2.5;         \n   v_Color = vColor;\n   v_Color[3] = vColor[3];\n  v_TexCoordinate = a_TexCoordinate;\n}                              \n";
    private static final String fragmentShaderCode = "precision mediump float;\nvarying vec4 v_Color;\nuniform sampler2D u_Texture;\nvarying vec2 v_TexCoordinate;\nvoid main() {\n  gl_FragColor = v_Color * texture2D(u_Texture, v_TexCoordinate);\n}";

    public Object3DV91() {
        super("V91", "const int MAX_JOINTS = 60;\nuniform mat4 u_MVPMatrix;      \nattribute vec4 a_Position;     \nattribute vec3 in_jointIndices;\nattribute vec3 in_weights;\nuniform mat4 jointTransforms[MAX_JOINTS];\nuniform vec4 vColor;\nvarying vec4 v_Color;\nattribute vec2 a_TexCoordinate;\nvarying vec2 v_TexCoordinate;\nvoid main()                    \n{                              \n  vec4 totalLocalPos = vec4(0.0);\n    mat4 jointTransform = jointTransforms[int(in_jointIndices[0])];\n    vec4 posePosition = jointTransform * a_Position;\n    totalLocalPos += posePosition * in_weights[0];\n    jointTransform = jointTransforms[int(in_jointIndices[1])];\n    posePosition = jointTransform * a_Position;\n    totalLocalPos += posePosition * in_weights[1];\n    jointTransform = jointTransforms[int(in_jointIndices[2])];\n    posePosition = jointTransform * a_Position;\n    totalLocalPos += posePosition * in_weights[2];\n  gl_Position = u_MVPMatrix * totalLocalPos;\n  gl_PointSize = 2.5;         \n   v_Color = vColor;\n   v_Color[3] = vColor[3];\n  v_TexCoordinate = a_TexCoordinate;\n}                              \n", "precision mediump float;\nvarying vec4 v_Color;\nuniform sampler2D u_Texture;\nvarying vec2 v_TexCoordinate;\nvoid main() {\n  gl_FragColor = v_Color * texture2D(u_Texture, v_TexCoordinate);\n}", new String[]{"a_Position", "in_jointIndices", "in_weights", "a_TexCoordinate"});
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
                    String jointTransformHandleName = (String)this.cache1.get(i);
                    if (jointTransformHandleName == null) {
                        jointTransformHandleName = "jointTransforms[" + i + "]";
                        this.cache1.put(i, jointTransformHandleName);
                    }

                    int jointTransformsHandle = GLES20.glGetUniformLocation(this.mProgram, jointTransformHandleName);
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
            }
        }
    }

    protected boolean supportsTextures() {
        return true;
    }
}
