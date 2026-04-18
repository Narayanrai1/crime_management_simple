package com.crimerecord.service;

import com.crimerecord.model.CrimeRecord;
import com.crimerecord.dao.CrimeRecordDAO;
import com.crimerecord.util.IdGenerator;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class CrimeRecordService {
    
    private final CrimeRecordDAO crimeRecordDAO;
    
    public CrimeRecordService() {
        this.crimeRecordDAO = new CrimeRecordDAO();
    }
    
    public String addCrimeRecord(String criminalId, String crimeType, String description,
                                LocalDate crimeDate, String location, String severity,
                                String status, String officerId) {
        String recordId = IdGenerator.generateCrimeRecordId();
        CrimeRecord record = new CrimeRecord(recordId, criminalId, crimeType, description,
                                           crimeDate, location, severity, status, officerId,
                                           LocalDateTime.now(), LocalDateTime.now());
        crimeRecordDAO.addCrimeRecord(record);
        return recordId;
    }
    
    public List<CrimeRecord> getAllCrimeRecords() {
        return crimeRecordDAO.getAllCrimeRecords();
    }
    
    public CrimeRecord getCrimeRecordById(String recordId) {
        return crimeRecordDAO.searchById(recordId);
    }
    
    public List<CrimeRecord> getCrimeRecordsByCriminalId(String criminalId) {
        return crimeRecordDAO.searchByCriminalId(criminalId);
    }
    
    public List<CrimeRecord> getCrimeRecordsByType(String crimeType) {
        return crimeRecordDAO.searchByType(crimeType);
    }
    
    public List<CrimeRecord> getCrimeRecordsByStatus(String status) {
        return crimeRecordDAO.searchByStatus(status);
    }
    
    public List<CrimeRecord> getCrimeRecordsBySeverity(String severity) {
        return crimeRecordDAO.searchBySeverity(severity);
    }
    
    public boolean updateCrimeRecord(CrimeRecord record) {
        record.setDateModified(LocalDateTime.now());
        crimeRecordDAO.updateCrimeRecord(record);
        return true;
    }
    
    public boolean deleteCrimeRecord(String recordId) {
        crimeRecordDAO.removeCrimeRecord(recordId);
        return true;
    }
    
    public int getTotalCrimeRecords() {
        return crimeRecordDAO.getTotalCrimeRecords();
    }
}
