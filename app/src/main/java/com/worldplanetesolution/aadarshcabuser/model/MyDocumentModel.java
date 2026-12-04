package com.worldplanetesolution.aadarshcabuser.model;

public class MyDocumentModel {
    private String profile_image;
    private String signature_image;
    private String aadhar_card;
    private String pan_card;
    private String electric_bill;
    private String residential_proof;

    public String getDocument_id() {
        return document_id;
    }

    public void setDocument_id(String document_id) {
        this.document_id = document_id;
    }

    private String document_id;

    public String getProfile_image() {
        return profile_image;
    }

    public void setProfile_image(String profile_image) {
        this.profile_image = profile_image;
    }

    public String getSignature_image() {
        return signature_image;
    }

    public void setSignature_image(String signature_image) {
        this.signature_image = signature_image;
    }

    public String getAadhar_card() {
        return aadhar_card;
    }

    public void setAadhar_card(String aadhar_card) {
        this.aadhar_card = aadhar_card;
    }

    public String getPan_card() {
        return pan_card;
    }

    public void setPan_card(String pan_card) {
        this.pan_card = pan_card;
    }

    public String getElectric_bill() {
        return electric_bill;
    }

    public void setElectric_bill(String electric_bill) {
        this.electric_bill = electric_bill;
    }

    public String getResidential_proof() {
        return residential_proof;
    }

    public void setResidential_proof(String residential_proof) {
        this.residential_proof = residential_proof;
    }
}
