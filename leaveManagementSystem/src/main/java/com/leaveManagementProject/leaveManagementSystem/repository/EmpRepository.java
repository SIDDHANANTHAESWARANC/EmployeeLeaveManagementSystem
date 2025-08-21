package com.leaveManagementProject.leaveManagementSystem.repository;

import com.leaveManagementProject.leaveManagementSystem.pojo.Employee;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface EmpRepository extends CrudRepository<Employee,String> {
    Employee findByEmail(String email);

    default Optional<Employee> findById(String id) {
        return null;
    }
}
