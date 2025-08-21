package com.leaveManagementProject.leaveManagementSystem.controller;

import com.leaveManagementProject.leaveManagementSystem.pojo.Employee;
import com.leaveManagementProject.leaveManagementSystem.repository.EmpRepository;
import com.leaveManagementProject.leaveManagementSystem.repository.LeaveRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
public class EmployeeController {
    public String emp_id;
    @Autowired
    LeaveRepository leaveRepository;
    @Autowired
    EmpRepository empRepository;
    @RequestMapping("/")
    public String index(){
        return "homepage";
    }

    @RequestMapping("employee_login")
    public String login_emp(){
        return "employee_login";
    }

    @RequestMapping("admin_login")
    public String login_admin(){
        return "admin_login";
    }

    @RequestMapping("verify")
    public String verify_emp(HttpSession session,@RequestParam String email, @RequestParam String password, Model model){
        Employee emp=empRepository.findByEmail(email);
        if(emp==null){
            model.addAttribute("credentials","Invalid username");
            return "employee_login";
        }
        else if(emp.getPassword().equals(password)){
            session.setAttribute("empId",emp.getId());
            session.setAttribute("empName",emp.getName());
            model.addAttribute("username",emp.getName());
            model.addAttribute("leaves",leaveRepository.findByEmpName(emp.getName()));
            return "emp_view";
        }
        else {
            model.addAttribute("credentials", "Invalid password");
            return "employee_login";
        }
    }

    @RequestMapping("verify_admin")
    public String verify_admin(@RequestParam String email,@RequestParam String password,Model model){
        Employee emp=empRepository.findByEmail(email);
        if(emp==null){
            model.addAttribute("credentials","Invalid username");
            return "admin_login";
        }
        else if(emp.getPassword().equals(password) && emp.getRole().equals("Manager")){
            model.addAttribute("username",emp.getName());
            model.addAttribute("leaves",leaveRepository.findByStatus("Pending"));
            return "admin_view";
        }
        else {
            model.addAttribute("credentials", "Invalid password");
            return "admin_login";
        }
    }
    @RequestMapping("leave_history")
    public String leave_history(){
        return "leave_history";
    }
    @RequestMapping("add_employee")
    public String addemp(){
        return "add_emp";
    }
    @GetMapping("addEmployee")
    public String addEmployee(@ModelAttribute Employee emp,Model model,HttpSession session){
       empRepository.save(emp);
       model.addAttribute("credentials","Employee added successfully");
       model.addAttribute("username",session.getAttribute("empName"));
       return "add_emp";
    }
}
