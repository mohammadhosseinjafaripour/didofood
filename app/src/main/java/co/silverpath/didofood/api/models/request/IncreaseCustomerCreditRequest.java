package co.silverpath.didofood.api.models.request;




import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class IncreaseCustomerCreditRequest {

    @SerializedName("added_amount")
    @Expose
    private String addedAmount;

    public String getAddedAmount() {
        return addedAmount;
    }

    public void setAddedAmount(String addedAmount) {
        this.addedAmount = addedAmount;
    }

}