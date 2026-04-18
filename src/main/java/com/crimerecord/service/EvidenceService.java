package com.crimerecord.service;

import com.crimerecord.model.Evidence;
import com.crimerecord.dao.EvidenceDAO;
import com.crimerecord.util.IdGenerator;
import java.time.LocalDate;
import java.util.List;

public class EvidenceService {
    
    private final EvidenceDAO evidenceDAO;
    
    public EvidenceService() {
        this.evidenceDAO = new EvidenceDAO();
    }
    
    public String addEvidence(String recordId, String type, String description,
                             String location, LocalDate foundDate, String officerId,
                             boolean isVerified, String status) {
        String evidenceId = IdGenerator.generateEvidenceId();
        Evidence evidence = new Evidence(evidenceId, recordId, type, description,
                                       location, foundDate, officerId, isVerified, status);
        evidenceDAO.addEvidence(evidence);
        return evidenceId;
    }
    
    public List<Evidence> getAllEvidence() {
        return evidenceDAO.getAllEvidence();
    }
    
    public Evidence getEvidenceById(String evidenceId) {
        return evidenceDAO.searchById(evidenceId);
    }
    
    public List<Evidence> getEvidenceByRecordId(String recordId) {
        return evidenceDAO.searchByRecordId(recordId);
    }
    
    public List<Evidence> getEvidenceByType(String type) {
        return evidenceDAO.searchByType(type);
    }
    
    public List<Evidence> getVerifiedEvidence(boolean verified) {
        return evidenceDAO.searchByVerificationStatus(verified);
    }
    
    public boolean updateEvidence(Evidence evidence) {
        evidenceDAO.updateEvidence(evidence);
        return true;
    }
    
    public boolean deleteEvidence(String evidenceId) {
        evidenceDAO.removeEvidence(evidenceId);
        return true;
    }
    
    public int getTotalEvidence() {
        return evidenceDAO.getTotalEvidence();
    }
}
