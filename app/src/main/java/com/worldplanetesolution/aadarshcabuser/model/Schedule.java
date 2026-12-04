package com.worldplanetesolution.aadarshcabuser.model;

public class Schedule {

    private int no_of_classess;
    private String attendence_days;
    private String todays_date;

    public Schedule(int no_of_classess, String attendence_days, String todays_date) {
        this.no_of_classess = no_of_classess;
        this.attendence_days = attendence_days;
        this.todays_date = todays_date;
    }

    public int getNo_of_classess() {
        return no_of_classess;
    }

    public void setNo_of_classess(int no_of_classess) {
        this.no_of_classess = no_of_classess;
    }

    public String getAttendence_days() {
        return attendence_days;
    }

    public void setAttendence_days(String attendence_days) {
        this.attendence_days = attendence_days;
    }

    public String getTodays_date() {
        return todays_date;
    }

    public void setTodays_date(String todays_date) {
        this.todays_date = todays_date;
    }





}
