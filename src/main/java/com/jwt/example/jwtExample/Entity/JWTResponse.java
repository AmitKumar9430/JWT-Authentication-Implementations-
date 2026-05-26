package com.jwt.example.jwtExample.Entity;

//import lombok.*;

import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder

public class JWTResponse {
    private String jwtToken;
    private  String  username;

}
