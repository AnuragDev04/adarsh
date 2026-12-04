package com.worldplanetesolution.aadarshcabuser.tracking;

public class Common {
    public static final String baseURL = "https://maps.googleapis.com";

    public static IGoogleAPI getIGoogleAPI() {
        return RetrofitClient.getRetrofit(baseURL).create(IGoogleAPI.class);
    }
}
