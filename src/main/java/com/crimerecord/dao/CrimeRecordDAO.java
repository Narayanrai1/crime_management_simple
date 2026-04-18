package com.crimerecord.dao;

import com.crimerecord.model.CrimeRecord;
import com.crimerecord.util.FileManager;
import java.util.*;

public class CrimeRecordDAO {
    
    private List<CrimeRecord> crimeRecords;
    
    public CrimeRecordDAO() {
        this.crimeRecords = FileManager.loadListFromFile(FileManager.getCrimeRecordsFile());
    }
    
    public void addCrimeRecord(CrimeRecord crimeRecord) {
        if (!crimeRecords.stream().anyMatch(r -> r.getRecordId().equals(crimeRecord.getRecordId()))) {
            crimeRecords.add(crimeRecord);
            saveChanges();
        }
    }
    
    public void removeCrimeRecord(String recordId) {
        crimeRecords.removeIf(r -> r.getRecordId().equals(recordId));
        saveChanges();
    }
    
    public CrimeRecord searchById(String recordId) {
        return crimeRecords.stream()
                .filter(r -> r.getRecordId().equals(recordId))
                .findFirst()
                .orElse(null);
    }
    
    public List<CrimeRecord> searchByCriminalId(String criminalId) {
        return crimeRecords.stream()
                .filter(r -> r.getCriminalId().equals(criminalId))
                .toList();
    }
    
    public List<CrimeRecord> searchByType(String crimeType) {
        return crimeRecords.stream()
                .filter(r -> r.getCrimeType().equalsIgnoreCase(crimeType))
                .toList();
    }
    
    public List<CrimeRecord> searchByStatus(String status) {
        return crimeRecords.stream()
                .filter(r -> r.getStatus().equalsIgnoreCase(status))
                .toList();
    }
    
    public List<CrimeRecord> getAllCrimeRecords() {
        return new ArrayList<>(crimeRecords);
    }
    
    public void updateCrimeRecord(CrimeRecord crimeRecord) {
        for (int i = 0; i < crimeRecords.size(); i++) {
            if (crimeRecords.get(i).getRecordId().equals(crimeRecord.getRecordId())) {
                crimeRecords.set(i, crimeRecord);
                saveChanges();
                return;
            }
        }
    }
    
    public void saveChanges() {
        FileManager.saveListToFile(crimeRecords, FileManager.getCrimeRecordsFile());
    }
    
    public int getTotalCrimeRecords() {
        return crimeRecords.size();
    }
    
    public List<CrimeRecord> searchBySeverity(String severity) {
        return crimeRecords.stream()
                .filter(r -> r.getSeverity().equalsIgnoreCase(severity))
                .toList();
    }
}
