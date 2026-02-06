package com.file.react_back.mapper;

import com.file.react_back.dto.UserEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface UserMapper {
    List<UserEntity> findAll();
    Optional<UserEntity> findById(@Param("id") Long id);

    int insert(UserEntity user);
    int update(UserEntity user);
    int delete(@Param("id") Long id);

    boolean existsByEmail(@Param("email") String email);
    boolean existsByEmailExceptId(@Param("email") String email, @Param("id") Long id);
}
