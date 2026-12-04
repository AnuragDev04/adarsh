package com.worldplanetesolution.aadarshcabuser.model;

public class AuthModel {
    String status, responsemessage;
    int statuscode;
    public Entity entity;

    public AuthModel(String status, String responsemessage, int statuscode, Entity entity) {
        this.status = status;
        this.responsemessage = responsemessage;
        this.statuscode = statuscode;
        this.entity = entity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getResponsemessage() {
        return responsemessage;
    }

    public void setResponsemessage(String responsemessage) {
        this.responsemessage = responsemessage;
    }

    public int getStatuscode() {
        return statuscode;
    }

    public void setStatuscode(int statuscode) {
        this.statuscode = statuscode;
    }

    public Entity getEntity() {
        return entity;
    }

    public void setEntity(Entity entity) {
        this.entity = entity;
    }
    public class Entity{
        String tocken, authenticationkey;

        public Entity(String tocken, String authenticationkey) {
            this.tocken = tocken;
            this.authenticationkey = authenticationkey;
        }

        public String getTocken() {
            return tocken;
        }

        public void setTocken(String tocken) {
            this.tocken = tocken;
        }

        public String getAuthenticationkey() {
            return authenticationkey;
        }

        public void setAuthenticationkey(String authenticationkey) {
            this.authenticationkey = authenticationkey;
        }
    }
}
