package com.thuchanh2.model;

import lombok.*;

import java.util.Set;
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class User {
    private Long id;
    private String username;
    private String password;
    private Set<Role> roles;
    public User(Long id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

}