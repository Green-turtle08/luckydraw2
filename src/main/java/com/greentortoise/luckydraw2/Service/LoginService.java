package com.greentortoise.luckydraw2.Service;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.greentortoise.luckydraw2.DTO.LoginDTO;
import com.greentortoise.luckydraw2.Entity.User;
import com.greentortoise.luckydraw2.Repository.DrawMapper;
import com.greentortoise.luckydraw2.Repository.LoginMapper;
import com.greentortoise.luckydraw2.Repository.ResourceMapper;
import com.greentortoise.luckydraw2.others.BusinessException;

import lombok.extern.slf4j.Slf4j;
@Slf4j 
@Service 
public class LoginService {
    private final BCryptPasswordEncoder passwordEncoder;
    private final ResourceMapper resourcemapper;
    private final DrawMapper drawmapper;
    private final LoginMapper mapper;
    public LoginService(BCryptPasswordEncoder passwordEncoder,DrawMapper drawmapper,ResourceMapper resourcemapper,LoginMapper mapper){
        this.passwordEncoder = passwordEncoder;
        this.resourcemapper = resourcemapper;
        this.drawmapper = drawmapper;
        this.mapper = mapper;
    }

    @Transactional
    public boolean userValid(LoginDTO user){
        User userdata = mapper.findUserByName(user.username().trim());
        if(userdata == null){
            throw new BusinessException("USER_NULL", "Could not find the user in MySQL database");
        }
        if(passwordEncoder.matches(user.password(), userdata.getPassword())){
            if(mapper.isFrozen(userdata.getId())){
                throw new BusinessException("FROZEN_ACCOUNT", "the account is frozen");
            }
            return true;
        }else{
            return false;
        }
    }

    @Transactional 
    public boolean userInsert(User user){
        if(user == null){
            throw new BusinessException("USER_NULL", "user is null while inserting");
        }
        if(user.getUsername() == null || user.getPassword() == null){
            throw new BusinessException("USER_INFO_INCOMPLETE", "user\'s info is incomplete");
        }
        User newuser = new User();
        newuser.setUsername(user.getUsername());
        newuser.setPassword(passwordEncoder.encode(user.getPassword()));
        try{
            mapper.insert(newuser);
            mapper.insertAccount(newuser.getId());
            resourcemapper.insertResource(newuser.getId());
            resourcemapper.insertHardware(newuser.getId());
            drawmapper.insertDraw(newuser.getId());
            return true;
        }catch(DuplicateKeyException e){
            throw new DuplicateKeyException("Data fail to transmit while insert");
        }
    }
}
