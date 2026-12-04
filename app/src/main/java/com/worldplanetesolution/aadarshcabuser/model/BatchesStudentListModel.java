package com.worldplanetesolution.aadarshcabuser.model;

public class BatchesStudentListModel {

    private String user_id;
    private String student_name;
    private String student_image;
    private String pick_location;
    private String mobile_no;
    private String viewcourseName;
    private String viewcourseDay;
    private String viewattendedClass;
    private String viewbal_amt;
    private String vehical_id;
    private String lat;
    private String longs;
    private double distance = 0.0;




    public BatchesStudentListModel(String user_id, String student_name, String student_image, String pick_location, String mobile_no, String viewcourseName, String viewcourseDay,
                                   String viewattendedClass, String  viewbal_amt,String vehical_id,String lat, String longs,double distance ) {
        this.user_id = user_id;
        this.student_name = student_name;
        this.student_image = student_image;
        this.pick_location = pick_location;
        this.mobile_no = mobile_no;
        this.viewcourseName=viewcourseName;
        this.viewcourseDay=viewcourseDay;
        this.viewattendedClass=viewattendedClass;
        this.viewbal_amt=viewbal_amt;
        this.vehical_id = vehical_id;
        this.lat = lat;
        this.longs = longs;
        this.distance = distance;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public String getVehical_id() {
        return vehical_id;
    }

    public void setVehical_id(String vehical_id) {
        this.vehical_id = vehical_id;
    }

    public String getViewcourseName() {
        return viewcourseName;
    }

    public void setViewcourseName(String viewcourseName) {
        this.viewcourseName = viewcourseName;
    }

    public String getViewcourseDay() {
        return viewcourseDay;
    }

    public void setViewcourseDay(String viewcourseDay) {
        this.viewcourseDay = viewcourseDay;
    }

    public String getViewattendedClass() {
        return viewattendedClass;
    }

    public void setViewattendedClass(String viewattendedClass) {
        this.viewattendedClass = viewattendedClass;
    }

    public String getViewbal_amt() {
        return viewbal_amt;
    }

    public void setViewbal_amt(String viewbal_amt) {
        this.viewbal_amt = viewbal_amt;
    }


    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getStudent_name() {
        return student_name;
    }

    public void setStudent_name(String student_name) {
        this.student_name = student_name;
    }

    public String getStudent_image() {
        return student_image;
    }

    public void setStudent_image(String student_image) {
        this.student_image = student_image;
    }

    public String getPick_location() {
        return pick_location;
    }

    public void setPick_location(String pick_location) {
        this.pick_location = pick_location;
    }

    public String getMobile_no() {
        return mobile_no;
    }

    public void setMobile_no(String mobile_no) {
        this.mobile_no = mobile_no;
    }

    public String getLat() {
        return lat;
    }

    public void setLat(String lat) {
        this.lat = lat;
    }

    public String getLongs() {
        return longs;
    }

    public void setLongs(String longs) {
        this.longs = longs;
    }
}
