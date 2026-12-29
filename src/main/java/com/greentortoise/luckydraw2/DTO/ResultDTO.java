package com.greentortoise.luckydraw2.DTO;

public record ResultDTO<T>(String code,String message,T o){
    public static <T> ResultDTO<T> ok(T o){
        return new ResultDTO<>("200","success",o);
    }
    public static <T> ResultDTO<T> ok(){
        return new ResultDTO<T>("200", "success", null);
    }
    public static <T> ResultDTO<T> fail(String code,String message,T o){
        return new ResultDTO<T>(code, message, o);
    }
}
