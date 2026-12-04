package com.worldplanetesolution.aadarshcabuser.model;

public class TrackModel {

    private double lat, log;
    private String address, time, url;

    public TrackModel(double lat, double log, String address, String time, String url) {
        this.lat = lat;
        this.log = log;
        this.address = address;
        this.time = time;
        this.url = url;
    }

    public double getLat() {
        return lat;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public double getLog() {
        return log;
    }

    public void setLog(double log) {
        this.log = log;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }


    @Override
    public String toString() {
        return "TrackModel{" +
                "lat=" + lat +
                ", log=" + log +
                ", address='" + address + '\'' +
                ", time='" + time + '\'' +
                ", url='" + url + '\'' +
                '}';
    }
}
