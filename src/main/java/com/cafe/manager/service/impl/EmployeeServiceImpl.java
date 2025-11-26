package com.cafe.manager.service.impl;

import com.cafe.manager.dto.EmployeeDTO;
import com.cafe.manager.entity.Employee;
import com.cafe.manager.entity.Role;
import com.cafe.manager.repository.EmployeeRepository;
import com.cafe.manager.repository.RoleRepository;
import com.cafe.manager.service.EmployeeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final RoleRepository roleRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, RoleRepository roleRepository) {
        this.employeeRepository = employeeRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public List<EmployeeDTO> findAll() {
        return employeeRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDTO findById(Long id) {
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy nhân viên"));
        return toDto(emp);
    }

    @Override
    public EmployeeDTO create(EmployeeDTO dto) {
        if (employeeRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username đã tồn tại");
        }
        if (employeeRepository.existsByCode(dto.getCode())) {
            throw new RuntimeException("Mã nhân viên đã tồn tại");
        }
        Employee emp = new Employee();
        applyDtoToEntity(dto, emp);
        Employee saved = employeeRepository.save(emp);
        return toDto(saved);
    }

    @Override
    public EmployeeDTO update(Long id, EmployeeDTO dto) {
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy nhân viên"));

        // Không cho đổi username/code trùng người khác (đơn giản: bỏ check hoặc thêm check)
        applyDtoToEntity(dto, emp);
        Employee saved = employeeRepository.save(emp);
        return toDto(saved);
    }

    @Override
    public void delete(Long id) {
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy nhân viên"));
        emp.setWorkStatus("INACTIVE");
        employeeRepository.save(emp);
    }

    private EmployeeDTO toDto(Employee e) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(e.getId());
        dto.setCode(e.getCode());
        dto.setFullName(e.getFullName());
        dto.setPhone(e.getPhone());
        dto.setEmail(e.getEmail());
        dto.setPosition(e.getPosition());
        dto.setShift(e.getShift());
        dto.setWorkStatus(e.getWorkStatus());
        dto.setUsername(e.getUsername());
        dto.setRoleName(e.getRole() != null ? e.getRole().getName() : null);
        return dto;
    }

    private void applyDtoToEntity(EmployeeDTO dto, Employee e) {
        e.setCode(dto.getCode());
        e.setFullName(dto.getFullName());
        e.setPhone(dto.getPhone());
        e.setEmail(dto.getEmail());
        e.setPosition(dto.getPosition());
        e.setShift(dto.getShift());
        e.setWorkStatus(dto.getWorkStatus() != null ? dto.getWorkStatus() : "ACTIVE");
        e.setUsername(dto.getUsername());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            e.setPasswordHash(md5(dto.getPassword()));
        }

        Role role = roleRepository.findByName(dto.getRoleName())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy role: " + dto.getRoleName()));
        e.setRole(role);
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
        }
        return "";
    }
}
