package com.greentortoise.luckydraw2.Repository;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.greentortoise.luckydraw2.Entity.Draw;

public interface DrawMapper {
    int insertDraw(@Param("user_id") int user_id);
    int updateAllData(Draw draw);
    Draw getDraw(@Param("user_id") int user_id);
    List<Integer> getAvailableHarnesses(@Param("user_id") int user_id);
}
