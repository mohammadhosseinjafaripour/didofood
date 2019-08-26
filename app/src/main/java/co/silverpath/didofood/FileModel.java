package co.silverpath.didofood;

public class FileModel {
    String png;
    String obj;

    public FileModel() {
    }

    public FileModel(String png, String obj) {
        this.png = png;
        this.obj = obj;
    }

    public String getPng() {
        return png;
    }

    public void setPng(String png) {
        this.png = png;
    }

    public String getObj() {
        return obj;
    }

    public void setObj(String obj) {
        this.obj = obj;
    }
}
