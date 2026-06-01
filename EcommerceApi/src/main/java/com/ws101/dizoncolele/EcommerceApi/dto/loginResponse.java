package com.ws101.dizoncolele.EcommerceApi.dto;

public class loginResponse {

    private String token;

    public loginResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}