package com.project.spring_e_commerce_project.dto;


public class RequestLogin {

    private String email;
    private String password;

    
    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    
    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}