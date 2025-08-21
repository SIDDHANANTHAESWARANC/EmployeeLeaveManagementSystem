package com.leaveManagementProject.leaveManagementSystem.controller;

import com.leaveManagementProject.leaveManagementSystem.pojo.Employee;
import com.leaveManagementProject.leaveManagementSystem.pojo.Leave;
import com.leaveManagementProject.leaveManagementSystem.repository.EmpRepository;
import com.leaveManagementProject.leaveManagementSystem.repository.LeaveRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Optional;

@Controller
public class LeaveController {
    @Autowired
    EmpRepository empRepository;
    @Autowired
    LeaveRepository leaveRepository;
    @GetMapping("leave_history")
    public String leave_history(Model model,HttpSession session){
        Iterable<Leave> leaves=leaveRepository.findByEmpName((String)session.getAttribute("empName"));
        model.addAttribute("leaves",leaves);
        return "emp_view";
    }
    @RequestMapping("approved_leave")
    public String approved(Model model,HttpSession session){
        Iterable<Leave> leaves=leaveRepository.findByStatusAndEmpId("Approved",(String)session.getAttribute("empId"));
        model.addAttribute("leaves",leaves);
        return "emp_view";
    }
    @RequestMapping("pending_leave")
    public String pending(Model model,HttpSession session){
        Iterable<Leave> leaves=leaveRepository.findByStatusAndEmpId("Pending",(String)session.getAttribute("empId"));
        model.addAttribute("leaves",leaves);
        return "emp_view";
    }
    @RequestMapping("rejected_leave")
    public String rejected(Model model,HttpSession session) {
        Iterable<Leave> leaves = leaveRepository.findByStatusAndEmpId("Rejected", (String) session.getAttribute("empId"));
        model.addAttribute("leaves", leaves);
        return "emp_view";
    }
    @GetMapping("leaveHistory")
    public String leaveHistory(Model model,HttpSession session){
        Iterable<Leave> leaves=leaveRepository.findAll();
        model.addAttribute("leaves",leaves);
        return "admin_view";
    }
    @RequestMapping("approvedLeave")
    public String approvedleave(Model model){
        Iterable<Leave> leaves=leaveRepository.findByStatus("Approved");
        model.addAttribute("leaves",leaves);
        return "admin_view";
    }
    @RequestMapping("rejectedLeave")
    public String rejectedLeave(Model model) {
        Iterable<Leave> leaves = leaveRepository.findByStatus("Rejected");
        model.addAttribute("leaves", leaves);
        return "admin_view";
    }
    @RequestMapping("apply_leave")
    public String applyLeave(){
        return "apply_leave";
    }
    @RequestMapping("applied")
    public String apply(HttpSession session, @ModelAttribute Leave leave,Model model){
        String s=(String)session.getAttribute("empId");
        String n=(String)session.getAttribute("empName");
        leave.setEmpId(s);
        leave.setEmpName(n);
        leave.setStatus("Pending");
        long d=ChronoUnit.DAYS.between(leave.getStarting_date(),leave.getEnding_date());
        leave.setNo_of_days_req((int)d+1);
        leaveRepository.save(leave);
        model.addAttribute("credentials","Leave applied successfully");
        return "apply_leave";
    }
    @RequestMapping("pendingLeave")
    public String pendingLeave(Model model){
        Iterable<Leave> leaves=leaveRepository.findByStatus("Pending");
        model.addAttribute("leaves",leaves);
        return "pendingLeave";
    }
    @RequestMapping("/approve/{sno}")
    public String approve(@PathVariable("sno") Long sno){
        Leave leave=leaveRepository.findBySno(sno);
        leave.setStatus("Approved");
        leaveRepository.save(leave);
        //return "pendingLeave";
        return "redirect:/pendingLeave";
    }
    @RequestMapping("/reject/{sno}")
    public String reject(@PathVariable("sno") Long sno){
        Leave leave=leaveRepository.findBySno(sno);
        leave.setStatus("Rejected");
        leaveRepository.save(leave);
        //return "pendingLeave";
        return "redirect:/pendingLeave";
    }
}
