package com.worldplanetesolution.aadarshcabuser.model;

import java.io.Serializable;

public class GroupList1 implements Serializable {
    String id, model_name;

    public GroupList1(String id, String model_name) {
        this.id = id;
        this.model_name = model_name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getModel_name() {
        return model_name;
    }

    public void setModel_name(String model_name) {
        this.model_name = model_name;
    }
    @Override
    public String toString() {
        return model_name;
    }
    @Override
    public boolean equals(Object obj) {
        if(obj instanceof GroupList1){
            GroupList1 c = (GroupList1) obj;
            if(c.getModel_name().equals(model_name) && c.getId() == id)
                return true;
        }
        return false;
    }
}
