package com.example.TheChaiCorner.Dto;

import lombok.Data;

@Data
public class AuthRequest {
    private String email;
    private String password;
}
