package com.worldplanetesolution.aadarshcabuser.model;

import java.util.HashMap;
import java.util.Map;

public class Data {

    private String userId;
    private String name;
    private String registrationCode;
    private String mobileNo;
    private String emailId;
    private String address;
    private String profileImage;


    private Map<String, Object> additionalProperties = new HashMap<String, Object>();


    public Data(String userId, String name, String emailId,String mobileNo , String address, String profileImage) {
        this.userId = userId;
        this.name = name;
        this.emailId = emailId;
        this.mobileNo = mobileNo;
        this.address = address;
        this.profileImage = profileImage;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegistrationCode() {
        return registrationCode;
    }

    public void setRegistrationCode(String registrationCode) {
        this.registrationCode = registrationCode;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getProfileImage() {
        return profileImage;
    }

    public void setProfileImage(String profileImage) {
        this.profileImage = profileImage;
    }

    public Map<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }
    public void setAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
    }

}
