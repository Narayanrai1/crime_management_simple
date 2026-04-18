package com.crimerecord.util;

import java.io.*;
import java.util.*;

public class FileManager {
    
    private static final String DATA_DIR = "data/";
    private static final String CRIMINALS_FILE = DATA_DIR + "criminals.dat";
    private static final String CRIME_RECORDS_FILE = DATA_DIR + "crimerecords.dat";
    private static final String EVIDENCE_FILE = DATA_DIR + "evidence.dat";
    private static final String OFFICERS_FILE = DATA_DIR + "officers.dat";
    
    static {
        createDataDirectory();
    }
    
    public static void createDataDirectory() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }
    
    // Save to serialized file
    public static <T> void saveListToFile(List<T> list, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(list);
            oos.flush();
        } catch (IOException e) {
            System.err.println("Error saving to file: " + filename);
            e.printStackTrace();
        }
    }
    
    // Load from serialized file
    @SuppressWarnings("unchecked")
    public static <T> List<T> loadListFromFile(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<T>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading from file: " + filename);
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    public static String getCriminalsFile() {
        return CRIMINALS_FILE;
    }
    
    public static String getCrimeRecordsFile() {
        return CRIME_RECORDS_FILE;
    }
    
    public static String getEvidenceFile() {
        return EVIDENCE_FILE;
    }
    
    public static String getOfficersFile() {
        return OFFICERS_FILE;
    }
}
