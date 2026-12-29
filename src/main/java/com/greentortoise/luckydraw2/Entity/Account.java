package com.greentortoise.luckydraw2.Entity;

import lombok.Data;

@Data
public class Account {
    private int id;
    private int user_id;
    private boolean frozen;
    private String role;
}
