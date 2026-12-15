package com.project.spring_e_commerce_project.dto;

public class ResponseLogin {

    private String message;
    private Boolean success;
    private String token;

    public ResponseLogin(String message, Boolean success, String token) {
        this.message = message;
        this.success = success;
        this.token = token;
    }

    public String getMessage() {
        return message;
    }

    public Boolean getSuccess() {
        return success;
    }

    public String getToken() {
        return token;
    }
}