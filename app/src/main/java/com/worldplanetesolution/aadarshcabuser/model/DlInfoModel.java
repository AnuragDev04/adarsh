package com.worldplanetesolution.aadarshcabuser.model;

public class DlInfoModel {
    private String title;
    private String image;
    private String path;
    private String url;
    private String id;


    public DlInfoModel(String title, String image, String url, String id) {
        this.title = title;
        this.image = image;
        this.url = url;
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
