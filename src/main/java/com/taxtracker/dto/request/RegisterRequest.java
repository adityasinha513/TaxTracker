package com.taxtracker.dto.request;

import lombok.Data;

@Data

public class RegisterRequest {

    private String fullName;
    private String email;
    private String password;
    private String mobile;

    private String houseNo;
    private String street;
    private String city;
    private String state;
    private String pincode;
}