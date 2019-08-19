package com.example.a3d.amir.model_fake;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Created by mojtaba on 3/27/2018.
 */

public class Providers {


    @SerializedName("Id")
    @Expose
    private String id;
    @SerializedName("Enabled")
    @Expose
    private Boolean enabled;
    @SerializedName("ProviderTypeCode")
    @Expose
    private Integer providerTypeCode;
    @SerializedName("ProviderTypeDescription")
    @Expose
    private String providerTypeDescription;
    @SerializedName("Title")
    @Expose
    private String title;
    @SerializedName("LatinTitle")
    @Expose
    private String latinTitle;
    @SerializedName("Address")
    @Expose
    private String address;
    @SerializedName("Phone")
    @Expose
    private String phone;
    @SerializedName("Phone2")
    @Expose
    private String phone2;
    @SerializedName("LogoFileId")
    @Expose
    private String logoFileId;
    @SerializedName("PositionLat")
    @Expose
    private String positionLat;
    @SerializedName("PositionLng")
    @Expose
    private String positionLng;
    @SerializedName("Discount")
    @Expose
    private Integer discount;
    @SerializedName("PersianDiscountStartDate")
    @Expose
    private String persianDiscountStartDate;
    @SerializedName("PersianDiscountFinishDate")
    @Expose
    private String persianDiscountFinishDate;
    @SerializedName("Terms")
    @Expose
    private String Terms;
    @SerializedName("LikeCounter")
    @Expose
    private Integer likeCounter;
    @SerializedName("IsFavorite")
    @Expose
    private Boolean isFavorite;
    @SerializedName("IsDisounted")
    @Expose
    private Boolean isDisounted;
    @SerializedName("Rate")
    @Expose
    private Float rate;
    @SerializedName("CountReviews")
    @Expose
    private Integer countReviews;
    @SerializedName("Distance")
    @Expose
    private Double distance;

    public Providers(String id, String title, String latinTitle, String address, String phone, String phone2, Integer likeCounter, Boolean isFavorite, Boolean isDisounted) {
        this.id = id;
        this.title = title;
        this.latinTitle = latinTitle;
        this.address = address;
        this.phone = phone;
        this.phone2 = phone2;
        this.likeCounter = likeCounter;
        this.isFavorite = isFavorite;
        this.isDisounted = isDisounted;
    }

    public String getTerms() {
        return Terms;
    }

    public void setTerms(String terms) {
        Terms = terms;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public Integer getProviderTypeCode() {
        return providerTypeCode;
    }

    public void setProviderTypeCode(Integer providerTypeCode) {
        this.providerTypeCode = providerTypeCode;
    }

    public String getProviderTypeDescription() {
        return providerTypeDescription;
    }

    public void setProviderTypeDescription(String providerTypeDescription) {
        this.providerTypeDescription = providerTypeDescription;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLatinTitle() {
        return latinTitle;
    }

    public void setLatinTitle(String latinTitle) {
        this.latinTitle = latinTitle;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone2() {
        return phone2;
    }

    public void setPhone2(String phone2) {
        this.phone2 = phone2;
    }

    public String getLogoFileId() {
        return logoFileId;
    }

    public void setLogoFileId(String logoFileId) {
        this.logoFileId = logoFileId;
    }

    public String getPositionLat() {
        return positionLat;
    }

    public void setPositionLat(String positionLat) {
        this.positionLat = positionLat;
    }

    public String getPositionLng() {
        return positionLng;
    }

    public void setPositionLng(String positionLng) {
        this.positionLng = positionLng;
    }

    public Integer getDiscount() {
        return discount;
    }

    public void setDiscount(Integer discount) {
        this.discount = discount;
    }

    public String getPersianDiscountStartDate() {
        return persianDiscountStartDate;
    }

    public void setPersianDiscountStartDate(String persianDiscountStartDate) {
        this.persianDiscountStartDate = persianDiscountStartDate;
    }

    public String getPersianDiscountFinishDate() {
        return persianDiscountFinishDate;
    }

    public void setPersianDiscountFinishDate(String persianDiscountFinishDate) {
        this.persianDiscountFinishDate = persianDiscountFinishDate;
    }

    public Integer getLikeCounter() {
        return likeCounter;
    }

    public void setLikeCounter(Integer likeCounter) {
        this.likeCounter = likeCounter;
    }

    public Boolean getIsFavorite() {
        return isFavorite;
    }

    public void setIsFavorite(Boolean isFavorite) {
        this.isFavorite = isFavorite;
    }

    public Boolean getIsDisounted() {
        return isDisounted;
    }

    public void setIsDisounted(Boolean isDisounted) {
        this.isDisounted = isDisounted;
    }

    public Float getRate() {
        return rate;
    }

    public void setRate(Float rate) {
        this.rate = rate;
    }

    public Integer getCountReviews() {
        return countReviews;
    }

    public void setCountReviews(Integer countReviews) {
        this.countReviews = countReviews;
    }

    public Double getDistance() {
        return distance;
    }

    public void setDistance(Double distance) {
        this.distance = distance;
    }



}
