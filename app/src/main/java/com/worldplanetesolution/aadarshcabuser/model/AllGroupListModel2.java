package com.worldplanetesolution.aadarshcabuser.model;



import java.util.List;

public class AllGroupListModel2 {
    int success;
    List<GroupList2> result;


    public AllGroupListModel2(int success, List<GroupList2> result) {
        this.success = success;
        this.result = result;
    }

    public int getSuccess() {
        return success;
    }

    public void setSuccess(int success) {
        this.success = success;
    }

    public List<GroupList2> getResult() {
        return result;
    }

    public void setResult(List<GroupList2> result) {
        this.result = result;
    }
}
