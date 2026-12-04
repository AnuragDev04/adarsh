package com.worldplanetesolution.aadarshcabuser.model;

public class ServiceModel {
    private String s_info_name;
    private int s_info_img;

    public ServiceModel(String s_info_name, int s_info_img) {
        this.s_info_name = s_info_name;
        this.s_info_img = s_info_img;
    }

    public String getS_info_name() {
        return s_info_name;
    }

    public void setS_info_name(String s_info_name) {
        this.s_info_name = s_info_name;
    }

    public int getS_info_img() {
        return s_info_img;
    }

    public void setS_info_img(int s_info_img) {
        this.s_info_img = s_info_img;
    }
}
