package com.greentortoise.luckydraw2.Entity;

import lombok.Data;

@Data
public class UserCharacter {
    private int id;
    private int user_id;
    private int character_id;
    private int character_level;
    private boolean has_harness;
    private boolean equip_harness;
}
