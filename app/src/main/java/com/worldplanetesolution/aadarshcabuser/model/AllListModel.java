package com.worldplanetesolution.aadarshcabuser.model;

import java.util.List;

public class AllListModel {
    int success;
    List<ListModel> Data;

    public AllListModel(int success, List<ListModel> data) {
        this.success = success;
        Data = data;
    }

    public int getSuccess() {
        return success;
    }

    public void setSuccess(int success) {
        this.success = success;
    }

    public List<ListModel> getData() {
        return Data;
    }

    public void setData(List<ListModel> data) {
        Data = data;
    }
}
