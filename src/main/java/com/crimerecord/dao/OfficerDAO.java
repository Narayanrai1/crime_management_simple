package com.crimerecord.dao;

import com.crimerecord.model.Officer;
import com.crimerecord.util.FileManager;
import java.util.*;

public class OfficerDAO {
    
    private List<Officer> officers;
    
    public OfficerDAO() {
        this.officers = FileManager.loadListFromFile(FileManager.getOfficersFile());
    }
    
    public void addOfficer(Officer officer) {
        if (!officers.stream().anyMatch(o -> o.getOfficerId().equals(officer.getOfficerId()))) {
            officers.add(officer);
            saveChanges();
        }
    }
    
    public void removeOfficer(String officerId) {
        officers.removeIf(o -> o.getOfficerId().equals(officerId));
        saveChanges();
    }
    
    public Officer searchById(String officerId) {
        return officers.stream()
                .filter(o -> o.getOfficerId().equals(officerId))
                .findFirst()
                .orElse(null);
    }
    
    public List<Officer> searchByName(String firstName, String lastName) {
        return officers.stream()
                .filter(o -> o.getFirstName().equalsIgnoreCase(firstName) &&
                           o.getLastName().equalsIgnoreCase(lastName))
                .toList();
    }
    
    public List<Officer> getAllOfficers() {
        return new ArrayList<>(officers);
    }
    
    public void updateOfficer(Officer officer) {
        for (int i = 0; i < officers.size(); i++) {
            if (officers.get(i).getOfficerId().equals(officer.getOfficerId())) {
                officers.set(i, officer);
                saveChanges();
                return;
            }
        }
    }
    
    public void saveChanges() {
        FileManager.saveListToFile(officers, FileManager.getOfficersFile());
    }
    
    public List<Officer> searchByRank(String rank) {
        return officers.stream()
                .filter(o -> o.getRank().equalsIgnoreCase(rank))
                .toList();
    }
    
    public List<Officer> searchByDepartment(String department) {
        return officers.stream()
                .filter(o -> o.getDepartment().equalsIgnoreCase(department))
                .toList();
    }
    
    public int getTotalOfficers() {
        return officers.size();
    }
}
