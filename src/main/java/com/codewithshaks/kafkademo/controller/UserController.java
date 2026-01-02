package com.codewithshaks.kafkademo.controller;

import com.codewithshaks.kafkademo.dto.UserRegistrationRequest;
import com.codewithshaks.kafkademo.dto.UserResponse;
import com.codewithshaks.kafkademo.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@RequestBody @Valid UserRegistrationRequest request) {
        return userService.registerUser(request);
    }
}
