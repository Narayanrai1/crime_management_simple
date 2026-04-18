package com.crimerecord.dao;

import com.crimerecord.model.Evidence;
import com.crimerecord.util.FileManager;
import java.util.*;

public class EvidenceDAO {
    
    private List<Evidence> evidenceList;
    
    public EvidenceDAO() {
        this.evidenceList = FileManager.loadListFromFile(FileManager.getEvidenceFile());
    }
    
    public void addEvidence(Evidence evidence) {
        if (!evidenceList.stream().anyMatch(e -> e.getEvidenceId().equals(evidence.getEvidenceId()))) {
            evidenceList.add(evidence);
            saveChanges();
        }
    }
    
    public void removeEvidence(String evidenceId) {
        evidenceList.removeIf(e -> e.getEvidenceId().equals(evidenceId));
        saveChanges();
    }
    
    public Evidence searchById(String evidenceId) {
        return evidenceList.stream()
                .filter(e -> e.getEvidenceId().equals(evidenceId))
                .findFirst()
                .orElse(null);
    }
    
    public List<Evidence> searchByRecordId(String recordId) {
        return evidenceList.stream()
                .filter(e -> e.getRecordId().equals(recordId))
                .toList();
    }
    
    public List<Evidence> searchByType(String type) {
        return evidenceList.stream()
                .filter(e -> e.getType().equalsIgnoreCase(type))
                .toList();
    }
    
    public List<Evidence> getAllEvidence() {
        return new ArrayList<>(evidenceList);
    }
    
    public void updateEvidence(Evidence evidence) {
        for (int i = 0; i < evidenceList.size(); i++) {
            if (evidenceList.get(i).getEvidenceId().equals(evidence.getEvidenceId())) {
                evidenceList.set(i, evidence);
                saveChanges();
                return;
            }
        }
    }
    
    public void saveChanges() {
        FileManager.saveListToFile(evidenceList, FileManager.getEvidenceFile());
    }
    
    public List<Evidence> searchByVerificationStatus(boolean isVerified) {
        return evidenceList.stream()
                .filter(e -> e.isVerified() == isVerified)
                .toList();
    }
    
    public int getTotalEvidence() {
        return evidenceList.size();
    }
}
