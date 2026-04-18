package com.crimerecord.util;

import java.util.List;

/**
 * Generates unique IDs by scanning existing data to find the highest counter.
 * This ensures IDs are never duplicated even after application restarts.
 */
public class IdGenerator {
    
    private static int criminalCounter = 1000;
    private static int crimeRecordCounter = 5000;
    private static int evidenceCounter = 3000;
    private static int officerCounter = 2000;
    private static boolean initialized = false;
    
    /**
     * Initialize counters from existing data files to avoid duplicate IDs.
     * Must be called once at application startup after data is loadable.
     */
    public static synchronized void initializeFromExistingData() {
        if (initialized) return;
        
        try {
            // Scan criminals
            List<Object> criminals = FileManager.loadListFromFile(FileManager.getCriminalsFile());
            for (Object obj : criminals) {
                try {
                    java.lang.reflect.Method m = obj.getClass().getMethod("getCriminalId");
                    String id = (String) m.invoke(obj);
                    if (id != null && id.startsWith("CRIM")) {
                        int num = Integer.parseInt(id.substring(4));
                        if (num > criminalCounter) criminalCounter = num;
                    }
                } catch (Exception e) { /* skip */ }
            }
            
            // Scan crime records
            List<Object> records = FileManager.loadListFromFile(FileManager.getCrimeRecordsFile());
            for (Object obj : records) {
                try {
                    java.lang.reflect.Method m = obj.getClass().getMethod("getRecordId");
                    String id = (String) m.invoke(obj);
                    if (id != null && id.startsWith("REC")) {
                        int num = Integer.parseInt(id.substring(3));
                        if (num > crimeRecordCounter) crimeRecordCounter = num;
                    }
                } catch (Exception e) { /* skip */ }
            }
            
            // Scan evidence
            List<Object> evidences = FileManager.loadListFromFile(FileManager.getEvidenceFile());
            for (Object obj : evidences) {
                try {
                    java.lang.reflect.Method m = obj.getClass().getMethod("getEvidenceId");
                    String id = (String) m.invoke(obj);
                    if (id != null && id.startsWith("EVI")) {
                        int num = Integer.parseInt(id.substring(3));
                        if (num > evidenceCounter) evidenceCounter = num;
                    }
                } catch (Exception e) { /* skip */ }
            }
            
            // Scan officers
            List<Object> officers = FileManager.loadListFromFile(FileManager.getOfficersFile());
            for (Object obj : officers) {
                try {
                    java.lang.reflect.Method m = obj.getClass().getMethod("getOfficerId");
                    String id = (String) m.invoke(obj);
                    if (id != null && id.startsWith("OFF")) {
                        int num = Integer.parseInt(id.substring(3));
                        if (num > officerCounter) officerCounter = num;
                    }
                } catch (Exception e) { /* skip */ }
            }
            
        } catch (Exception e) {
            System.err.println("Warning: Could not fully initialize ID counters from data: " + e.getMessage());
        }
        
        initialized = true;
        System.out.println("[IdGenerator] Counters initialized - Criminal:" + criminalCounter 
            + " Record:" + crimeRecordCounter + " Evidence:" + evidenceCounter + " Officer:" + officerCounter);
    }
    
    public synchronized static String generateCriminalId() {
        if (!initialized) initializeFromExistingData();
        return "CRIM" + (++criminalCounter);
    }
    
    public synchronized static String generateCrimeRecordId() {
        if (!initialized) initializeFromExistingData();
        return "REC" + (++crimeRecordCounter);
    }
    
    public synchronized static String generateEvidenceId() {
        if (!initialized) initializeFromExistingData();
        return "EVI" + (++evidenceCounter);
    }
    
    public synchronized static String generateOfficerId() {
        if (!initialized) initializeFromExistingData();
        return "OFF" + (++officerCounter);
    }
}
