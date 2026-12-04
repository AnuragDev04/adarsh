package com.worldplanetesolution.aadarshcabuser.model;

import java.io.Serializable;

public class ListModel implements Serializable {
    String user_id, student_name, pickup, lat, longs, address, student_image, pick_location, mobile_no, bal_amt,
    course_name, course_day, attended_classes, batch_name, batch_time_from, batch_time_to, id, instructor_id, branch_name,
            batch_time, batch_id, vehical_id, batch_timing;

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

    public String getPickup() {
        return pickup;
    }

    public void setPickup(String pickup) {
        this.pickup = pickup;
    }

    public String getLat() {
        return lat;
    }

    public void setLat(String lat) {
        this.lat = lat;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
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

    public String getBal_amt() {
        return bal_amt;
    }

    public void setBal_amt(String bal_amt) {
        this.bal_amt = bal_amt;
    }

    public String getCourse_name() {
        return course_name;
    }

    public void setCourse_name(String course_name) {
        this.course_name = course_name;
    }

    public String getCourse_day() {
        return course_day;
    }

    public void setCourse_day(String course_day) {
        this.course_day = course_day;
    }

    public String getAttended_classes() {
        return attended_classes;
    }

    public void setAttended_classes(String attended_classes) {
        this.attended_classes = attended_classes;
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

    public String getLongs() {
        return longs;
    }

    public void setLongs(String longs) {
        this.longs = longs;
    }

    public String getInstructor_id() {
        return instructor_id;
    }

    public void setInstructor_id(String instructor_id) {
        this.instructor_id = instructor_id;
    }

    public String getBranch_name() {
        return branch_name;
    }

    public void setBranch_name(String branch_name) {
        this.branch_name = branch_name;
    }

    public String getBatch_time() {
        return batch_time;
    }

    public void setBatch_time(String batch_time) {
        this.batch_time = batch_time;
    }

    public String getBatch_id() {
        return batch_id;
    }

    public void setBatch_id(String batch_id) {
        this.batch_id = batch_id;
    }

    public String getVehical_id() {
        return vehical_id;
    }

    public void setVehical_id(String vehical_id) {
        this.vehical_id = vehical_id;
    }

    public String getBatch_timing() {
        return batch_timing;
    }

    public void setBatch_timing(String batch_timing) {
        this.batch_timing = batch_timing;
    }
}
