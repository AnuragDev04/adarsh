package com.worldplanetesolution.aadarshcabuser.model;

import java.io.Serializable;

public class GroupList2 implements Serializable {
    String id, batch_name;


    public GroupList2(String id, String batch_name) {
        this.id = id;
        this.batch_name = batch_name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBatch_name() {
        return batch_name;
    }

    public void setBatch_name(String batch_name) {
        this.batch_name = batch_name;
    }

    @Override
    public String toString() {
        return batch_name;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof GroupList2){
            GroupList2 c = (GroupList2) obj;
            if(c.getBatch_name().equals(batch_name) && c.getId() == id)
                return true;
        }
        return false;
    }
}
