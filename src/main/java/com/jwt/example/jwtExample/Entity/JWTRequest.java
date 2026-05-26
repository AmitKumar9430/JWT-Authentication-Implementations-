package com.jwt.example.jwtExample.Entity;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@NoArgsConstructor

public class JWTRequest {

    private String email;

    private String password;
}
