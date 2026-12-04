package com.worldplanetesolution.aadarshcabuser.model;

public class GetClasses {

    private String id;
    private String date;
    private String distance;
    private String instructor;

    public GetClasses(String id, String date, String distance, String instructor) {
        this.id = id;
        this.date = date;
        this.distance = distance;
        this.instructor = instructor;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDistance() {
        return distance;
    }

    public void setDistance(String distance) {
        this.distance = distance;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }
}
