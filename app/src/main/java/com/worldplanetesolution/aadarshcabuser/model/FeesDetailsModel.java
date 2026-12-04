package com.worldplanetesolution.aadarshcabuser.model;

public class FeesDetailsModel {
    private String collect_date, amount,receipt_no,receipt_id;

    public FeesDetailsModel(String collect_date, String amount,String receipt_no,String receipt_id) {
        this.collect_date = collect_date;
        this.amount = amount;
        this.receipt_no=receipt_no;
        this.receipt_id = receipt_id;
    }

    public String getCollect_date() {
        return collect_date;
    }

    public void setCollect_date(String collect_date) {
        this.collect_date = collect_date;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getReceipt_No() {
        return receipt_no;
    }

    public void setReceipt_No(String receipt_no) {
        this.receipt_no = receipt_no;
    }

    public String getReceipt_no() {
        return receipt_no;
    }

    public void setReceipt_no(String receipt_no) {
        this.receipt_no = receipt_no;
    }

    public String getReceipt_id() {
        return receipt_id;
    }

    public void setReceipt_id(String receipt_id) {
        this.receipt_id = receipt_id;
    }
}
