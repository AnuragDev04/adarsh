package com.worldplanetesolution.aadarshcabuser.model;

public class DLDetailModel {
    private String appointment_date;
    private String exam_time;
    private String exam_status;
    private String exam_attempts;
    private String application_date;
    private String receipt_no;
    private String receipt_date;
    private String gov_fees;
    private String retest_fee;

    public DLDetailModel(String appointment_date, String exam_time, String exam_status, String exam_attempts, String application_date, String receipt_no, String receipt_date, String gov_fees, String retest_fee) {
        this.appointment_date = appointment_date;
        this.exam_time = exam_time;
        this.exam_status = exam_status;
        this.exam_attempts = exam_attempts;
        this.application_date = application_date;
        this.receipt_no = receipt_no;
        this.receipt_date = receipt_date;
        this.gov_fees = gov_fees;
        this.retest_fee = retest_fee;
    }

    public String getAppointment_date() {
        return appointment_date;
    }

    public void setAppointment_date(String appointment_date) {
        this.appointment_date = appointment_date;
    }

    public String getExam_time() {
        return exam_time;
    }

    public void setExam_time(String exam_time) {
        this.exam_time = exam_time;
    }

    public String getExam_status() {
        return exam_status;
    }

    public void setExam_status(String exam_status) {
        this.exam_status = exam_status;
    }

    public String getExam_attempts() {
        return exam_attempts;
    }

    public void setExam_attempts(String exam_attempts) {
        this.exam_attempts = exam_attempts;
    }

    public String getApplication_date() {
        return application_date;
    }

    public void setApplication_date(String application_date) {
        this.application_date = application_date;
    }

    public String getReceipt_no() {
        return receipt_no;
    }

    public void setReceipt_no(String receipt_no) {
        this.receipt_no = receipt_no;
    }

    public String getReceipt_date() {
        return receipt_date;
    }

    public void setReceipt_date(String receipt_date) {
        this.receipt_date = receipt_date;
    }

    public String getGov_fees() {
        return gov_fees;
    }

    public void setGov_fees(String gov_fees) {
        this.gov_fees = gov_fees;
    }

    public String getRetest_fee() {
        return retest_fee;
    }

    public void setRetest_fee(String retest_fee) {
        this.retest_fee = retest_fee;
    }
}
