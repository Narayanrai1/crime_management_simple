package com.crimerecord.service;

import com.crimerecord.model.Criminal;
import com.crimerecord.dao.CriminalDAO;
import com.crimerecord.util.IdGenerator;
import java.time.LocalDate;
import java.util.List;

public class CriminalService {
    
    private final CriminalDAO criminalDAO;
    
    public CriminalService() {
        this.criminalDAO = new CriminalDAO();
    }
    
    public String addCriminal(String firstName, String lastName, LocalDate dob, 
                             String gender, String address, String phone, String email, String status) {
        String criminalId = IdGenerator.generateCriminalId();
        Criminal criminal = new Criminal(criminalId, firstName, lastName, dob, gender, 
                                        address, phone, email, status, LocalDate.now());
        criminalDAO.addCriminal(criminal);
        return criminalId;
    }
    
    public List<Criminal> getAllCriminals() {
        return criminalDAO.getAllCriminals();
    }
    
    public Criminal getCriminalById(String criminalId) {
        return criminalDAO.searchById(criminalId);
    }
    
    public List<Criminal> searchCriminalByName(String firstName, String lastName) {
        return criminalDAO.searchByName(firstName, lastName);
    }
    
    public List<Criminal> getCriminalsByStatus(String status) {
        return criminalDAO.searchByStatus(status);
    }
    
    public boolean updateCriminal(Criminal criminal) {
        criminalDAO.updateCriminal(criminal);
        return true;
    }
    
    public boolean deleteCriminal(String criminalId) {
        criminalDAO.removeCriminal(criminalId);
        return true;
    }
    
    public int getTotalCriminals() {
        return criminalDAO.getTotalCriminals();
    }
}
