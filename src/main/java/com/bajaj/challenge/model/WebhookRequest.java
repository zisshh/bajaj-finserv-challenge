package com.bajaj.challenge.model;

/**
 * Request payload for generating webhook
 * Contains user registration details required by the API
 */
public class WebhookRequest {

    private String name;
    private String regNo;
    private String email;

    // default constructor needed for JSON serialization
    public WebhookRequest() {
    }

    public WebhookRequest(String name, String regNo, String email) {
        this.name = name;
        this.regNo = regNo;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegNo() {
        return regNo;
    }

    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

