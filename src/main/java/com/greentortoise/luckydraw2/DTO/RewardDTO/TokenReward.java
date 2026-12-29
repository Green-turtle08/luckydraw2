package com.greentortoise.luckydraw2.DTO.RewardDTO;

public class TokenReward implements Reward {
    private int amount;
    public TokenReward(int amount){this.amount = amount;}
    public int getAmount(){return amount;}
    @Override
    public String getType(){return "token";}
}
