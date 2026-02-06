package com.file.react_back.service;

import com.file.react_back.dto.UserEntity;
import com.file.react_back.dto.UserRequestDto;
import com.file.react_back.dto.UserResponseDto;
import com.file.react_back.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;

    public List<UserResponseDto> getUsers() {
        return userMapper.findAll().stream().map(UserResponseDto::new).toList();
    }

    public UserResponseDto getUser(Long id) {
        UserEntity u = userMapper.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "유저 없음"));
        return new UserResponseDto(u);
    }

    public UserResponseDto createUser(UserRequestDto req) {
        if (userMapper.existsByEmail(req.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "이미 사용 중인 이메일");
        }

        UserEntity u = new UserEntity();
        u.setName(req.getName());
        u.setEmail(req.getEmail());

        userMapper.insert(u); // insert 후 u.id 자동 채움
        return getUser(u.getId());
    }

    public UserResponseDto updateUser(Long id, UserRequestDto req) {
        userMapper.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "유저 없음"));

        if (userMapper.existsByEmailExceptId(req.getEmail(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "이미 사용 중인 이메일");
        }

        UserEntity u = new UserEntity();
        u.setId(id);
        u.setName(req.getName());
        u.setEmail(req.getEmail());

        int updated = userMapper.update(u);
        if (updated == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "유저 없음");
        }

        return getUser(id);
    }

    public void deleteUser(Long id) {
        int deleted = userMapper.delete(id);
        if (deleted == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "유저 없음");
        }
    }
}
