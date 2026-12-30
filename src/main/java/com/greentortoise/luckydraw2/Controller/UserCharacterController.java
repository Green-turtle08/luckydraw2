package com.greentortoise.luckydraw2.Controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.greentortoise.luckydraw2.DTO.ResultDTO;
import com.greentortoise.luckydraw2.DTO.UserCharacterDTO;
import com.greentortoise.luckydraw2.Entity.Characters;
import com.greentortoise.luckydraw2.Entity.User;
import com.greentortoise.luckydraw2.Repository.CharacterMapper;
import com.greentortoise.luckydraw2.Repository.LoginMapper;
import com.greentortoise.luckydraw2.Service.UserCharacterService;
import com.greentortoise.luckydraw2.others.BusinessException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/usercharacter")
public class UserCharacterController {
    private final UserCharacterService service;
    private final LoginMapper loginmapper;
    private final CharacterMapper charactermapper;
    public UserCharacterController(UserCharacterService service,LoginMapper loginmapper,CharacterMapper charactermapper){
        this.service = service;
        this.loginmapper = loginmapper;
        this.charactermapper = charactermapper;
    }
    private int getUserId(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = (String) auth.getPrincipal();
        User user = loginmapper.findUserByName(username);
        if(user != null){return user.getId();}
        else{
            log.error("Could not find the user/usercharacter");
            throw new BusinessException("NO_ENTITY", "Could not find the user/usercharacter");
        }
    }
    private int getCharacterId(String charactername){
        Characters character = charactermapper.findAI(charactername);
        if(character != null){return character.getId();}
        else{
            log.error("Could not find the character/usercharacter");
            throw new BusinessException("NO_ENTITY", "Could not find the character/usercharacter");
        }
    }

    @PostMapping ("/getlevel")
    public ResultDTO<Object> getCharacterLevel(@RequestBody UserCharacterDTO usercharacterdata){
        int level = service.getCharacterLevel(getUserId(), getCharacterId(usercharacterdata.charactername()));
        if(level > 0){
            return ResultDTO.ok(level);
        }else{
            return ResultDTO.fail("NO_ENTITY", "fail to get level", null);
        }
    }

    @PostMapping ("/hasharness")
    public ResultDTO<Object> hasHarness(@RequestBody UserCharacterDTO usercharacterdata){
        return ResultDTO.ok((service.hasHarness(getUserId(), getCharacterId(usercharacterdata.charactername()))));
    }

    @PostMapping ("/equipharness")
    public ResultDTO<Object> equipHarness(@RequestBody UserCharacterDTO usercharacterdata){
        return ResultDTO.ok(service.equipHarness(getUserId(), getCharacterId(usercharacterdata.charactername())));
    }    

    @PostMapping ("/gaincharacter")
    public ResultDTO<Object> gainCharacter(@RequestBody UserCharacterDTO usercharacterdata){
        if(service.gainCharacter(getUserId(), getCharacterId(usercharacterdata.charactername()))){
            service.chkOwnHarness(getUserId(), getCharacterId(usercharacterdata.charactername()));
            return ResultDTO.ok();
        }else{
            return ResultDTO.fail("REPEAT_OPERATION","Try to gain character repeatedly",null);
        }
    }

    @PostMapping ("/levelup")
    public ResultDTO<Object> levelUp(@RequestBody UserCharacterDTO usercharacterdata){
        if(service.levelUp(getUserId(), getCharacterId(usercharacterdata.charactername()))){
            return ResultDTO.ok();
        }else{
            return ResultDTO.fail("REPEAT_OPERATION","Could not level up or character level is max",null);
        }
    }

    @PostMapping ("/gainharness")
    public ResultDTO<Object> gainHarness(@RequestBody UserCharacterDTO usercharacterdata){
        if(service.gainHarness(getUserId(), getCharacterId(usercharacterdata.charactername()))){
            return ResultDTO.ok();
        }
        return ResultDTO.fail("SC_INTERNAL_SERVER_SERVER", "How do you get this message?", null);
    }

    @PostMapping ("/putonharness")
    public ResultDTO<Object> putOnHarness(@RequestBody UserCharacterDTO usercharacterdata){
        if(service.putOnHarness(getUserId(), getCharacterId(usercharacterdata.charactername()))){
            return ResultDTO.ok();
        }else{
            return ResultDTO.fail("NO_ENTITY", "There is no harness", null);
        }
    }

    @PostMapping ("/takeoffharness")
    public ResultDTO<Object> takeOffHarness(@RequestBody UserCharacterDTO usercharacterdata){
        if(service.takeOffHarness(getUserId(), getCharacterId(usercharacterdata.charactername()))){
            return ResultDTO.ok();
        }else{
            return ResultDTO.fail("NO_ENTITY", "? What is the mean you wanna take off the harness without own it?", null);
        }
    }

    @PostMapping ("/hascharacter")
    public ResultDTO<Object> hasCharacter(@RequestBody UserCharacterDTO usercharacterdata){
        return ResultDTO.ok(service.hasCharacter(getUserId(), getCharacterId(usercharacterdata.charactername())));
    }
}
