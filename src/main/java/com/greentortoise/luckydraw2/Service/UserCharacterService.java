package com.greentortoise.luckydraw2.Service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.greentortoise.luckydraw2.Repository.UserCharacterMapper;
import com.greentortoise.luckydraw2.others.BusinessException;

import lombok.extern.slf4j.Slf4j;
@Slf4j
@Service
public class UserCharacterService {
    private final UserCharacterMapper mapper;
    public UserCharacterService(UserCharacterMapper mapper){
        this.mapper = mapper;
    }

    @Transactional
    public boolean gainCharacter(int user_id,int character_id){
        if(mapper.hasCharacter(user_id, character_id) > 0){
            log.warn("Try to gain character repeatedly");
            return false;
        }
        if(mapper.gainCharacter(user_id, character_id)>0){
            log.info(user_id+" has obtain "+character_id);
            return true;
        }else{
            log.error("Fail to gain character");
            throw new BusinessException("SC_INTERNAL_SERVER_ERROR", "Fail to gain character");
        }
    }

    @Transactional
    public int getCharacterLevel(int user_id,int character_id){
        if(mapper.hasCharacter(user_id, character_id)==0){
            log.warn("Unavailable character");
            return -1;
        }
        return mapper.getCharacterLevel(user_id, character_id);
    }

    @Transactional 
    public boolean levelUp(int user_id,int character_id){
        if(mapper.hasCharacter(user_id, character_id)==0){
            log.warn("Unavailable character");
            return false;
        }
        if(mapper.getCharacterLevel(user_id, character_id)>=3){
            log.warn("Character level is max");
            return false;
        }
        if(mapper.levelUp(user_id, character_id, mapper.getCharacterLevel(user_id, character_id)+1)>0){
            log.info(user_id+" has leveled up the "+character_id+" to " + mapper.getCharacterLevel(user_id, character_id));
            return true;
        }else{
            log.error("Fail to level up");
            throw new BusinessException("SC_INTERNAL_SERVER_ERROR", "Fail to level up");
        }
    }

    //before gaining harness, do ensure the relative character is existance
    @Transactional 
    public boolean gainHarness(int user_id,int character_id){
        if(mapper.hasCharacter(user_id, character_id)==0){
            log.warn("Could not find the character");
            throw new BusinessException("WRONG_OPERATIONS", "Could nor find the character while gaining harness");
        }
        if(mapper.hasHarness(user_id, character_id)){
            log.warn("User has gotten harness");
            throw new BusinessException("REPEATED_OPERATIONS", "User has gotten harness");
        }
        if(mapper.gainHarness(user_id, character_id)>0){
            log.info(user_id+" has gotten a harness");
            return true;
        }else{
            log.error("Fail to gain harness");
            throw new BusinessException("SC_INTERNAL_SERVER", "Fail to gain harness");
        }
    }

    @Transactional
    public boolean putOnHarness(int user_id,int character_id){
        if(mapper.hasCharacter(user_id, character_id)==0){
            log.warn("Could not find the character");
            throw new BusinessException("WRONG_OPERATIONS", "Could nor find the character while putting on harness");
        }
        if(!mapper.hasHarness(user_id, character_id)){
            log.warn("user have no harness");
            return false;
        }
        if(mapper.equipHarness(user_id, character_id)){
            log.warn("User has equipped the harness");
            throw new BusinessException("WRONG_OPERATION", "User has equipped the harness");
        }
        if(mapper.putOnHarness(user_id, character_id)>0){
            log.info(user_id+" put on the harness");
            return true;
        }else{
            log.error("Fail to put on the harness");
            throw new BusinessException("SC_INTERNAL_SERVER_ERROR", "Fail to put on the harness");
        }
    }

    @Transactional
    public boolean takeOffHarness(int user_id,int character_id){
        if(mapper.hasCharacter(user_id, character_id)==0){
            log.warn("Could not find the character");
            throw new BusinessException("WRONG_OPERATIONS", "Could nor find the character while taking off harness");
        }
        if(!mapper.hasHarness(user_id, character_id)){
            log.warn("? What is the mean you wanna take off the harness without own it?");
            return false;
        }
        if(!mapper.equipHarness(user_id, character_id)){
            log.warn("User has unequipped the harness");
            throw new BusinessException("WRONG_OPERATION", "User has unequipped the harness");
        }
        if(mapper.takeOffHarness(user_id, character_id)>0){
            log.info(user_id+" toke off the harness");
            return true;
        }else{
            log.error("Fail to take off the harness");
            throw new BusinessException("SC_INTERNAL_SERVER_ERROR", "Fail to take off the harness");
        }
    }

    @Transactional
    public boolean hasHarness(int user_id,int character_id){
        if(mapper.hasCharacter(user_id, character_id)==0){
            log.warn("Could not find the character");
            throw new BusinessException("WRONG_OPERATIONS", "Could nor find the character while taking off harness");
        }
        return mapper.hasHarness(user_id, character_id);
    }

    @Transactional 
    public boolean equipHarness(int user_id,int character_id){
        if(mapper.hasCharacter(user_id, character_id)==0){
            log.warn("Could not find the character");
            throw new BusinessException("WRONG_OPERATIONS", "Could nor find the character while taking off harness");
        }
        return mapper.equipHarness(user_id, character_id);
    }

    @Transactional
    public boolean hasCharacter(int user_id,int character_id){
        if(mapper.hasCharacter(user_id, character_id)>0){
            return true;
        }
        return false;
    }

    @Transactional
    public void chkOwnHarness(int user_id,int character_id){
        mapper.chkOwnHarness(user_id, character_id);
    }
}
