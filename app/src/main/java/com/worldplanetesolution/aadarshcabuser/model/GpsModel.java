package com.worldplanetesolution.aadarshcabuser.model;

public class GpsModel {
    int success;
    String Data;

    public GpsModel(int success, String data) {
        this.success = success;
        Data = data;
    }

    public int getSuccess() {
        return success;
    }

    public void setSuccess(int success) {
        this.success = success;
    }

    public String getData() {
        return Data;
    }

    public void setData(String data) {
        Data = data;
    }
}
