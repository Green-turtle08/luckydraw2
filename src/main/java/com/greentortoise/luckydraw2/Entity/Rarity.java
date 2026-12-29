package com.greentortoise.luckydraw2.Entity;

import com.fasterxml.jackson.annotation.JsonValue;

public enum Rarity {
    LEGENDARY("Legendary",5),
    EPIC("Epic",15),
    RARE("Rare",30),
    COMMON("Common",50);
    private String label;
    private int weight;
    private Rarity(String label,int weight){
        this.label = label;
        this.weight = weight;
    }
    @JsonValue
    public String getLabel(){return this.label;}
    public int getWeight(){return this.weight;}
}