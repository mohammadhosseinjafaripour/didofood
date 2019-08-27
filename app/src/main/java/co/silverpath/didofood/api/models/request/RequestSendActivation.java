package co.silverpath.didofood.api.models.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class RequestSendActivation {

    @SerializedName("mobile")
    @Expose
    private String mobile;
    @SerializedName("country_id")
    @Expose
    private Integer countryId;

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public Integer getCountryId() {
        return countryId;
    }

    public void setCountryId(Integer countryId) {
        this.countryId = countryId;
    }

}