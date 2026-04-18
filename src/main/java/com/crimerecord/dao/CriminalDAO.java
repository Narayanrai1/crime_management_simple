package com.crimerecord.dao;

import com.crimerecord.model.Criminal;
import com.crimerecord.util.FileManager;
import java.util.*;

public class CriminalDAO {
    
    private List<Criminal> criminals;
    
    public CriminalDAO() {
        this.criminals = FileManager.loadListFromFile(FileManager.getCriminalsFile());
    }
    
    public void addCriminal(Criminal criminal) {
        if (!criminals.stream().anyMatch(c -> c.getCriminalId().equals(criminal.getCriminalId()))) {
            criminals.add(criminal);
            saveChanges();
        }
    }
    
    public void removeCriminal(String criminalId) {
        criminals.removeIf(c -> c.getCriminalId().equals(criminalId));
        saveChanges();
    }
    
    public Criminal searchById(String criminalId) {
        return criminals.stream()
                .filter(c -> c.getCriminalId().equals(criminalId))
                .findFirst()
                .orElse(null);
    }
    
    public List<Criminal> searchByName(String firstName, String lastName) {
        return criminals.stream()
                .filter(c -> c.getFirstName().equalsIgnoreCase(firstName) &&
                           c.getLastName().equalsIgnoreCase(lastName))
                .toList();
    }
    
    public List<Criminal> getAllCriminals() {
        return new ArrayList<>(criminals);
    }
    
    public void updateCriminal(Criminal criminal) {
        for (int i = 0; i < criminals.size(); i++) {
            if (criminals.get(i).getCriminalId().equals(criminal.getCriminalId())) {
                criminals.set(i, criminal);
                saveChanges();
                return;
            }
        }
    }
    
    public void saveChanges() {
        FileManager.saveListToFile(criminals, FileManager.getCriminalsFile());
    }
    
    public List<Criminal> searchByStatus(String status) {
        return criminals.stream()
                .filter(c -> c.getStatus().equalsIgnoreCase(status))
                .toList();
    }
    
    public int getTotalCriminals() {
        return criminals.size();
    }
}
