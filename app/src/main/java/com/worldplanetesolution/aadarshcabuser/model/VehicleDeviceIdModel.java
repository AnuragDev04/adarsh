package com.worldplanetesolution.aadarshcabuser.model;

import java.util.List;

public class VehicleDeviceIdModel {
    String status, responsemessage;
    int statuscode;
    public EntityModel entity;

    public VehicleDeviceIdModel(String status, String responsemessage, int statuscode, EntityModel entity) {
        this.status = status;
        this.responsemessage = responsemessage;
        this.statuscode = statuscode;
        this.entity = entity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public int getStatuscode() {
        return statuscode;
    }

    public void setStatuscode(int statuscode) {
        this.statuscode = statuscode;
    }

    public String getResponsemessage() {
        return responsemessage;
    }

    public void setResponsemessage(String responsemessage) {
        this.responsemessage = responsemessage;
    }

    public EntityModel getEntity() {
        return entity;
    }

    public void setEntity(EntityModel entity) {
        this.entity = entity;
    }
    public class EntityModel{
        String veiwcount;
        public List<DetailsModel> details;

        public EntityModel(String veiwcount, List<DetailsModel> details) {
            this.veiwcount = veiwcount;
            this.details = details;
        }

        public String getVeiwcount() {
            return veiwcount;
        }

        public void setVeiwcount(String veiwcount) {
            this.veiwcount = veiwcount;
        }

        public List<DetailsModel> getDetails() {
            return details;
        }

        public void setDetails(List<DetailsModel> details) {
            this.details = details;
        }
    }
}
