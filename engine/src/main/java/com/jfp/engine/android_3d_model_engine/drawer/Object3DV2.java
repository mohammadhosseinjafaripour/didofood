//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.drawer;

class Object3DV2 extends Object3DImpl {
    private static final String vertexShaderCode = "uniform mat4 u_MVPMatrix;attribute vec4 a_Position;attribute vec4 a_Color;varying vec4 vColor;void main() {  vColor = a_Color;  gl_Position = u_MVPMatrix * a_Position;  gl_PointSize = 2.5;  \n}";
    private static final String fragmentShaderCode = "precision mediump float;varying vec4 vColor;void main() {  gl_FragColor = vColor;}";

    public Object3DV2() {
        super("V2", "uniform mat4 u_MVPMatrix;attribute vec4 a_Position;attribute vec4 a_Color;varying vec4 vColor;void main() {  vColor = a_Color;  gl_Position = u_MVPMatrix * a_Position;  gl_PointSize = 2.5;  \n}", "precision mediump float;varying vec4 vColor;void main() {  gl_FragColor = vColor;}", new String[]{"a_Position", "a_Color"});
    }

    protected boolean supportsColors() {
        return true;
    }
}
