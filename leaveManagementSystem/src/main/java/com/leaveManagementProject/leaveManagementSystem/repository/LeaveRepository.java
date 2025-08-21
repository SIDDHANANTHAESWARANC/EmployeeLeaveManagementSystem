package com.leaveManagementProject.leaveManagementSystem.repository;

import com.leaveManagementProject.leaveManagementSystem.pojo.Employee;
import com.leaveManagementProject.leaveManagementSystem.pojo.Leave;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface LeaveRepository extends CrudRepository<Leave,Long> {
    List<Leave> findByStatus(String status);
    Leave findByEmpId(String emp_id);
    List<Leave> findByStatusAndEmpId(String status,String empId);
    List<Leave> findByEmpName(String empName);
    Leave findBySno(Long sno);
}
