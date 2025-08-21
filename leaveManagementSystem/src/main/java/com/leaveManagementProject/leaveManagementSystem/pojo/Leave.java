package com.leaveManagementProject.leaveManagementSystem.pojo;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Entity
@Table(name="leave_table")
public class Leave {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sno;
    private String empId;
    private String empName;
    private String leave_type;
    private String reason_for_leave;
    private LocalDate starting_date;
    private LocalDate ending_date;
    private int no_of_days_req;
    private String status;

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getLeave_type() {
        return leave_type;
    }

    public void setLeave_type(String leave_type) {
        this.leave_type = leave_type;
    }

    public String getReason_for_leave() {
        return reason_for_leave;
    }

    public void setReason_for_leave(String reason_for_leave) {
        this.reason_for_leave = reason_for_leave;
    }

    public LocalDate getStarting_date() {
        return starting_date;
    }

    public void setStarting_date(LocalDate starting_date) {
        this.starting_date = starting_date;
    }

    public LocalDate getEnding_date() {
        return ending_date;
    }

    public void setEnding_date(LocalDate ending_date) {
        this.ending_date = ending_date;
    }

    public int getNo_of_days_req() {
        return no_of_days_req;
    }

    public void setNo_of_days_req(int no_of_days_req) {
        this.no_of_days_req = no_of_days_req;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getSno() {
        return sno;
    }

    public void setSno(Long sno) {
        this.sno = sno;
    }
}
