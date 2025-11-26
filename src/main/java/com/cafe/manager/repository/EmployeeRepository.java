package com.cafe.manager.repository;

import com.cafe.manager.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findByUsernameAndWorkStatus(String username, String workStatus);
    boolean existsByUsername(String username);
    boolean existsByCode(String code);
}
