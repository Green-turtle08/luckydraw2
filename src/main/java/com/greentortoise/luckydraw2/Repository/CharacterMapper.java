package com.greentortoise.luckydraw2.Repository;

import org.apache.ibatis.annotations.Param;

import com.greentortoise.luckydraw2.Entity.Characters;
import com.greentortoise.luckydraw2.Entity.Harness;

public interface CharacterMapper {
    Characters findAI(@Param("charactername") String charactername);
    Harness findHarness(@Param("harness_id") int harness_id);
    Harness findHarnessByName(@Param("harnessname") String harnessname);
}
