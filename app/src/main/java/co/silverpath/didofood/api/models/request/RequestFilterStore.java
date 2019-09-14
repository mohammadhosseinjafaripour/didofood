package co.silverpath.didofood.api.models.request;

import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class RequestFilterStore {

    @SerializedName("title_contains")
    @Expose
    private String titleContains;
    @SerializedName("latitude")
    @Expose
    private Integer latitude;
    @SerializedName("longitude")
    @Expose
    private Integer longitude;
    @SerializedName("currency_id")
    @Expose
    private Integer currencyId;
    @SerializedName("order_by")
    @Expose
    private Integer orderBy;
    @SerializedName("store_type")
    @Expose
    private Integer storeType;
    @SerializedName("menus_categories_services")
    @Expose
    private List<Integer> menusCategoriesServices = null;
    @SerializedName("service_categories")
    @Expose
    private List<Integer> serviceCategories = null;
    @SerializedName("page_number")
    @Expose
    private Integer pageNumber;
    @SerializedName("page_size")
    @Expose
    private Integer pageSize;

    public String getTitleContains() {
        return titleContains;
    }

    public void setTitleContains(String titleContains) {
        this.titleContains = titleContains;
    }

    public Integer getLatitude() {
        return latitude;
    }

    public void setLatitude(Integer latitude) {
        this.latitude = latitude;
    }

    public Integer getLongitude() {
        return longitude;
    }

    public void setLongitude(Integer longitude) {
        this.longitude = longitude;
    }

    public Integer getCurrencyId() {
        return currencyId;
    }

    public void setCurrencyId(Integer currencyId) {
        this.currencyId = currencyId;
    }

    public Integer getOrderBy() {
        return orderBy;
    }

    public void setOrderBy(Integer orderBy) {
        this.orderBy = orderBy;
    }

    public Integer getStoreType() {
        return storeType;
    }

    public void setStoreType(Integer storeType) {
        this.storeType = storeType;
    }

    public List<Integer> getMenusCategoriesServices() {
        return menusCategoriesServices;
    }

    public void setMenusCategoriesServices(List<Integer> menusCategoriesServices) {
        this.menusCategoriesServices = menusCategoriesServices;
    }

    public List<Integer> getServiceCategories() {
        return serviceCategories;
    }

    public void setServiceCategories(List<Integer> serviceCategories) {
        this.serviceCategories = serviceCategories;
    }

    public Integer getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

}