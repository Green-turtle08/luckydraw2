package com.greentortoise.luckydraw2.Repository;

import org.apache.ibatis.annotations.Param;

import com.greentortoise.luckydraw2.Entity.UserCharacter;

public interface UserCharacterMapper {
    int gainCharacter(@Param("user_id") int user_id,@Param("character_id") int character_id);
    int hasCharacter(@Param("user_id") int user_id,@Param("character_id") int character_id);
    int getCharacterLevel(@Param("user_id") int user_id,@Param("character_id") int character_id);
    int levelUp(@Param("user_id") int user_id,@Param("character_id") int character_id,@Param("character_level") int character_level);
    Boolean hasHarness(@Param("user_id") int user_id,@Param("character_id") int character_id);
    Boolean equipHarness(@Param("user_id") int user_id,@Param("character_id") int character_id);
    int gainHarness(@Param("user_id") int user_id,@Param("character_id") int character_id);
    int gainHarnessById(@Param("user_id") int user_id,@Param("harness_id") int harness_id);
    int putOnHarness(@Param("user_id") int user_id,@Param("character_id") int character_id);
    int takeOffHarness(@Param("user_id") int user_id,@Param("character_id") int character_id);
    UserCharacter getUserCharacter(@Param("user_id") int user_id,@Param("character_id") int character_id);
    int hasHarnessById(@Param("user_id") int user_id,@Param("harness_id") int harness_id);
    int chkOwnHarness(@Param("user_id") int user_id,@Param("character_id") int character_id);
}
