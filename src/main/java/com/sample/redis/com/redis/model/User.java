package com.sample.redis.com.redis.model;

import lombok.*;

import java.io.Serializable;


@Setter
@Getter
@AllArgsConstructor
@ToString
@NoArgsConstructor
public class User implements Serializable {

    private String userId;
    private String name;
    private String phone;
    private String email;

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }
}
