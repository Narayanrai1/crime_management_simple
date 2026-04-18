package com.crimerecord.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class CrimeRecord implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String recordId;
    private String criminalId;
    private String crimeType;
    private String description;
    private LocalDate crimeDate;
    private String location;
    private String severity; // LOW, MEDIUM, HIGH, CRITICAL
    private String status; // OPEN, UNDER_INVESTIGATION, CLOSED, SOLVED
    private String investigatingOfficerId;
    private LocalDateTime dateCreated;
    private LocalDateTime dateModified;
    
    // Default constructor
    public CrimeRecord() {
    }
    
    // Constructor with all fields
    public CrimeRecord(String recordId, String criminalId, String crimeType, 
                      String description, LocalDate crimeDate, String location, 
                      String severity, String status, String investigatingOfficerId,
                      LocalDateTime dateCreated, LocalDateTime dateModified) {
        this.recordId = recordId;
        this.criminalId = criminalId;
        this.crimeType = crimeType;
        this.description = description;
        this.crimeDate = crimeDate;
        this.location = location;
        this.severity = severity;
        this.status = status;
        this.investigatingOfficerId = investigatingOfficerId;
        this.dateCreated = dateCreated;
        this.dateModified = dateModified;
    }
    
    // Getters and Setters
    public String getRecordId() {
        return recordId;
    }
    
    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }
    
    public String getCriminalId() {
        return criminalId;
    }
    
    public void setCriminalId(String criminalId) {
        this.criminalId = criminalId;
    }
    
    public String getCrimeType() {
        return crimeType;
    }
    
    public void setCrimeType(String crimeType) {
        this.crimeType = crimeType;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public LocalDate getCrimeDate() {
        return crimeDate;
    }
    
    public void setCrimeDate(LocalDate crimeDate) {
        this.crimeDate = crimeDate;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public String getSeverity() {
        return severity;
    }
    
    public void setSeverity(String severity) {
        this.severity = severity;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getInvestigatingOfficerId() {
        return investigatingOfficerId;
    }
    
    public void setInvestigatingOfficerId(String investigatingOfficerId) {
        this.investigatingOfficerId = investigatingOfficerId;
    }
    
    public LocalDateTime getDateCreated() {
        return dateCreated;
    }
    
    public void setDateCreated(LocalDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }
    
    public LocalDateTime getDateModified() {
        return dateModified;
    }
    
    public void setDateModified(LocalDateTime dateModified) {
        this.dateModified = dateModified;
    }
    
    @Override
    public String toString() {
        return "CrimeRecord{" +
                "recordId='" + recordId + '\'' +
                ", criminalId='" + criminalId + '\'' +
                ", crimeType='" + crimeType + '\'' +
                ", description='" + description + '\'' +
                ", crimeDate=" + crimeDate +
                ", location='" + location + '\'' +
                ", severity='" + severity + '\'' +
                ", status='" + status + '\'' +
                ", investigatingOfficerId='" + investigatingOfficerId + '\'' +
                ", dateCreated=" + dateCreated +
                ", dateModified=" + dateModified +
                '}';
    }
}
