package com.timesheet.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "timesheets")
public class Timesheet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @Temporal(TemporalType.DATE)
    private Date date;

    private int hoursWorked;

    public Timesheet() {}

    public Timesheet(Employee employee, Project project, Date date, int hoursWorked) {
        this.employee = employee;
        this.project = project;
        this.date = date;
        this.hoursWorked = hoursWorked;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }
    public Project getProject() { return project; }
    public void setProject(Project project) { this.project = project; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    public int getHoursWorked() { return hoursWorked; }
    public void setHoursWorked(int hoursWorked) { this.hoursWorked = hoursWorked; }
}