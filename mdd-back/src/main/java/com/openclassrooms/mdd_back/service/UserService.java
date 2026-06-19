package com.openclassrooms.mdd_back.service;

import com.openclassrooms.mdd_back.dto.LoginRequest;
import com.openclassrooms.mdd_back.dto.RegisterRequest;
import com.openclassrooms.mdd_back.dto.UserDto;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    String login(LoginRequest loginRequest);
    String register(RegisterRequest registerRequest);
    UserDto getUserById();
    UserDto getUserById(int id);
}
