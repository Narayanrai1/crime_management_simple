package com.crimerecord.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Evidence implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String evidenceId;
    private String recordId;
    private String type; // PHYSICAL, DOCUMENT, DIGITAL, WITNESS_STATEMENT
    private String description;
    private String location; // WHERE IT IS STORED
    private LocalDate foundDate;
    private String officerInCharge;
    private boolean isVerified;
    private String status; // COLLECTED, ANALYZED, ARCHIVED
    
    // Default constructor
    public Evidence() {
    }
    
    // Constructor with all fields
    public Evidence(String evidenceId, String recordId, String type, String description,
                   String location, LocalDate foundDate, String officerInCharge,
                   boolean isVerified, String status) {
        this.evidenceId = evidenceId;
        this.recordId = recordId;
        this.type = type;
        this.description = description;
        this.location = location;
        this.foundDate = foundDate;
        this.officerInCharge = officerInCharge;
        this.isVerified = isVerified;
        this.status = status;
    }
    
    // Getters and Setters
    public String getEvidenceId() {
        return evidenceId;
    }
    
    public void setEvidenceId(String evidenceId) {
        this.evidenceId = evidenceId;
    }
    
    public String getRecordId() {
        return recordId;
    }
    
    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public LocalDate getFoundDate() {
        return foundDate;
    }
    
    public void setFoundDate(LocalDate foundDate) {
        this.foundDate = foundDate;
    }
    
    public String getOfficerInCharge() {
        return officerInCharge;
    }
    
    public void setOfficerInCharge(String officerInCharge) {
        this.officerInCharge = officerInCharge;
    }
    
    public boolean isVerified() {
        return isVerified;
    }
    
    public void setVerified(boolean verified) {
        isVerified = verified;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return "Evidence{" +
                "evidenceId='" + evidenceId + '\'' +
                ", recordId='" + recordId + '\'' +
                ", type='" + type + '\'' +
                ", description='" + description + '\'' +
                ", location='" + location + '\'' +
                ", foundDate=" + foundDate +
                ", officerInCharge='" + officerInCharge + '\'' +
                ", isVerified=" + isVerified +
                ", status='" + status + '\'' +
                '}';
    }
}
