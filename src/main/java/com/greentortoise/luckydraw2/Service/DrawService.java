package com.greentortoise.luckydraw2.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.greentortoise.luckydraw2.DTO.RewardDTO.CashReward;
import com.greentortoise.luckydraw2.DTO.RewardDTO.HarnessReward;
import com.greentortoise.luckydraw2.DTO.RewardDTO.ParameterReward;
import com.greentortoise.luckydraw2.DTO.RewardDTO.Reward;
import com.greentortoise.luckydraw2.DTO.RewardDTO.TokenReward;
import com.greentortoise.luckydraw2.Entity.Draw;
import com.greentortoise.luckydraw2.Entity.Harness;
import com.greentortoise.luckydraw2.Entity.Rarity;
import com.greentortoise.luckydraw2.Entity.Resource;
import com.greentortoise.luckydraw2.Entity.User;
import com.greentortoise.luckydraw2.Repository.CharacterMapper;
import com.greentortoise.luckydraw2.Repository.DrawMapper;
import com.greentortoise.luckydraw2.Repository.LoginMapper;
import com.greentortoise.luckydraw2.Repository.ResourceMapper;
import com.greentortoise.luckydraw2.Repository.UserCharacterMapper;
import com.greentortoise.luckydraw2.others.BusinessException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class DrawService {
    private final LoginMapper loginmapper;
    private final DrawMapper drawmapper;
    private final ResourceMapper resourcemapper;
    private final CharacterMapper charactermapper;
    private final UserCharacterMapper usercharactermapper;
    public DrawService(LoginMapper loginmapper,DrawMapper drawmapper,
        ResourceMapper resourcemapper,CharacterMapper charactermapper,
        UserCharacterMapper usercharactermapper){
        this.loginmapper = loginmapper;
        this.drawmapper = drawmapper;
        this.resourcemapper = resourcemapper;
        this.charactermapper = charactermapper;
        this.usercharactermapper = usercharactermapper;
    }

    private Map<Rarity,List<Reward>> initialPool(int user_id){
        Map<Rarity,List<Reward>> pool = new HashMap<>();
        List<Integer> availableharnessesid = drawmapper.getAvailableHarnesses(user_id);
        // basic resource
        List<Reward> commonlist = new ArrayList<>();
        List<Reward> rarelist = new ArrayList<>();
        List<Reward> epiclist = new ArrayList<>();
        List<Reward> legengdarylist = new ArrayList<>();
        //common
        commonlist.add(new ParameterReward(2));
        commonlist.add(new CashReward(8));
        commonlist.add(new TokenReward(10));
        
        //rare
        rarelist.add(new ParameterReward(8));
        rarelist.add(new CashReward(32));
        rarelist.add(new TokenReward(40));
        
        //epic
        epiclist.add(new ParameterReward(32));
        epiclist.add(new CashReward(64));
        epiclist.add(new TokenReward(160));

        //legendart
        legengdarylist.add(new CashReward(128));

        //extra reward
        for(int i : availableharnessesid){
            Harness harness = charactermapper.findHarness(i);
            Rarity rarity = harness.getRarity();
            if(rarity == Rarity.EPIC){
                epiclist.add(new HarnessReward(harness));
            }else if(rarity == Rarity.LEGENDARY){
                legengdarylist.add(new HarnessReward(harness));
            }else{
                log.warn("Are there any other rarities in harness?");
                throw new BusinessException("SC_INTERNAL_SERVER_ERROR", "Are there any other rarities in harness?");
            }
        }

        //pool initailize
        pool.put(Rarity.COMMON,commonlist);
        pool.put(Rarity.RARE,rarelist);
        pool.put(Rarity.EPIC,epiclist);
        pool.put(Rarity.LEGENDARY,legengdarylist);
        return pool;
    }

    private Rarity rarityDraw(){
        int total = 0;
        for(Rarity ra : Rarity.values()){
            total += ra.getWeight();
        }
        int r = ThreadLocalRandom.current().nextInt(total);
        int cumulative = 0;
        for(Rarity ra : Rarity.values()){
            cumulative += ra.getWeight();
            if( r < cumulative){
                return ra;
            }
        }
        log.error("It seems that something error in the rarity draw");
        return Rarity.COMMON;
    }

    private List<Reward> drawOnce(String username){
        //data initialize
        User user = loginmapper.findUserByName(username);
        if(user == null){
            log.error("user are unauthorized");
            throw new BusinessException("SC_UNAUTHORIZED", "user are unauthorized");
        }
        Resource resource = resourcemapper.getResource(user.getId());
        Draw draw  = drawmapper.getDraw(user.getId());
        Map<Rarity,List<Reward>> pool = initialPool(user.getId());
        List<Reward> finalreward = new ArrayList<>();
        Harness uptarget = null;
        if(draw.getUptarget() != null && !draw.getUptarget().isBlank()){
            uptarget = charactermapper.findHarnessByName(draw.getUptarget());
        }

        //drawing
        if(resource.getTokens() >= 160){
            resource.setTokens(resource.getTokens()-160);
            if(resourcemapper.updateResource(resource)==0){
                log.error("Fail to update resource/draw");
                throw new BusinessException("SC_INTERNAL_SERVER_ERROR", "Fail to update resource/draw");
            }
            Rarity rarityr = rarityDraw();

            //Guarantee
            draw.setRareg(draw.getRareg()+1);
            draw.setEpicg(draw.getEpicg()+1);
            draw.setLegendaryg(draw.getLegendaryg()+1);
            if(draw.getLegendaryg() >= 50){
                rarityr = Rarity.LEGENDARY;
                draw.setLegendaryg(0);
            }else if(draw.getEpicg() >= 10){
                rarityr = Rarity.EPIC;
                draw.setEpicg(0);
            }else if(draw.getRareg() >= 5){
                rarityr = Rarity.RARE;
                draw.setRareg(0);
            }

            //basic draw 
            if(rarityr == Rarity.COMMON){
                int rewardr = ThreadLocalRandom.current().nextInt(pool.get(Rarity.COMMON).size());
                finalreward.add(pool.get(Rarity.COMMON).get(rewardr));
            }else if(rarityr == Rarity.RARE){
                draw.setRareg(0);
                int rewardr = ThreadLocalRandom.current().nextInt(pool.get(Rarity.RARE).size());
                finalreward.add(pool.get(Rarity.RARE).get(rewardr));
            }else if(rarityr == Rarity.EPIC){
                draw.setEpicg(0);
                int rewardr = ThreadLocalRandom.current().nextInt(pool.get(Rarity.EPIC).size());
                finalreward.add(pool.get(Rarity.EPIC).get(rewardr));
            }else if(rarityr == Rarity.LEGENDARY){
                //up mechanism    
                draw.setLegendaryg(0);
                if(uptarget != null){
                    if(draw.isUpg()){
                        finalreward.add(new HarnessReward(uptarget));
                        draw.setUpg(false);
                    }else{
                        int rewardr = ThreadLocalRandom.current().nextInt(pool.get(Rarity.LEGENDARY).size());
                        finalreward.add(pool.get(Rarity.LEGENDARY).get(rewardr));
                        draw.setUpg(true);
                    }
                }else{
                    int rewardr = ThreadLocalRandom.current().nextInt(pool.get(Rarity.LEGENDARY).size());
                    finalreward.add(pool.get(Rarity.LEGENDARY).get(rewardr));
                }
            }else{
                log.error("Rarity random is out of control");
                throw new BusinessException("SC_INTERNAL_SERVER_ERROR", "Rarity random is out of control");
            }

            //replace repeated harness
            if(finalreward.get(0) instanceof HarnessReward harness 
            && usercharactermapper.hasHarnessById(user.getId(), harness.getHarness().getId()) > 0){
                if(harness.getHarness().getRarity() == Rarity.EPIC){
                    finalreward.add(new TokenReward(320));
                }else if(harness.getHarness().getRarity() == Rarity.LEGENDARY){
                    finalreward.add(new TokenReward(800));
                }else{
                    log.error("Could not replace the reward");
                    throw new BusinessException("SC_INTERNAL_SERVER_ERROR", "Could not replace the reward");
                }
            }

            //settlement
            //Do remember, updating the same harness condition while user gain a new character
            Reward finalfinalreward = finalreward.get(finalreward.size()-1);
            if(finalfinalreward instanceof HarnessReward harness){
                if(usercharactermapper.gainHarnessById(user.getId(),harness.getHarness().getId())>0){
                    log.info(user.getUsername()+" has gotten "+harness.getHarness().getHarnessname());
                }else{
                    log.error(user.getUsername()+" fail to get "+harness.getHarness().getHarnessname());
                    throw new BusinessException("SC_INTERNAL_ERROR", "fail to gain reward of harness");
                }
            }else if(finalfinalreward instanceof TokenReward token){
                resource.setTokens(resource.getTokens()+token.getAmount());
                if(resourcemapper.updateResource(resource)>0){
                    log.info(user.getUsername()+" has gotten "+token.getAmount()+"M tokens");
                }else{
                    log.error(user.getUsername()+" fail to get "+token.getAmount()+"M tokens");
                    throw new BusinessException("SC_INTERNAL_ERROR", "fail to gain reward of tokens");
                }
            }else if(finalfinalreward instanceof CashReward cash){
                resource.setCash(resource.getCash()+cash.getAmount());
                if(resourcemapper.updateResource(resource)>0){
                    log.info(user.getUsername()+" has gotten "+cash.getAmount()+" dollars");
                }else{
                    log.error(user.getUsername()+" fail to get "+cash.getAmount()+" dollars");
                    throw new BusinessException("SC_INTERNAL_ERROR", "fail to gain reward of dollars");
                }
            }else if(finalfinalreward instanceof ParameterReward parameter){
                resource.setParameter(resource.getParameter()+parameter.getAmount());
                if(resourcemapper.updateResource(resource)>0){
                    log.info(user.getUsername()+" has gotten "+parameter.getAmount()+"B Parameter");
                }else{
                    log.error(user.getUsername()+" fail to get "+parameter.getAmount()+"B Parameter");
                    throw new BusinessException("SC_INTERNAL_ERROR", "fail to gain reward of parameter");
                }
            }

            drawmapper.updateAllData(draw);
            return finalreward;
        }else{
            log.warn(user.getId()+" has no enough token to draw");
            throw new BusinessException("NO_RESOURCE","has no enough token to draw");
        }
    }

    private List<List<Reward>> drawTenth(String username){
        //data initialize
        User user = loginmapper.findUserByName(username);
        if(user == null){
            log.error("user are unauthorized");
            throw new BusinessException("SC_UNAUTHORIZED", "user are unauthorized");
        }
        Resource resource = resourcemapper.getResource(user.getId());
        Draw draw  = drawmapper.getDraw(user.getId());
        Map<Rarity,List<Reward>> pool = initialPool(user.getId());
        List<List<Reward>> finalrewards = new ArrayList<>();
        Set<Harness> repeatedHarness = new HashSet<>();
        Harness uptarget = null;
        if(draw.getUptarget() != null && !draw.getUptarget().isBlank()){
            uptarget = charactermapper.findHarnessByName(draw.getUptarget());
        }

        //drawing
        if(resource.getTokens() >= 1600){
            resource.setTokens(resource.getTokens()-1600);
            if(resourcemapper.updateResource(resource)==0){
                log.error("Fail to update resource/draw");
                throw new BusinessException("SC_INTERNAL_SERVER_ERROR", "Fail to update resource/draw");
            }
            
            for(int i = 0 ; i < 10 ; i++){
                Rarity rarityr = rarityDraw();
                List<Reward> finalreward = new ArrayList<>();
                //Guarantee
                draw.setRareg(draw.getRareg()+1);
                draw.setEpicg(draw.getEpicg()+1);
                draw.setLegendaryg(draw.getLegendaryg()+1);
                if(draw.getLegendaryg() >= 50){
                    rarityr = Rarity.LEGENDARY;
                    draw.setLegendaryg(0);
                }else if(draw.getEpicg() >= 10){
                    rarityr = Rarity.EPIC;
                    draw.setEpicg(0);
                }else if(draw.getRareg() >= 5){
                    rarityr = Rarity.RARE;
                    draw.setRareg(0);
                }

                //basic draw 
                if(rarityr == Rarity.COMMON){
                    int rewardr = ThreadLocalRandom.current().nextInt(pool.get(Rarity.COMMON).size());
                    finalreward.add(pool.get(Rarity.COMMON).get(rewardr));
                }else if(rarityr == Rarity.RARE){
                    draw.setRareg(0);
                    int rewardr = ThreadLocalRandom.current().nextInt(pool.get(Rarity.RARE).size());
                    finalreward.add(pool.get(Rarity.RARE).get(rewardr));
                }else if(rarityr == Rarity.EPIC){
                    draw.setEpicg(0);
                    int rewardr = ThreadLocalRandom.current().nextInt(pool.get(Rarity.EPIC).size());
                    finalreward.add(pool.get(Rarity.EPIC).get(rewardr));
                }else if(rarityr == Rarity.LEGENDARY){
                    //up mechanism 
                    draw.setLegendaryg(0);   
                    if(uptarget != null){
                        if(draw.isUpg()){
                            finalreward.add(new HarnessReward(uptarget));
                            draw.setUpg(false);
                        }else{
                            int rewardr = ThreadLocalRandom.current().nextInt(pool.get(Rarity.LEGENDARY).size());
                            finalreward.add(pool.get(Rarity.LEGENDARY).get(rewardr));
                            draw.setUpg(true);
                        }
                    }else{
                        int rewardr = ThreadLocalRandom.current().nextInt(pool.get(Rarity.LEGENDARY).size());
                        finalreward.add(pool.get(Rarity.LEGENDARY).get(rewardr));
                    }
                }else{
                    log.error("Rarity random is out of control");
                    throw new BusinessException("SC_INTERNAL_SERVER_ERROR", "Rarity random is out of control");
                }

                //replace repeated harness
                if(finalreward.get(0) instanceof HarnessReward harness 
                && (usercharactermapper.hasHarnessById(user.getId(), harness.getHarness().getId()) > 0
                || repeatedHarness.contains(harness.getHarness()))){
                    if(harness.getHarness().getRarity() == Rarity.EPIC){
                        finalreward.add(new TokenReward(320));
                    }else if(harness.getHarness().getRarity() == Rarity.LEGENDARY){
                        finalreward.add(new TokenReward(800));
                    }else{
                        log.error("Could not replace the reward");
                        throw new BusinessException("SC_INTERNAL_SERVER_ERROR", "Could not replace the reward");
                    }
                }

                //extra roles
                if(finalreward.get(0) instanceof HarnessReward harness){
                    repeatedHarness.add(harness.getHarness());
                }

                //settlement
                Reward finalfinalreward = finalreward.get(finalreward.size()-1);
                if(finalfinalreward instanceof HarnessReward harness){
                    if(usercharactermapper.gainHarnessById(user.getId(),harness.getHarness().getId())>0){
                        log.info(user.getUsername()+" has gotten "+harness.getHarness().getHarnessname());
                    }else{
                        log.error(user.getUsername()+" fail to get "+harness.getHarness().getHarnessname());
                        throw new BusinessException("SC_INTERNAL_ERROR", "fail to gain reward of harness");
                    }
                }else if(finalfinalreward instanceof TokenReward token){
                    resource.setTokens(resource.getTokens()+token.getAmount());

                }else if(finalfinalreward instanceof CashReward cash){
                    resource.setCash(resource.getCash()+cash.getAmount());

                }else if(finalfinalreward instanceof ParameterReward parameter){
                    resource.setParameter(resource.getParameter()+parameter.getAmount());

                }

                finalrewards.add(finalreward);
            }
            resourcemapper.updateResource(resource);
            drawmapper.updateAllData(draw);
            return finalrewards;
        }else{
            log.warn(user.getId()+" has no enough token to draw");
            throw new BusinessException("NO_RESOURCE","has no enough token to draw");
        }
    }

    @Transactional
    public List<Reward> startDrawOnce(String username){
        return drawOnce(username);
    }

    @Transactional 
    public List<List<Reward>> startDrawTenth(String username){
        return drawTenth(username);
    }

    @Transactional
    public int getEpicGuarantee(String username){
        User user = loginmapper.findUserByName(username);
        if(user == null){
            log.error("Could not find the user/draw");
            throw new BusinessException("SC_INTERNAL_SERVER_ERROR", "Could not find the user/draw");
        }
        return drawmapper.getDraw(user.getId()).getEpicg();
    }

    @Transactional
    public int getLegendaryGuarentee(String username){
        User user = loginmapper.findUserByName(username);
        if(user == null){
            log.error("Could not find the user/draw");
            throw new BusinessException("SC_INTERNAL_SERVER_ERROR", "Could not find the user/draw");
        }
        return drawmapper.getDraw(user.getId()).getLegendaryg();
    }
}