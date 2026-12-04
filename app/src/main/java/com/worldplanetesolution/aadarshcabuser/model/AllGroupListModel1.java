package com.worldplanetesolution.aadarshcabuser.model;



import java.util.List;

public class AllGroupListModel1 {
    int success;
    List<GroupList1> result;


    public AllGroupListModel1(int success, List<GroupList1> result) {
        this.success = success;
        this.result = result;
    }

    public int getSuccess() {
        return success;
    }

    public void setSuccess(int success) {
        this.success = success;
    }

    public List<GroupList1> getResult() {
        return result;
    }

    public void setResult(List<GroupList1> result) {
        this.result = result;
    }
}
