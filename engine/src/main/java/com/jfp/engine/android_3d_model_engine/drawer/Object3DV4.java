//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.drawer;

class Object3DV4 extends Object3DImpl {
    protected static final String vertexShaderCode = "uniform mat4 u_MVPMatrix;attribute vec4 a_Position;attribute vec4 a_Color;varying vec4 vColor;attribute vec2 a_TexCoordinate;varying vec2 v_TexCoordinate;void main() {  vColor = a_Color;  v_TexCoordinate = a_TexCoordinate;  gl_Position = u_MVPMatrix * a_Position;  gl_PointSize = 2.5;  \n}";
    protected static final String fragmentShaderCode = "precision mediump float;varying vec4 vColor;uniform sampler2D u_Texture;varying vec2 v_TexCoordinate;void main() {  gl_FragColor = vColor * texture2D(u_Texture, v_TexCoordinate);}";

    public Object3DV4() {
        super("V4", "uniform mat4 u_MVPMatrix;attribute vec4 a_Position;attribute vec4 a_Color;varying vec4 vColor;attribute vec2 a_TexCoordinate;varying vec2 v_TexCoordinate;void main() {  vColor = a_Color;  v_TexCoordinate = a_TexCoordinate;  gl_Position = u_MVPMatrix * a_Position;  gl_PointSize = 2.5;  \n}", "precision mediump float;varying vec4 vColor;uniform sampler2D u_Texture;varying vec2 v_TexCoordinate;void main() {  gl_FragColor = vColor * texture2D(u_Texture, v_TexCoordinate);}", new String[]{"a_Position", "a_Color", "a_TexCoordinate"});
    }

    protected boolean supportsColors() {
        return true;
    }

    protected boolean supportsTextures() {
        return true;
    }
}
