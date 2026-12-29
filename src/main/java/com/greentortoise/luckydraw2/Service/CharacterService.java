package com.greentortoise.luckydraw2.Service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.greentortoise.luckydraw2.Entity.Characters;
import com.greentortoise.luckydraw2.Entity.Harness;
import com.greentortoise.luckydraw2.Repository.CharacterMapper;
import com.greentortoise.luckydraw2.others.BusinessException;

import lombok.extern.slf4j.Slf4j;
@Slf4j
@Service
public class CharacterService {
    private final CharacterMapper mapper;
    public CharacterService(CharacterMapper mapper){
        this.mapper = mapper;
    }

    @Transactional
    public Characters findAI(String charactername){
        if(charactername == null){
            log.error("Character name is null");
            throw new BusinessException("NO_ENTITY", "Character is null");
        }
        Characters character = mapper.findAI(charactername);
        if(character!=null){
            return character;
        }else{
            log.warn("Could not find the character");
            return null;
        }
    }

    @Transactional
    public Harness findHarness(Integer harness_id){
        Harness harness = null;
        if(harness_id!=null){
            harness = mapper.findHarness(harness_id);
        }
        return (harness!=null)?harness:null;
    }
}
