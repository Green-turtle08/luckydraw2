package com.greentortoise.luckydraw2.Entity;

import lombok.Data;

@Data
public class Draw {
    private int id;
    private int user_id;
    private int rareg;
    private int epicg;
    private int legendaryg;
    private boolean upg;
    private String uptarget;
}
