package com.file.react_back.controller;

import com.file.react_back.dto.UserRequestDto;
import com.file.react_back.dto.UserResponseDto;
import com.file.react_back.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @GetMapping
    public List<UserResponseDto> list() {
        return userService.getUsers();
    }

    @GetMapping("/{id}")
    public UserResponseDto get(@PathVariable Long id) {
        return userService.getUser(id);
    }

    @PostMapping
    public UserResponseDto create(@Valid @RequestBody UserRequestDto req) {
        return userService.createUser(req);
    }

    @PutMapping("/{id}")
    public UserResponseDto update(@PathVariable Long id, @Valid @RequestBody UserRequestDto req) {
        return userService.updateUser(id, req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
