package com.greentortoise.luckydraw2.Repository;

import org.apache.ibatis.annotations.Param;

import com.greentortoise.luckydraw2.Entity.Hardware;
import com.greentortoise.luckydraw2.Entity.Resource;

public interface ResourceMapper {
    int insertResource(@Param  ("user_id") int user_id);
    Resource getResource(@Param ("user_id") int user_id);
    int insertHardware(@Param ("user_id") int user_id);
    Hardware getHardware(@Param ("user_id") int user_id);
    int updateResource(Resource resource);
    int updateHardware(Hardware hardware);
}
