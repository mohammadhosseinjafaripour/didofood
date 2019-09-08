

package co.silverpath.didofood.api.models.request;

import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import co.silverpath.didofood.api.models.result.Store;

public class FilterStoreFilterStoreResult   {

    @SerializedName("stores")
    @Expose
    private List<Store> stores = null;
    @SerializedName("count_all")
    @Expose
    private Integer countAll;

    public List<Store> getStores() {
        return stores;
    }

    public void setStores(List<Store> stores) {
        this.stores = stores;
    }

    public Integer getCountAll() {
        return countAll;
    }

    public void setCountAll(Integer countAll) {
        this.countAll = countAll;
    }

}