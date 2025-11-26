package com.cafe.manager.service.impl;

import com.cafe.manager.dto.LoginRequest;
import com.cafe.manager.dto.LoginResponse;
import com.cafe.manager.entity.Employee;
import com.cafe.manager.repository.EmployeeRepository;
import com.cafe.manager.service.AuthService;
import org.springframework.stereotype.Service;
import com.cafe.manager.dto.ChangePasswordRequest;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@Service
public class AuthServiceImpl implements AuthService {

    private final EmployeeRepository employeeRepository;

    public AuthServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        Employee emp = employeeRepository
                .findByUsernameAndWorkStatus(request.getUsername(), "ACTIVE")
                .orElseThrow(() -> new RuntimeException("Tài khoản không tồn tại hoặc đã bị khóa"));

        String hash = md5(request.getPassword());
        if (!emp.getPasswordHash().equalsIgnoreCase(hash)) {
            throw new RuntimeException("Sai mật khẩu");
        }

        return new LoginResponse(
                emp.getId(),
                emp.getUsername(),
                emp.getFullName(),
                emp.getRole().getName()
        );
    }

    private String md5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    @Override

public void changePassword(ChangePasswordRequest request) {
    // 1. Kiểm tra mật khẩu mới và xác nhận có trùng không
    if (!request.getNewPassword().equals(request.getConfirmNewPassword())) {
        throw new RuntimeException("Mật khẩu mới và xác nhận không trùng khớp");
    }

    // 2. Tìm nhân viên
    Employee emp = employeeRepository.findById(request.getEmployeeId())
            .orElseThrow(() -> new RuntimeException("Không tìm thấy nhân viên"));

    // 3. Kiểm tra mật khẩu cũ
    String oldHash = md5(request.getOldPassword());
    if (!emp.getPasswordHash().equalsIgnoreCase(oldHash)) {
        throw new RuntimeException("Mật khẩu hiện tại không đúng");
    }

    // 4. Lưu mật khẩu mới
    emp.setPasswordHash(md5(request.getNewPassword()));
    employeeRepository.save(emp);
}


}
