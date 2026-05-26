package com.jwt.example.jwtExample.Entity;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@ToString
@AllArgsConstructor
//@Data
public class User {

    private   String userId;

    private String Name;

    private String Email;
}
