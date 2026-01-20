package com.example.usermanagement.dto;

import java.util.List;

import com.example.usermanagement.entity.OurUsers;

import lombok.Data;

@Data
public class ReqRes {

    // Request fields
	private  int statusCode;
	private String error;
	private String expirationTime;
    private String email;
    private String password;
    private String name;
    private String city;
    private String role;
    private OurUsers ourUsers;
    private List<OurUsers> ourUsersList;

    // Response fields
    private String token;
    private String message;
}
