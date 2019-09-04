package co.silverpath.didofood.api.models.result;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ServiceList {

@SerializedName("id")
@Expose
private String id;
@SerializedName("service_categorie_id")
@Expose
private String serviceCategorieId;
@SerializedName("service_category_title")
@Expose
private String serviceCategoryTitle;
@SerializedName("service_category_icon_url")
@Expose
private String serviceCategoryIconUrl;
@SerializedName("store_id")
@Expose
private String storeId;
@SerializedName("service_type_desc")
@Expose
private String serviceTypeDesc;
@SerializedName("service_type_id")
@Expose
private Integer serviceTypeId;
@SerializedName("position")
@Expose
private Integer position;
@SerializedName("enabled")
@Expose
private Boolean enabled;
@SerializedName("title")
@Expose
private String title;
@SerializedName("unit_price")
@Expose
private String unitPrice;
@SerializedName("discount_price")
@Expose
private Object discountPrice;
@SerializedName("total_price")
@Expose
private Object totalPrice;
@SerializedName("ar_url")
@Expose
private String arUrl;
@SerializedName("days_description")
@Expose
private String daysDescription;
@SerializedName("days_active")
@Expose
private String daysActive;

public String getId() {
return id;
}

public void setId(String id) {
this.id = id;
}

public String getServiceCategorieId() {
return serviceCategorieId;
}

public void setServiceCategorieId(String serviceCategorieId) {
this.serviceCategorieId = serviceCategorieId;
}

public String getServiceCategoryTitle() {
return serviceCategoryTitle;
}

public void setServiceCategoryTitle(String serviceCategoryTitle) {
this.serviceCategoryTitle = serviceCategoryTitle;
}

public String getServiceCategoryIconUrl() {
return serviceCategoryIconUrl;
}

public void setServiceCategoryIconUrl(String serviceCategoryIconUrl) {
this.serviceCategoryIconUrl = serviceCategoryIconUrl;
}

public String getStoreId() {
return storeId;
}

public void setStoreId(String storeId) {
this.storeId = storeId;
}

public String getServiceTypeDesc() {
return serviceTypeDesc;
}

public void setServiceTypeDesc(String serviceTypeDesc) {
this.serviceTypeDesc = serviceTypeDesc;
}

public Integer getServiceTypeId() {
return serviceTypeId;
}

public void setServiceTypeId(Integer serviceTypeId) {
this.serviceTypeId = serviceTypeId;
}

public Integer getPosition() {
return position;
}

public void setPosition(Integer position) {
this.position = position;
}

public Boolean getEnabled() {
return enabled;
}

public void setEnabled(Boolean enabled) {
this.enabled = enabled;
}

public String getTitle() {
return title;
}

public void setTitle(String title) {
this.title = title;
}

public String getUnitPrice() {
return unitPrice;
}

public void setUnitPrice(String unitPrice) {
this.unitPrice = unitPrice;
}

public Object getDiscountPrice() {
return discountPrice;
}

public void setDiscountPrice(Object discountPrice) {
this.discountPrice = discountPrice;
}

public Object getTotalPrice() {
return totalPrice;
}

public void setTotalPrice(Object totalPrice) {
this.totalPrice = totalPrice;
}

public String getArUrl() {
return arUrl;
}

public void setArUrl(String arUrl) {
this.arUrl = arUrl;
}

public String getDaysDescription() {
return daysDescription;
}

public void setDaysDescription(String daysDescription) {
this.daysDescription = daysDescription;
}

public String getDaysActive() {
return daysActive;
}

public void setDaysActive(String daysActive) {
this.daysActive = daysActive;
}

}