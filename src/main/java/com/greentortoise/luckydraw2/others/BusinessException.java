package com.greentortoise.luckydraw2.others;

public class BusinessException extends RuntimeException {
    private String code;
    public BusinessException(String code , String message){
        super(message);
        this.code = code;
    }
    public String getCode(){
        return this.code;
    }
}
