package com.worldplanetesolution.aadarshcabuser.model;

public class SameModel {
    int success;
    String Data;


    public SameModel(int success, String data) {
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
