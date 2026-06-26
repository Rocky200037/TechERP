package com.example.techerp;

public class UserProfile {
    public String employeeName, employeeID, workEmail, department;

    public UserProfile()
    {

    }

    public UserProfile(String employeeName, String employeeID, String workEmail, String department) {
        this.employeeName = employeeName;
        this.employeeID = employeeID;
        this.workEmail = workEmail;
        this.department = department;
    }


    public String getEmployeeName() {
        return employeeName;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public String getWorkEmail() {
        return workEmail;
    }

    public String getDepartment() {
        return department;
    }
}
