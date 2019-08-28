package co.silverpath.didofood.api.models.result;

import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class FavoriteStoresResult {

    @SerializedName("count_all")
    @Expose
    private Integer countAll;
    @SerializedName("store_list")
    @Expose
    private List<StoreList> storeList = null;

    public Integer getCountAll() {
        return countAll;
    }

    public void setCountAll(Integer countAll) {
        this.countAll = countAll;
    }

    public List<StoreList> getStoreList() {
        return storeList;
    }

    public void setStoreList(List<StoreList> storeList) {
        this.storeList = storeList;
    }

}