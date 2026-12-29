package com.greentortoise.luckydraw2.Entity;

import lombok.Data;

@Data
public class Characters {
    private int id;
    private String charactername;
    private Rarity rarity;
    private int base_token;
    private int context_limit;
    private float cache_rate;
    private int ram_cost;
    private String multimodal;
    private String skill_plan;
    private String skill_exec;
    private String skill_review;
    private Integer harness_id;
}
