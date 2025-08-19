package com.example.service;

import com.example.dto.ResponseDto;
import com.example.entity.User;

public interface UserService {

    User saveUser(User user);

    ResponseDto getUser(Long userId);
}
