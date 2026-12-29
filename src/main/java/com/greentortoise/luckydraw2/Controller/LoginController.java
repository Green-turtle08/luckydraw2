package com.greentortoise.luckydraw2.Controller;


import java.util.List;
import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.greentortoise.luckydraw2.DTO.*;
import com.greentortoise.luckydraw2.Entity.User;
import com.greentortoise.luckydraw2.Service.LoginService;
import com.greentortoise.luckydraw2.security.Jwt;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j 
@RestController 
@RequestMapping ("/login")
@SuppressWarnings ("null")
public class LoginController {
    private final LoginService service;
    private final AuthenticationManager authenticationmanager;
    private final Jwt jwt; 
    public LoginController(LoginService service,AuthenticationManager authenticationmanager,Jwt jwt){
        this.service = service;
        this.authenticationmanager = authenticationmanager;
        this.jwt = jwt;
    }

    @PostMapping ("/login-chk")
    public ResultDTO<Object> userValid(@Valid @RequestBody LoginDTO user){
        try{
            Authentication auth = authenticationmanager.authenticate(new UsernamePasswordAuthenticationToken(user.username().trim(), user.password()));
            List<String> roles = auth.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
            String token = jwt.generate(auth.getName(), roles);
            log.info("{} log in successfully",auth.getName());
            Map<String,Object> data = Map.of(
                "token",token,
                "username",auth.getName(),
                "role",roles
            );
            return ResultDTO.ok(data);
        }catch(DisabledException e){
            log.warn("{}'s account is frozen",user.username());
            return ResultDTO.fail("403", "User\'s account is frozen", null);
        }catch(AuthenticationException e){
            log.warn("{} failed to log in: {}",user.username(),e.getMessage());
            return ResultDTO.fail("401", "Username or password is incorrect", null);
        }
       
    }

    @PostMapping ("/register")
    public ResultDTO<Object> userRegister(@Valid @RequestBody RegisterDTO user){
        if(user.password1().equals(user.password2())){
            User newuser = new User();
            newuser.setUsername(user.username().trim());
            newuser.setPassword(user.password1().trim());
            if(service.userInsert(newuser)){
                log.info("{} has create a new user object",user.username());
                return ResultDTO.ok();
            }else{
                log.warn("{} fail to register while in login service",user.username());
                return ResultDTO.fail("500","Something wrong happen in login service",null);
            }
        }else{
            log.warn("{} offer different passwords",user.username());
            return ResultDTO.fail("400","passwords are different",null);
        }
    }
}
