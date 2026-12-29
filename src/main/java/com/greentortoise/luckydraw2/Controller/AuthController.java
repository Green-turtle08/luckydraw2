package com.greentortoise.luckydraw2.Controller;

import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.greentortoise.luckydraw2.DTO.ResultDTO;

@RestController
@RequestMapping ("/auth")
public class AuthController {
    @GetMapping ("/user")
    public ResultDTO<Object> userInfo(Authentication auth){
        return ResultDTO.ok(Map.of(
            "username",auth.getName(),
            "message","Authority:USER"
        ));
    }
    @GetMapping ("/admin")
    public ResultDTO<Object> adminInfo(Authentication auth){
        return ResultDTO.ok(Map.of(
            "username",auth.getName(),
            "message","Authority:ADMIN"
        ));
    }
}
