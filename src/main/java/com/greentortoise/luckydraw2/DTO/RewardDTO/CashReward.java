package com.greentortoise.luckydraw2.DTO.RewardDTO;

public class CashReward implements Reward{
    private int amount;
    public CashReward(int amount){this.amount = amount;}
    public int getAmount(){return this.amount;}
    @Override
    public String getType(){return "cash";}
}
