package com.file.react_back.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDto {
    private final Long id;
    private final String name;
    private final String email;

    public UserResponseDto(UserEntity u) {
        this.id = u.getId();
        this.name = u.getName();
        this.email = u.getEmail();
    }
}
