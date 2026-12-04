package com.worldplanetesolution.aadarshcabuser.model;

public class NearestRTOModel {
    private double lat;
    private double lng;
    private String location;

    public NearestRTOModel(double lat, double lng, String location) {
        this.lat = lat;
        this.lng = lng;
        this.location = location;
    }

    public double getLat() {
        return lat;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public double getLng() {
        return lng;
    }

    public void setLng(double lng) {
        this.lng = lng;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }


    @Override
    public String toString() {
        return "NearestRTOModel{" +
                "lat=" + lat +
                ", lng=" + lng +
                ", location='" + location + '\'' +
                '}';
    }
}
