package com.greentortoise.luckydraw2.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.greentortoise.luckydraw2.DTO.CharacterDTO;
import com.greentortoise.luckydraw2.DTO.ResultDTO;
import com.greentortoise.luckydraw2.Entity.Characters;
import com.greentortoise.luckydraw2.Entity.Harness;
import com.greentortoise.luckydraw2.Service.CharacterService;

@RestController
@RequestMapping("/character")
public class CharacterController {
    private final CharacterService service;
    public CharacterController(CharacterService service){
        this.service = service;
    }
    @PostMapping ("/findai")
    public ResultDTO<Map<String,Object>> findAI(@RequestBody CharacterDTO characterdata){
        Characters character = service.findAI(characterdata.charactername());
        if(character!=null){
            Harness harness = service.findHarness(character.getHarness_id());
            Map<String,Object> data = new HashMap<>();
            data.put("character", character);
            data.put("harness",harness);
            return ResultDTO.ok(data);
        }else{
            return ResultDTO.fail("NO_ENTITY", "Could not find the ai", null);
        }
    }
}
