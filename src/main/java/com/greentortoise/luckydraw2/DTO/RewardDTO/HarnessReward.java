package com.greentortoise.luckydraw2.DTO.RewardDTO;

import com.greentortoise.luckydraw2.Entity.Harness;

public class HarnessReward implements Reward {
    private Harness harness;
    public HarnessReward(Harness harness){this.harness = harness;}
    public Harness getHarness(){return this.harness;}
    @Override
    public String getType(){return "harness";}
}
