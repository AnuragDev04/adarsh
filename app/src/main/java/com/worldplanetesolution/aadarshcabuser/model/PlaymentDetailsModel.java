package com.worldplanetesolution.aadarshcabuser.model;

public class PlaymentDetailsModel {

    private String name;
    private String receiptNo;
    private String date;
    private String playment;

    public PlaymentDetailsModel(String name, String receiptNo, String date, String playment) {
        this.name = name;
        this.receiptNo = receiptNo;
        this.date = date;
        this.playment = playment;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getPlayment() {
        return playment;
    }

    public void setPlayment(String playment) {
        this.playment = playment;
    }

    @Override
    public String toString() {
        return "PlaymentDetailsModel{" +
                "name='" + name + '\'' +
                ", receiptNo='" + receiptNo + '\'' +
                ", date='" + date + '\'' +
                ", playment=" + playment +
                '}';
    }
}

