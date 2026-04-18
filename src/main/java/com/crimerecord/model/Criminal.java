package com.crimerecord.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Criminal implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String criminalId;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String gender;
    private String address;
    private String phoneNumber;
    private String email;
    private String status; // ACTIVE, ARRESTED, DECEASED, RELEASED
    private LocalDate recordDate;
    
    // Default constructor
    public Criminal() {
    }
    
    // Constructor with all fields
    public Criminal(String criminalId, String firstName, String lastName, 
                   LocalDate dateOfBirth, String gender, String address, 
                   String phoneNumber, String email, String status, LocalDate recordDate) {
        this.criminalId = criminalId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.status = status;
        this.recordDate = recordDate;
    }
    
    // Getters and Setters
    public String getCriminalId() {
        return criminalId;
    }
    
    public void setCriminalId(String criminalId) {
        this.criminalId = criminalId;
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
    
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
    
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    
    public String getGender() {
        return gender;
    }
    
    public void setGender(String gender) {
        this.gender = gender;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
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
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public LocalDate getRecordDate() {
        return recordDate;
    }
    
    public void setRecordDate(LocalDate recordDate) {
        this.recordDate = recordDate;
    }
    
    @Override
    public String toString() {
        return "Criminal{" +
                "criminalId='" + criminalId + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", gender='" + gender + '\'' +
                ", address='" + address + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", email='" + email + '\'' +
                ", status='" + status + '\'' +
                ", recordDate=" + recordDate +
                '}';
    }
}
