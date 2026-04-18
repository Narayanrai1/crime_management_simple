package com.crimerecord.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Officer implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String officerId;
    private String firstName;
    private String lastName;
    private String badgeNumber;
    private String rank; // CONSTABLE, SERGEANT, INSPECTOR, COMMISSIONER
    private String department;
    private String phoneNumber;
    private String email;
    private LocalDate joinDate;
    private String status; // ACTIVE, ON_LEAVE, RETIRED
    
    // Default constructor
    public Officer() {
    }
    
    // Constructor with all fields
    public Officer(String officerId, String firstName, String lastName, String badgeNumber,
                  String rank, String department, String phoneNumber, String email,
                  LocalDate joinDate, String status) {
        this.officerId = officerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.badgeNumber = badgeNumber;
        this.rank = rank;
        this.department = department;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.joinDate = joinDate;
        this.status = status;
    }
    
    // Getters and Setters
    public String getOfficerId() {
        return officerId;
    }
    
    public void setOfficerId(String officerId) {
        this.officerId = officerId;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getBadgeNumber() {
        return badgeNumber;
    }
    
    public void setBadgeNumber(String badgeNumber) {
        this.badgeNumber = badgeNumber;
    }
    
    public String getRank() {
        return rank;
    }
    
    public void setRank(String rank) {
        this.rank = rank;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public LocalDate getJoinDate() {
        return joinDate;
    }
    
    public void setJoinDate(LocalDate joinDate) {
        this.joinDate = joinDate;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    @Override
    public String toString() {
        return "Officer{" +
                "officerId='" + officerId + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", badgeNumber='" + badgeNumber + '\'' +
                ", rank='" + rank + '\'' +
                ", department='" + department + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", email='" + email + '\'' +
                ", joinDate=" + joinDate +
                ", status='" + status + '\'' +
                '}';
    }
}
