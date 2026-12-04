package com.worldplanetesolution.aadarshcabuser.model;

public class LlDetailsModel {

    private String appointment_date, exam_time, exam_status, exam_attempts, application_date, receipt_no, receipt_date, gov_fees, retest_fee;


    private String registration_no,
            first_name,
            middle_name,
            last_name, rto,
            application_no,
            application_date_,
            learning_lic_no,
            date_issue;

    public LlDetailsModel() {
    }

    public LlDetailsModel(String appointment_date, String exam_time, String exam_status, String exam_attempts, String application_date, String receipt_no, String receipt_date, String gov_fees, String retest_fee) {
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


    public String getRegistration_no() {
        return registration_no;
    }

    public void setRegistration_no(String registration_no) {
        this.registration_no = registration_no;
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getMiddle_name() {
        return middle_name;
    }

    public void setMiddle_name(String middle_name) {
        this.middle_name = middle_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public String getRto() {
        return rto;
    }

    public void setRto(String rto) {
        this.rto = rto;
    }

    public String getApplication_no() {
        return application_no;
    }

    public void setApplication_no(String application_no) {
        this.application_no = application_no;
    }

    public String getApplication_date_() {
        return application_date_;
    }

    public void setApplication_date_(String application_date_) {
        this.application_date_ = application_date_;
    }

    public String getLearning_lic_no() {
        return learning_lic_no;
    }

    public void setLearning_lic_no(String learning_lic_no) {
        this.learning_lic_no = learning_lic_no;
    }

    public String getDate_issue() {
        return date_issue;
    }

    public void setDate_issue(String date_issue) {
        this.date_issue = date_issue;
    }


    @Override
    public String toString() {
        return "LlDetailsModel{" +
                "appointment_date='" + appointment_date + '\'' +
                ", exam_time='" + exam_time + '\'' +
                ", exam_status='" + exam_status + '\'' +
                ", exam_attempts='" + exam_attempts + '\'' +
                ", application_date='" + application_date + '\'' +
                ", receipt_no='" + receipt_no + '\'' +
                ", receipt_date='" + receipt_date + '\'' +
                ", gov_fees='" + gov_fees + '\'' +
                ", retest_fee='" + retest_fee + '\'' +
                ", registration_no='" + registration_no + '\'' +
                ", first_name='" + first_name + '\'' +
                ", middle_name='" + middle_name + '\'' +
                ", last_name='" + last_name + '\'' +
                ", rto='" + rto + '\'' +
                ", application_no='" + application_no + '\'' +
                ", application_date_='" + application_date_ + '\'' +
                ", learning_lic_no='" + learning_lic_no + '\'' +
                ", date_issue='" + date_issue + '\'' +
                '}';
    }
}
