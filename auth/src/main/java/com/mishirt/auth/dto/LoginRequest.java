package com.mishirt.auth.dto;

public class LoginRequest {

    private String username;
    private String password;

    public LoginRequest() {
    }

    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() { // línea 51 en AuthService
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() { // línea 54 en AuthService
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
