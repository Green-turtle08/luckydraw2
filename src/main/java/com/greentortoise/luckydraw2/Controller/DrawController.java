package com.greentortoise.luckydraw2.Controller;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.greentortoise.luckydraw2.DTO.ResultDTO;
import com.greentortoise.luckydraw2.Service.DrawService;

@RestController
@RequestMapping ("/draw")
public class DrawController {
    private final DrawService service;
    public DrawController(DrawService service){
        this.service = service;
    }
    private String getUsername(){
        return (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

    @PostMapping ("/drawonce")
    public ResultDTO<Object> drawOnce(){
        return ResultDTO.ok(service.startDrawOnce(getUsername()));
    }

    @PostMapping ("/drawtenth")
    public ResultDTO<Object> drawTenth(){
        return ResultDTO.ok(service.startDrawTenth(getUsername()));
    }

    @PostMapping ("/getepicguarantee")
    public ResultDTO<Object> getEpicGuarantee(){
        return ResultDTO.ok(service.getEpicGuarantee(getUsername()));
    }

    @PostMapping ("/getlegendaryguarantee")
    public ResultDTO<Object> getLegendaryGuarantee(){
        return ResultDTO.ok(service.getLegendaryGuarentee(getUsername()));
    }
}
