package co.silverpath.didofood.api.models.request;


import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class RequestgetAdsBannersSlider {

    @SerializedName("codes")
    @Expose
    private List<String> codes = null;

    public List<String> getCodes() {
        return codes;
    }

    public void setCodes(List<String> codes) {
        this.codes = codes;
    }

}