//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.drawer;

class Object3DV1 extends Object3DImpl {
    private static final String vertexShaderCode = "uniform mat4 u_MVPMatrix;attribute vec4 a_Position;void main() {  gl_Position = u_MVPMatrix * a_Position;\n  gl_PointSize = 20.0;  \n}";
    private static final String fragmentShaderCode = "precision mediump float;uniform vec4 vColor;void main() {  gl_FragColor = vColor;}";

    public Object3DV1() {
        super("V1", "uniform mat4 u_MVPMatrix;attribute vec4 a_Position;void main() {  gl_Position = u_MVPMatrix * a_Position;\n  gl_PointSize = 20.0;  \n}", "precision mediump float;uniform vec4 vColor;void main() {  gl_FragColor = vColor;}", new String[]{"a_Position"});
    }

    protected boolean supportsColors() {
        return false;
    }
}
