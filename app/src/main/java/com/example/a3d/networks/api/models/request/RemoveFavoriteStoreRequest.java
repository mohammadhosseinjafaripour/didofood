package com.example.a3d.networks.api.models.request;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class RemoveFavoriteStoreRequest {

    @SerializedName("store_id")
    @Expose
    private String storeId;

    public String getStoreId() {
        return storeId;
    }

    public void setStoreId(String storeId) {
        this.storeId = storeId;
    }

}