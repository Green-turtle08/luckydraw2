package com.greentortoise.luckydraw2.Controller;

import javax.naming.spi.DirStateFactory.Result;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.greentortoise.luckydraw2.DTO.HardwareDTO;
import com.greentortoise.luckydraw2.DTO.ResourceDTO;
import com.greentortoise.luckydraw2.DTO.ResultDTO;
import com.greentortoise.luckydraw2.Entity.Hardware;
import com.greentortoise.luckydraw2.Entity.Resource;
import com.greentortoise.luckydraw2.Entity.User;
import com.greentortoise.luckydraw2.Repository.LoginMapper;
import com.greentortoise.luckydraw2.Service.ResourceService;
import com.greentortoise.luckydraw2.others.BusinessException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping ("/resource")
public class ResourceController {
    private LoginMapper mapper;
    private ResourceService service;
    public ResourceController(LoginMapper mapper,ResourceService service){
        this.service= service;
        this.mapper = mapper;
    }
    private int getUserId(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = (String) auth.getPrincipal();
        User user = mapper.findUserByName(username);
        if(user != null){return user.getId();}
        else{
            log.error("Could not find the user/resource");
            throw new BusinessException("NO_ENTITY", "Could not find the user/resource");
        }
    }

    @GetMapping ("/getusername")
    public ResultDTO<Object> getUsername(){
        String username = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if(username!=null){
            return ResultDTO.ok(username);
        }else{
            log.error("Could not find the user name");
            return ResultDTO.fail("NO_ENTITY", "Could not find the user name", null);
        }
    }


    @GetMapping ("/getresource")
    public ResultDTO<Object> getResource(){
        int user_id = getUserId();
        Resource resource = service.getResource(user_id);
        return ResultDTO.ok(resource);
    }

    @GetMapping ("/gethardware")
    public ResultDTO<Object> getHardware(){
        int user_id = getUserId();
        Hardware hardware = service.getHardware(user_id);
        return ResultDTO.ok(hardware); 
    }

    @PostMapping ("/updateresource")
    public ResultDTO<Object> updateresource(@RequestBody ResourceDTO resourcedata){
        int user_id = getUserId();
        Resource resource = service.getResource(user_id);
        resource.setUser_id(user_id);
        resource.setTokens(resource.getTokens()+resourcedata.tokens());
        resource.setCash(resource.getCash()+resourcedata.cash());
        resource.setParameter(resource.getParameter()+resourcedata.parameter());
        if(service.updateResource(resource)){
            return ResultDTO.ok();
        }else{
            return ResultDTO.fail("FAIL_TO_UPDATE", "fail to update resource", null);
        }
    }

    @PostMapping ("/updateram")
    public ResultDTO<Object> updateRAM(){
        int user_id = getUserId();
        if(service.updateRAM(user_id)){
            return ResultDTO.ok();
        }else{
            return ResultDTO.fail("ILLEGAL_OPERATION", "The level of RAM is max", null);
        }
    }

    @PostMapping ("/updatessd")
    public ResultDTO<Object> updateSSD(){
        if(service.updateSSD(getUserId())){
            return ResultDTO.ok();
        }else{
            return ResultDTO.fail("ILLEGAL_OPERATION", "The level of SSD is max", null);
        }
    }
}
