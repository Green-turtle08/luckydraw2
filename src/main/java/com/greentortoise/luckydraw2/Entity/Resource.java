package com.greentortoise.luckydraw2.Entity;

import lombok.Data;

@Data
public class Resource {
    private int id;
    private int user_id;
    private int tokens;
    private int cash;
    private int parameter;
}
