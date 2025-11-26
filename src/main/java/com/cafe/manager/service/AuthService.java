package com.cafe.manager.service;
import com.cafe.manager.dto.ChangePasswordRequest;

import com.cafe.manager.dto.LoginRequest;
import com.cafe.manager.dto.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);
    void changePassword(ChangePasswordRequest request);


}
