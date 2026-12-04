package com.worldplanetesolution.aadarshcabuser.model;

public class ImageModel1 {
    int success;
        String profile_img;

    public ImageModel1(int success, String profile_img) {
        this.success = success;
        this.profile_img = profile_img;
    }

    public int getSuccess() {
        return success;
    }

    public void setSuccess(int success) {
        this.success = success;
    }

    public String getProfile_img() {
        return profile_img;
    }

    public void setProfile_img(String profile_img) {
        this.profile_img = profile_img;
    }
}
