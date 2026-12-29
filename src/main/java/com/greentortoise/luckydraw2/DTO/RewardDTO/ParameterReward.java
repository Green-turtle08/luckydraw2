package com.greentortoise.luckydraw2.DTO.RewardDTO;

public class ParameterReward implements Reward{
    private int amount;
    public ParameterReward(int amount){this.amount = amount;}
    public int getAmount(){return this.amount;}
    @Override
    public String getType(){return "parameter";}
}
