package com.worldplanetesolution.aadarshcabuser.model;

public class CommonStudentModel {
    private int image;
    private String Title;
    private String info;

    public CommonStudentModel(int image, String title, String info) {
        this.image = image;
        Title = title;
        this.info = info;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }
}
