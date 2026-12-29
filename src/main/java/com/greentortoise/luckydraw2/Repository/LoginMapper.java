package com.greentortoise.luckydraw2.Repository;

import org.apache.ibatis.annotations.Param;

import com.greentortoise.luckydraw2.Entity.User;

public interface LoginMapper {
    User findUserByName(@Param ("username") String username);
    int insert(User user);
    int update(@Param ("username") String name,@Param ("password") String password);
    int insertAccount(@Param ("id") int id);
    String getRole(@Param ("id") int id);
    Boolean isFrozen(@Param ("id") int id);
} 
