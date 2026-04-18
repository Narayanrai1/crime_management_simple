package com.crimerecord.ui;

import com.crimerecord.service.*;
import com.crimerecord.model.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class CrimeRecordManagementUI {
    
    private Scanner scanner;
    private CriminalService criminalService;
    private CrimeRecordService crimeRecordService;
    private EvidenceService evidenceService;
    private OfficerService officerService;
    private DateTimeFormatter dateFormatter;
    
    public CrimeRecordManagementUI() {
        this.scanner = new Scanner(System.in);
        this.criminalService = new CriminalService();
        this.crimeRecordService = new CrimeRecordService();
        this.evidenceService = new EvidenceService();
        this.officerService = new OfficerService();
        this.dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    }
    
    public void start() {
        displayWelcome();
        boolean running = true;
        
        while (running) {
            displayMainMenu();
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    manageCriminals();
                    break;
                case 2:
                    manageCrimeRecords();
                    break;
                case 3:
                    manageEvidence();
                    break;
                case 4:
                    manageOfficers();
                    break;
                case 5:
                    displayDashboard();
                    break;
                case 6:
                    running = false;
                    System.out.println("\n=== Thank you for using Crime Record Management System ===");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }
    
    private void displayWelcome() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  CRIME RECORD MANAGEMENT SYSTEM");
        System.out.println("=".repeat(60) + "\n");
    }
    
    private void displayMainMenu() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("MAIN MENU");
        System.out.println("-".repeat(40));
        System.out.println("1. Manage Criminals");
        System.out.println("2. Manage Crime Records");
        System.out.println("3. Manage Evidence");
        System.out.println("4. Manage Officers");
        System.out.println("5. View Dashboard");
        System.out.println("6. Exit");
        System.out.println("-".repeat(40));
        System.out.print("Enter your choice: ");
    }
    
    // ==================== CRIMINAL MANAGEMENT ====================
    
    private void manageCriminals() {
        boolean back = false;
        while (!back) {
            System.out.println("\n" + "-".repeat(40));
            System.out.println("CRIMINAL MANAGEMENT");
            System.out.println("-".repeat(40));
            System.out.println("1. Add Criminal");
            System.out.println("2. View All Criminals");
            System.out.println("3. Search Criminal by ID");
            System.out.println("4. Search Criminal by Name");
            System.out.println("5. Update Criminal");
            System.out.println("6. Delete Criminal");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    addCriminal();
                    break;
                case 2:
                    viewAllCriminals();
                    break;
                case 3:
                    searchCriminalById();
                    break;
                case 4:
                    searchCriminalByName();
                    break;
                case 5:
                    updateCriminal();
                    break;
                case 6:
                    deleteCriminal();
                    break;
                case 7:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    
    private void addCriminal() {
        System.out.println("\n--- Add New Criminal ---");
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();
        System.out.print("Date of Birth (yyyy-MM-dd): ");
        LocalDate dob = parseDate(scanner.nextLine());
        System.out.print("Gender: ");
        String gender = scanner.nextLine();
        System.out.print("Address: ");
        String address = scanner.nextLine();
        System.out.print("Phone Number: ");
        String phone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Status (ACTIVE/ARRESTED/DECEASED/RELEASED): ");
        String status = scanner.nextLine();
        
        String criminalId = criminalService.addCriminal(firstName, lastName, dob, gender, 
                                                       address, phone, email, status);
        System.out.println("✓ Criminal added successfully! ID: " + criminalId);
    }
    
    private void viewAllCriminals() {
        List<Criminal> criminals = criminalService.getAllCriminals();
        if (criminals.isEmpty()) {
            System.out.println("\nNo criminals in the system.");
            return;
        }
        
        System.out.println("\n" + "-".repeat(100));
        System.out.printf("%-12s %-15s %-15s %-15s %-10s %-15s %-10s\n",
                "Criminal ID", "First Name", "Last Name", "DOB", "Gender", "Status", "Phone");
        System.out.println("-".repeat(100));
        
        for (Criminal c : criminals) {
            System.out.printf("%-12s %-15s %-15s %-15s %-10s %-15s %-10s\n",
                    c.getCriminalId(), c.getFirstName(), c.getLastName(),
                    c.getDateOfBirth(), c.getGender(), c.getStatus(), c.getPhoneNumber());
        }
        System.out.println("-".repeat(100));
    }
    
    private void searchCriminalById() {
        System.out.print("\nEnter Criminal ID: ");
        String criminalId = scanner.nextLine();
        Criminal criminal = criminalService.getCriminalById(criminalId);
        
        if (criminal == null) {
            System.out.println("✗ Criminal not found.");
            return;
        }
        
        System.out.println("\n" + criminal);
    }
    
    private void searchCriminalByName() {
        System.out.print("\nEnter First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();
        
        List<Criminal> criminals = criminalService.searchCriminalByName(firstName, lastName);
        if (criminals.isEmpty()) {
            System.out.println("\n✗ No criminals found.");
            return;
        }
        
        System.out.println("\n" + "-".repeat(100));
        for (Criminal c : criminals) {
            System.out.println(c);
        }
        System.out.println("-".repeat(100));
    }
    
    private void updateCriminal() {
        System.out.print("\nEnter Criminal ID to update: ");
        String criminalId = scanner.nextLine();
        Criminal criminal = criminalService.getCriminalById(criminalId);
        
        if (criminal == null) {
            System.out.println("✗ Criminal not found.");
            return;
        }
        
        System.out.print("New Phone (or press Enter to skip): ");
        String phone = scanner.nextLine();
        if (!phone.isEmpty()) criminal.setPhoneNumber(phone);
        
        System.out.print("New Email (or press Enter to skip): ");
        String email = scanner.nextLine();
        if (!email.isEmpty()) criminal.setEmail(email);
        
        System.out.print("New Status (or press Enter to skip): ");
        String status = scanner.nextLine();
        if (!status.isEmpty()) criminal.setStatus(status);
        
        criminalService.updateCriminal(criminal);
        System.out.println("✓ Criminal updated successfully!");
    }
    
    private void deleteCriminal() {
        System.out.print("\nEnter Criminal ID to delete: ");
        String criminalId = scanner.nextLine();
        System.out.print("Are you sure? (yes/no): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("yes")) {
            criminalService.deleteCriminal(criminalId);
            System.out.println("✓ Criminal deleted successfully!");
        } else {
            System.out.println("✗ Deletion cancelled.");
        }
    }
    
    // ==================== CRIME RECORD MANAGEMENT ====================
    
    private void manageCrimeRecords() {
        boolean back = false;
        while (!back) {
            System.out.println("\n" + "-".repeat(40));
            System.out.println("CRIME RECORD MANAGEMENT");
            System.out.println("-".repeat(40));
            System.out.println("1. Add Crime Record");
            System.out.println("2. View All Crime Records");
            System.out.println("3. Search Record by ID");
            System.out.println("4. Search Records by Criminal ID");
            System.out.println("5. Search Records by Type");
            System.out.println("6. Search Records by Status");
            System.out.println("7. Update Crime Record");
            System.out.println("8. Delete Crime Record");
            System.out.println("9. Back to Main Menu");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    addCrimeRecord();
                    break;
                case 2:
                    viewAllCrimeRecords();
                    break;
                case 3:
                    searchCrimeRecordById();
                    break;
                case 4:
                    searchCrimeRecordByCriminalId();
                    break;
                case 5:
                    searchCrimeRecordByType();
                    break;
                case 6:
                    searchCrimeRecordByStatus();
                    break;
                case 7:
                    updateCrimeRecord();
                    break;
                case 8:
                    deleteCrimeRecord();
                    break;
                case 9:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    
    private void addCrimeRecord() {
        System.out.println("\n--- Add New Crime Record ---");
        System.out.print("Criminal ID: ");
        String criminalId = scanner.nextLine();
        System.out.print("Crime Type (Theft/Assault/Homicide/etc): ");
        String crimeType = scanner.nextLine();
        System.out.print("Description: ");
        String description = scanner.nextLine();
        System.out.print("Crime Date (yyyy-MM-dd): ");
        LocalDate crimeDate = parseDate(scanner.nextLine());
        System.out.print("Location: ");
        String location = scanner.nextLine();
        System.out.print("Severity (LOW/MEDIUM/HIGH/CRITICAL): ");
        String severity = scanner.nextLine();
        System.out.print("Status (OPEN/UNDER_INVESTIGATION/CLOSED/SOLVED): ");
        String status = scanner.nextLine();
        System.out.print("Investigating Officer ID: ");
        String officerId = scanner.nextLine();
        
        String recordId = crimeRecordService.addCrimeRecord(criminalId, crimeType, description,
                                                           crimeDate, location, severity, status, officerId);
        System.out.println("✓ Crime Record added successfully! ID: " + recordId);
    }
    
    private void viewAllCrimeRecords() {
        List<CrimeRecord> records = crimeRecordService.getAllCrimeRecords();
        if (records.isEmpty()) {
            System.out.println("\nNo crime records in the system.");
            return;
        }
        
        System.out.println("\n" + "-".repeat(120));
        System.out.printf("%-10s %-12s %-15s %-20s %-12s %-20s %-10s %-10s\n",
                "Record ID", "Criminal ID", "Crime Type", "Date", "Severity", "Location", "Status", "Officer");
        System.out.println("-".repeat(120));
        
        for (CrimeRecord r : records) {
            System.out.printf("%-10s %-12s %-15s %-20s %-12s %-20s %-10s %-10s\n",
                    r.getRecordId(), r.getCriminalId(), r.getCrimeType(),
                    r.getCrimeDate(), r.getSeverity(), r.getLocation(),
                    r.getStatus(), r.getInvestigatingOfficerId());
        }
        System.out.println("-".repeat(120));
    }
    
    private void searchCrimeRecordById() {
        System.out.print("\nEnter Record ID: ");
        String recordId = scanner.nextLine();
        CrimeRecord record = crimeRecordService.getCrimeRecordById(recordId);
        
        if (record == null) {
            System.out.println("✗ Record not found.");
            return;
        }
        
        System.out.println("\n" + record);
    }
    
    private void searchCrimeRecordByCriminalId() {
        System.out.print("\nEnter Criminal ID: ");
        String criminalId = scanner.nextLine();
        List<CrimeRecord> records = crimeRecordService.getCrimeRecordsByCriminalId(criminalId);
        
        if (records.isEmpty()) {
            System.out.println("✗ No records found for this criminal.");
            return;
        }
        
        System.out.println("\n" + "-".repeat(100));
        for (CrimeRecord r : records) {
            System.out.println(r);
        }
    }
    
    private void searchCrimeRecordByType() {
        System.out.print("\nEnter Crime Type: ");
        String crimeType = scanner.nextLine();
        List<CrimeRecord> records = crimeRecordService.getCrimeRecordsByType(crimeType);
        
        if (records.isEmpty()) {
            System.out.println("✗ No records found for this crime type.");
            return;
        }
        
        System.out.println("\n" + "-".repeat(100));
        for (CrimeRecord r : records) {
            System.out.println(r);
        }
    }
    
    private void searchCrimeRecordByStatus() {
        System.out.println("\nSelect Status:");
        System.out.println("1. OPEN");
        System.out.println("2. UNDER_INVESTIGATION");
        System.out.println("3. CLOSED");
        System.out.println("4. SOLVED");
        System.out.print("Enter choice: ");
        
        String[] statuses = {"", "OPEN", "UNDER_INVESTIGATION", "CLOSED", "SOLVED"};
        int choice = getIntInput();
        
        if (choice < 1 || choice > 4) {
            System.out.println("Invalid choice.");
            return;
        }
        
        List<CrimeRecord> records = crimeRecordService.getCrimeRecordsByStatus(statuses[choice]);
        
        if (records.isEmpty()) {
            System.out.println("\n✗ No records found with status: " + statuses[choice]);
            return;
        }
        
        System.out.println("\n" + "-".repeat(100));
        for (CrimeRecord r : records) {
            System.out.println(r);
        }
    }
    
    private void updateCrimeRecord() {
        System.out.print("\nEnter Record ID to update: ");
        String recordId = scanner.nextLine();
        CrimeRecord record = crimeRecordService.getCrimeRecordById(recordId);
        
        if (record == null) {
            System.out.println("✗ Record not found.");
            return;
        }
        
        System.out.print("New Status (or press Enter to skip): ");
        String status = scanner.nextLine();
        if (!status.isEmpty()) record.setStatus(status);
        
        System.out.print("New Severity (or press Enter to skip): ");
        String severity = scanner.nextLine();
        if (!severity.isEmpty()) record.setSeverity(severity);
        
        crimeRecordService.updateCrimeRecord(record);
        System.out.println("✓ Crime Record updated successfully!");
    }
    
    private void deleteCrimeRecord() {
        System.out.print("\nEnter Record ID to delete: ");
        String recordId = scanner.nextLine();
        System.out.print("Are you sure? (yes/no): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("yes")) {
            crimeRecordService.deleteCrimeRecord(recordId);
            System.out.println("✓ Crime Record deleted successfully!");
        } else {
            System.out.println("✗ Deletion cancelled.");
        }
    }
    
    // ==================== EVIDENCE MANAGEMENT ====================
    
    private void manageEvidence() {
        boolean back = false;
        while (!back) {
            System.out.println("\n" + "-".repeat(40));
            System.out.println("EVIDENCE MANAGEMENT");
            System.out.println("-".repeat(40));
            System.out.println("1. Add Evidence");
            System.out.println("2. View All Evidence");
            System.out.println("3. Search Evidence by ID");
            System.out.println("4. Search Evidence by Record ID");
            System.out.println("5. Update Evidence");
            System.out.println("6. Delete Evidence");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    addEvidence();
                    break;
                case 2:
                    viewAllEvidence();
                    break;
                case 3:
                    searchEvidenceById();
                    break;
                case 4:
                    searchEvidenceByRecordId();
                    break;
                case 5:
                    updateEvidence();
                    break;
                case 6:
                    deleteEvidence();
                    break;
                case 7:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    
    private void addEvidence() {
        System.out.println("\n--- Add New Evidence ---");
        System.out.print("Crime Record ID: ");
        String recordId = scanner.nextLine();
        System.out.print("Type (PHYSICAL/DOCUMENT/DIGITAL/WITNESS_STATEMENT): ");
        String type = scanner.nextLine();
        System.out.print("Description: ");
        String description = scanner.nextLine();
        System.out.print("Storage Location: ");
        String location = scanner.nextLine();
        System.out.print("Found Date (yyyy-MM-dd): ");
        LocalDate foundDate = parseDate(scanner.nextLine());
        System.out.print("Officer in Charge ID: ");
        String officerId = scanner.nextLine();
        System.out.print("Is Verified? (true/false): ");
        boolean isVerified = Boolean.parseBoolean(scanner.nextLine());
        System.out.print("Status (COLLECTED/ANALYZED/ARCHIVED): ");
        String status = scanner.nextLine();
        
        String evidenceId = evidenceService.addEvidence(recordId, type, description, location,
                                                       foundDate, officerId, isVerified, status);
        System.out.println("✓ Evidence added successfully! ID: " + evidenceId);
    }
    
    private void viewAllEvidence() {
        List<Evidence> evidences = evidenceService.getAllEvidence();
        if (evidences.isEmpty()) {
            System.out.println("\nNo evidence in the system.");
            return;
        }
        
        System.out.println("\n" + "-".repeat(120));
        System.out.printf("%-12s %-12s %-20s %-30s %-15s %-12s %-10s\n",
                "Evidence ID", "Record ID", "Type", "Description", "Status", "Verified", "Officer");
        System.out.println("-".repeat(120));
        
        for (Evidence e : evidences) {
            System.out.printf("%-12s %-12s %-20s %-30s %-15s %-12s %-10s\n",
                    e.getEvidenceId(), e.getRecordId(), e.getType(),
                    e.getDescription().length() > 30 ? e.getDescription().substring(0, 27) + "..." : e.getDescription(),
                    e.getStatus(), e.isVerified(), e.getOfficerInCharge());
        }
        System.out.println("-".repeat(120));
    }
    
    private void searchEvidenceById() {
        System.out.print("\nEnter Evidence ID: ");
        String evidenceId = scanner.nextLine();
        Evidence evidence = evidenceService.getEvidenceById(evidenceId);
        
        if (evidence == null) {
            System.out.println("✗ Evidence not found.");
            return;
        }
        
        System.out.println("\n" + evidence);
    }
    
    private void searchEvidenceByRecordId() {
        System.out.print("\nEnter Record ID: ");
        String recordId = scanner.nextLine();
        List<Evidence> evidences = evidenceService.getEvidenceByRecordId(recordId);
        
        if (evidences.isEmpty()) {
            System.out.println("\n✗ No evidence found for this record.");
            return;
        }
        
        System.out.println("\n" + "-".repeat(100));
        for (Evidence e : evidences) {
            System.out.println(e);
        }
    }
    
    private void updateEvidence() {
        System.out.print("\nEnter Evidence ID to update: ");
        String evidenceId = scanner.nextLine();
        Evidence evidence = evidenceService.getEvidenceById(evidenceId);
        
        if (evidence == null) {
            System.out.println("✗ Evidence not found.");
            return;
        }
        
        System.out.print("New Status (or press Enter to skip): ");
        String status = scanner.nextLine();
        if (!status.isEmpty()) evidence.setStatus(status);
        
        System.out.print("Mark as verified? (true/false or press Enter to skip): ");
        String verified = scanner.nextLine();
        if (!verified.isEmpty()) evidence.setVerified(Boolean.parseBoolean(verified));
        
        evidenceService.updateEvidence(evidence);
        System.out.println("✓ Evidence updated successfully!");
    }
    
    private void deleteEvidence() {
        System.out.print("\nEnter Evidence ID to delete: ");
        String evidenceId = scanner.nextLine();
        System.out.print("Are you sure? (yes/no): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("yes")) {
            evidenceService.deleteEvidence(evidenceId);
            System.out.println("✓ Evidence deleted successfully!");
        } else {
            System.out.println("✗ Deletion cancelled.");
        }
    }
    
    // ==================== OFFICER MANAGEMENT ====================
    
    private void manageOfficers() {
        boolean back = false;
        while (!back) {
            System.out.println("\n" + "-".repeat(40));
            System.out.println("OFFICER MANAGEMENT");
            System.out.println("-".repeat(40));
            System.out.println("1. Add Officer");
            System.out.println("2. View All Officers");
            System.out.println("3. Search Officer by ID");
            System.out.println("4. Search Officer by Name");
            System.out.println("5. Search Officers by Rank");
            System.out.println("6. Update Officer");
            System.out.println("7. Delete Officer");
            System.out.println("8. Back to Main Menu");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    addOfficer();
                    break;
                case 2:
                    viewAllOfficers();
                    break;
                case 3:
                    searchOfficerById();
                    break;
                case 4:
                    searchOfficerByName();
                    break;
                case 5:
                    searchOfficerByRank();
                    break;
                case 6:
                    updateOfficer();
                    break;
                case 7:
                    deleteOfficer();
                    break;
                case 8:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    
    private void addOfficer() {
        System.out.println("\n--- Add New Officer ---");
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();
        System.out.print("Badge Number: ");
        String badgeNumber = scanner.nextLine();
        System.out.print("Rank (CONSTABLE/SERGEANT/INSPECTOR/COMMISSIONER): ");
        String rank = scanner.nextLine();
        System.out.print("Department: ");
        String department = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Join Date (yyyy-MM-dd): ");
        LocalDate joinDate = parseDate(scanner.nextLine());
        System.out.print("Status (ACTIVE/ON_LEAVE/RETIRED): ");
        String status = scanner.nextLine();
        
        String officerId = officerService.addOfficer(firstName, lastName, badgeNumber, rank,
                                                    department, phone, email, joinDate, status);
        System.out.println("✓ Officer added successfully! ID: " + officerId);
    }
    
    private void viewAllOfficers() {
        List<Officer> officers = officerService.getAllOfficers();
        if (officers.isEmpty()) {
            System.out.println("\nNo officers in the system.");
            return;
        }
        
        System.out.println("\n" + "-".repeat(120));
        System.out.printf("%-10s %-15s %-15s %-12s %-15s %-15s %-10s %-12s\n",
                "Officer ID", "First Name", "Last Name", "Badge", "Rank", "Department", "Status", "Phone");
        System.out.println("-".repeat(120));
        
        for (Officer o : officers) {
            System.out.printf("%-10s %-15s %-15s %-12s %-15s %-15s %-10s %-12s\n",
                    o.getOfficerId(), o.getFirstName(), o.getLastName(),
                    o.getBadgeNumber(), o.getRank(), o.getDepartment(), o.getStatus(), o.getPhoneNumber());
        }
        System.out.println("-".repeat(120));
    }
    
    private void searchOfficerById() {
        System.out.print("\nEnter Officer ID: ");
        String officerId = scanner.nextLine();
        Officer officer = officerService.getOfficerById(officerId);
        
        if (officer == null) {
            System.out.println("✗ Officer not found.");
            return;
        }
        
        System.out.println("\n" + officer);
    }
    
    private void searchOfficerByName() {
        System.out.print("\nEnter First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();
        
        List<Officer> officers = officerService.searchOfficerByName(firstName, lastName);
        if (officers.isEmpty()) {
            System.out.println("\n✗ No officers found.");
            return;
        }
        
        System.out.println("\n" + "-".repeat(100));
        for (Officer o : officers) {
            System.out.println(o);
        }
    }
    
    private void searchOfficerByRank() {
        System.out.print("\nEnter Rank: ");
        String rank = scanner.nextLine();
        List<Officer> officers = officerService.getOfficersByRank(rank);
        
        if (officers.isEmpty()) {
            System.out.println("\n✗ No officers found with rank: " + rank);
            return;
        }
        
        System.out.println("\n" + "-".repeat(100));
        for (Officer o : officers) {
            System.out.println(o);
        }
    }
    
    private void updateOfficer() {
        System.out.print("\nEnter Officer ID to update: ");
        String officerId = scanner.nextLine();
        Officer officer = officerService.getOfficerById(officerId);
        
        if (officer == null) {
            System.out.println("✗ Officer not found.");
            return;
        }
        
        System.out.print("New Phone (or press Enter to skip): ");
        String phone = scanner.nextLine();
        if (!phone.isEmpty()) officer.setPhoneNumber(phone);
        
        System.out.print("New Status (or press Enter to skip): ");
        String status = scanner.nextLine();
        if (!status.isEmpty()) officer.setStatus(status);
        
        officerService.updateOfficer(officer);
        System.out.println("✓ Officer updated successfully!");
    }
    
    private void deleteOfficer() {
        System.out.print("\nEnter Officer ID to delete: ");
        String officerId = scanner.nextLine();
        System.out.print("Are you sure? (yes/no): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("yes")) {
            officerService.deleteOfficer(officerId);
            System.out.println("✓ Officer deleted successfully!");
        } else {
            System.out.println("✗ Deletion cancelled.");
        }
    }
    
    // ==================== DASHBOARD ====================
    
    private void displayDashboard() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  SYSTEM DASHBOARD");
        System.out.println("=".repeat(60));
        
        int totalCriminals = criminalService.getTotalCriminals();
        int totalRecords = crimeRecordService.getTotalCrimeRecords();
        int totalEvidence = evidenceService.getTotalEvidence();
        int totalOfficers = officerService.getTotalOfficers();
        
        System.out.println("\nSystem Statistics:");
        System.out.println("-".repeat(60));
        System.out.println("Total Criminals in System:       " + totalCriminals);
        System.out.println("Total Crime Records:             " + totalRecords);
        System.out.println("Total Evidence Items:            " + totalEvidence);
        System.out.println("Total Police Officers:           " + totalOfficers);
        System.out.println("-".repeat(60));
        
        if (totalRecords > 0) {
            List<CrimeRecord> openCases = crimeRecordService.getCrimeRecordsByStatus("OPEN");
            List<CrimeRecord> solvedCases = crimeRecordService.getCrimeRecordsByStatus("SOLVED");
            
            System.out.println("\nCase Statistics:");
            System.out.println("-".repeat(60));
            System.out.println("Open Cases:                      " + openCases.size());
            System.out.println("Solved Cases:                    " + solvedCases.size());
            System.out.println("-".repeat(60));
        }
        
        System.out.println("\nPress ENTER to go back...");
        scanner.nextLine();
    }
    
    // ==================== UTILITY METHODS ====================
    
    private int getIntInput() {
        try {
            int value = Integer.parseInt(scanner.nextLine());
            return value;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private LocalDate parseDate(String dateString) {
        try {
            return LocalDate.parse(dateString, dateFormatter);
        } catch (Exception e) {
            System.out.println("Invalid date format! Using today's date.");
            return LocalDate.now();
        }
    }
}
