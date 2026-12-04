package com.worldplanetesolution.aadarshcabuser.model;

public class BatchesModel {
    public BatchesModel(String batch_name, String batch_time_from, String batch_time_to, String id,String vehical_id) {
        this.batch_name = batch_name;
        this.batch_time_from = batch_time_from;
        this.batch_time_to = batch_time_to;
        this.id = id;
        this.vehical_id = vehical_id;
    }

    private String batch_name;
    private String batch_time_from;
    private String batch_time_to;
    private String id;
    private String vehical_id;

    public String getVehical_id() {
        return vehical_id;
    }

    public void setVehical_id(String vehical_id) {
        this.vehical_id = vehical_id;
    }

    public String getBatch_name() {
        return batch_name;
    }

    public void setBatch_name(String batch_name) {
        this.batch_name = batch_name;
    }

    public String getBatch_time_from() {
        return batch_time_from;
    }

    public void setBatch_time_from(String batch_time_from) {
        this.batch_time_from = batch_time_from;
    }

    public String getBatch_time_to() {
        return batch_time_to;
    }

    public void setBatch_time_to(String batch_time_to) {
        this.batch_time_to = batch_time_to;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }









}
