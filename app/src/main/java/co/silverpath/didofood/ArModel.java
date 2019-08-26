package co.silverpath.didofood;

public class ArModel {
    String download_Status;
    String ar_exist;
    String ar_guid;
    String store_id;

    public ArModel() {
    }

    public ArModel(String download_Status, String ar_exist, String ar_guid, String store_id) {
        this.download_Status = download_Status;
        this.ar_exist = ar_exist;
        this.ar_guid = ar_guid;
        this.store_id = store_id;
    }

    public String getStore_id() {
        return store_id;
    }

    public void setStore_id(String store_id) {
        this.store_id = store_id;
    }

    public String getDownload_Status() {
        return download_Status;
    }

    public void setDownload_Status(String download_Status) {
        this.download_Status = download_Status;
    }

    public String getAr_exist() {
        return ar_exist;
    }

    public void setAr_exist(String ar_exist) {
        this.ar_exist = ar_exist;
    }

    public String getAr_guid() {
        return ar_guid;
    }

    public void setAr_guid(String ar_guid) {
        this.ar_guid = ar_guid;
    }
}
