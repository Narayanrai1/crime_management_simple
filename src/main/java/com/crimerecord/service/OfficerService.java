package com.crimerecord.service;

import com.crimerecord.model.Officer;
import com.crimerecord.dao.OfficerDAO;
import com.crimerecord.util.IdGenerator;
import java.time.LocalDate;
import java.util.List;

public class OfficerService {
    
    private final OfficerDAO officerDAO;
    
    public OfficerService() {
        this.officerDAO = new OfficerDAO();
    }
    
    public String addOfficer(String firstName, String lastName, String badgeNumber,
                           String rank, String department, String phone, String email,
                           LocalDate joinDate, String status) {
        String officerId = IdGenerator.generateOfficerId();
        Officer officer = new Officer(officerId, firstName, lastName, badgeNumber, rank,
                                     department, phone, email, joinDate, status);
        officerDAO.addOfficer(officer);
        return officerId;
    }
    
    public List<Officer> getAllOfficers() {
        return officerDAO.getAllOfficers();
    }
    
    public Officer getOfficerById(String officerId) {
        return officerDAO.searchById(officerId);
    }
    
    public List<Officer> searchOfficerByName(String firstName, String lastName) {
        return officerDAO.searchByName(firstName, lastName);
    }
    
    public List<Officer> getOfficersByRank(String rank) {
        return officerDAO.searchByRank(rank);
    }
    
    public List<Officer> getOfficersByDepartment(String department) {
        return officerDAO.searchByDepartment(department);
    }
    
    public boolean updateOfficer(Officer officer) {
        officerDAO.updateOfficer(officer);
        return true;
    }
    
    public boolean deleteOfficer(String officerId) {
        officerDAO.removeOfficer(officerId);
        return true;
    }
    
    public int getTotalOfficers() {
        return officerDAO.getTotalOfficers();
    }
}
