package com.worldplanetesolution.aadarshcabuser.model;

public class StudentDetailsModel {
    private String pick;
    private String location;
    private String timing;


    public StudentDetailsModel(String pick, String location, String timing) {
        this.pick = pick;
        this.location = location;
        this.timing = timing;
    }

    public String getPick() {
        return pick;
    }

    public void setPick(String pick) {
        this.pick = pick;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getTiming() {
        return timing;
    }

    public void setTiming(String timing) {
        this.timing = timing;
    }

}
