package com.example.demo.dto;

import com.example.demo.entity.User;
import java.io.Serializable;

public class SessionUser implements Serializable {
    private Long id;
    private String email;
    private String nickname;

    public SessionUser() {}

    public SessionUser(Long id, String email, String nickname) {
        this.id = id;
        this.email = email;
        this.nickname = nickname;
    }

    public static SessionUser from(User user) {
        return new SessionUser(user.getId(), user.getEmail(), user.getNickname());
    }

    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getNickname() { return nickname; }
}
