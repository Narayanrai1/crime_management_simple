# Complete Java Files Reference

## All Java Source Files in the Project

### 📌 ENTRY POINT (1 File)

#### Main.java
```
Location: src/main/java/com/crimerecord/Main.java
Purpose: Application launcher
Size: ~15 lines
Contains: public static void main() method
Imports: CrimeRecordManagementUI
Functionality: Initializes and starts the UI
```

---

### 📦 MODEL CLASSES (4 Files)

#### Criminal.java
```
Location: src/main/java/com/crimerecord/model/Criminal.java
Purpose: Entity class representing a criminal
Size: ~110 lines
Implements: Serializable interface
Fields:
  - criminalId (String) - Unique identifier
  - firstName (String)
  - lastName (String)
  - dateOfBirth (LocalDate)
  - gender (String)
  - address (String)
  - phoneNumber (String)
  - email (String)
  - status (String) - ACTIVE, ARRESTED, DECEASED, RELEASED
  - recordDate (LocalDate)
Methods: Getters, setters, toString()
```

#### CrimeRecord.java
```
Location: src/main/java/com/crimerecord/model/CrimeRecord.java
Purpose: Entity class representing a crime incident
Size: ~130 lines
Implements: Serializable interface
Fields:
  - recordId (String) - Unique identifier
  - criminalId (String) - Reference to Criminal
  - crimeType (String)
  - description (String)
  - crimeDate (LocalDate)
  - location (String)
  - severity (String) - LOW, MEDIUM, HIGH, CRITICAL
  - status (String) - OPEN, UNDER_INVESTIGATION, CLOSED, SOLVED
  - investigatingOfficerId (String) - Reference to Officer
  - dateCreated (LocalDateTime)
  - dateModified (LocalDateTime)
Methods: Getters, setters, toString()
```

#### Evidence.java
```
Location: src/main/java/com/crimerecord/model/Evidence.java
Purpose: Entity class representing evidence
Size: ~110 lines
Implements: Serializable interface
Fields:
  - evidenceId (String) - Unique identifier
  - recordId (String) - Reference to CrimeRecord
  - type (String) - PHYSICAL, DOCUMENT, DIGITAL, WITNESS_STATEMENT
  - description (String)
  - location (String) - Storage location
  - foundDate (LocalDate)
  - officerInCharge (String) - Reference to Officer
  - isVerified (boolean)
  - status (String) - COLLECTED, ANALYZED, ARCHIVED
Methods: Getters, setters, toString()
```

#### Officer.java
```
Location: src/main/java/com/crimerecord/model/Officer.java
Purpose: Entity class representing a police officer
Size: ~120 lines
Implements: Serializable interface
Fields:
  - officerId (String) - Unique identifier
  - firstName (String)
  - lastName (String)
  - badgeNumber (String)
  - rank (String) - CONSTABLE, SERGEANT, INSPECTOR, COMMISSIONER
  - department (String)
  - phoneNumber (String)
  - email (String)
  - joinDate (LocalDate)
  - status (String) - ACTIVE, ON_LEAVE, RETIRED
Methods: Getters, setters, getFullName(), toString()
```

---

### 🏗️ DATA ACCESS LAYER - DAO (4 Files)

#### CriminalDAO.java
```
Location: src/main/java/com/crimerecord/dao/CriminalDAO.java
Purpose: Data access object for Criminal entity
Size: ~60 lines
Pattern: Data Access Object pattern
Key Methods:
  - addCriminal(Criminal) - Create
  - getAllCriminals() - Read all
  - searchById(String) - Read single
  - searchByName(String, String) - Search
  - searchByStatus(String) - Filter
  - updateCriminal(Criminal) - Update
  - removeCriminal(String) - Delete
  - getTotalCriminals() - Count
  - saveChanges() - Persistence
Persistence: Uses FileManager
Data Structure: List<Criminal>
```

#### CrimeRecordDAO.java
```
Location: src/main/java/com/crimerecord/dao/CrimeRecordDAO.java
Purpose: Data access object for CrimeRecord entity
Size: ~70 lines
Pattern: Data Access Object pattern
Key Methods:
  - addCrimeRecord(CrimeRecord) - Create
  - getAllCrimeRecords() - Read all
  - searchById(String) - Read single
  - searchByCriminalId(String) - Filter
  - searchByType(String) - Filter
  - searchByStatus(String) - Filter
  - searchBySeverity(String) - Filter
  - updateCrimeRecord(CrimeRecord) - Update
  - removeCrimeRecord(String) - Delete
  - getTotalCrimeRecords() - Count
Persistence: Uses FileManager
Data Structure: List<CrimeRecord>
```

#### EvidenceDAO.java
```
Location: src/main/java/com/crimerecord/dao/EvidenceDAO.java
Purpose: Data access object for Evidence entity
Size: ~70 lines
Pattern: Data Access Object pattern
Key Methods:
  - addEvidence(Evidence) - Create
  - getAllEvidence() - Read all
  - searchById(String) - Read single
  - searchByRecordId(String) - Filter
  - searchByType(String) - Filter
  - searchByVerificationStatus(boolean) - Filter
  - updateEvidence(Evidence) - Update
  - removeEvidence(String) - Delete
  - getTotalEvidence() - Count
Persistence: Uses FileManager
Data Structure: List<Evidence>
```

#### OfficerDAO.java
```
Location: src/main/java/com/crimerecord/dao/OfficerDAO.java
Purpose: Data access object for Officer entity
Size: ~70 lines
Pattern: Data Access Object pattern
Key Methods:
  - addOfficer(Officer) - Create
  - getAllOfficers() - Read all
  - searchById(String) - Read single
  - searchByName(String, String) - Search
  - searchByRank(String) - Filter
  - searchByDepartment(String) - Filter
  - updateOfficer(Officer) - Update
  - removeOfficer(String) - Delete
  - getTotalOfficers() - Count
Persistence: Uses FileManager
Data Structure: List<Officer>
```

---

### 🎯 SERVICE LAYER (4 Files)

#### CriminalService.java
```
Location: src/main/java/com/crimerecord/service/CriminalService.java
Purpose: Business logic for Criminal operations
Size: ~50 lines
Dependency: CriminalDAO
Key Methods:
  - addCriminal(...) - Add new criminal with ID generation
  - getAllCriminals() - Get all records
  - getCriminalById(String) - Get single record
  - searchCriminalByName(String, String) - Search
  - getCriminalsByStatus(String) - Filter by status
  - updateCriminal(Criminal) - Update record
  - deleteCriminal(String) - Delete record
  - getTotalCriminals() - Get count
Responsibilities:
  - ID generation
  - Business logic validation
  - DAO coordination
```

#### CrimeRecordService.java
```
Location: src/main/java/com/crimerecord/service/CrimeRecordService.java
Purpose: Business logic for CrimeRecord operations
Size: ~60 lines
Dependency: CrimeRecordDAO
Key Methods:
  - addCrimeRecord(...) - Add new record with ID generation
  - getAllCrimeRecords() - Get all records
  - getCrimeRecordById(String) - Get single record
  - getCrimeRecordsByCriminalId(String) - Get by criminal
  - getCrimeRecordsByType(String) - Get by type
  - getCrimeRecordsByStatus(String) - Get by status
  - getCrimeRecordsBySeverity(String) - Get by severity
  - updateCrimeRecord(CrimeRecord) - Update record
  - deleteCrimeRecord(String) - Delete record
  - getTotalCrimeRecords() - Get count
Responsibilities:
  - ID generation
  - Timestamp management
  - Status tracking
```

#### EvidenceService.java
```
Location: src/main/java/com/crimerecord/service/EvidenceService.java
Purpose: Business logic for Evidence operations
Size: ~50 lines
Dependency: EvidenceDAO
Key Methods:
  - addEvidence(...) - Add new evidence with ID generation
  - getAllEvidence() - Get all items
  - getEvidenceById(String) - Get single item
  - getEvidenceByRecordId(String) - Get by record
  - getEvidenceByType(String) - Get by type
  - getVerifiedEvidence(boolean) - Get by verification
  - updateEvidence(Evidence) - Update item
  - deleteEvidence(String) - Delete item
  - getTotalEvidence() - Get count
Responsibilities:
  - ID generation
  - Evidence tracking
  - Verification management
```

#### OfficerService.java
```
Location: src/main/java/com/crimerecord/service/OfficerService.java
Purpose: Business logic for Officer operations
Size: ~55 lines
Dependency: OfficerDAO
Key Methods:
  - addOfficer(...) - Add new officer with ID generation
  - getAllOfficers() - Get all officers
  - getOfficerById(String) - Get single officer
  - searchOfficerByName(String, String) - Search
  - getOfficersByRank(String) - Get by rank
  - getOfficersByDepartment(String) - Get by dept
  - updateOfficer(Officer) - Update officer
  - deleteOfficer(String) - Delete officer
  - getTotalOfficers() - Get count
Responsibilities:
  - ID generation
  - Officer directory
  - Rank/Department tracking
```

---

### 🎨 USER INTERFACE (1 File)

#### CrimeRecordManagementUI.java
```
Location: src/main/java/com/crimerecord/ui/CrimeRecordManagementUI.java
Purpose: Interactive command-line user interface
Size: ~1000+ lines
Pattern: View/Controller in MVC
Key Components:
  
  Service Layers:
    - CriminalService
    - CrimeRecordService
    - EvidenceService
    - OfficerService
  
  Menu Methods:
    - displayMainMenu()
    - manageCriminals()
    - manageCrimeRecords()
    - manageEvidence()
    - manageOfficers()
    - displayDashboard()
  
  Criminal Operations:
    - addCriminal()
    - viewAllCriminals()
    - searchCriminalById()
    - searchCriminalByName()
    - updateCriminal()
    - deleteCriminal()
  
  Crime Record Operations:
    - addCrimeRecord()
    - viewAllCrimeRecords()
    - searchCrimeRecordById()
    - searchCrimeRecordByCriminalId()
    - searchCrimeRecordByType()
    - searchCrimeRecordByStatus()
    - updateCrimeRecord()
    - deleteCrimeRecord()
  
  Evidence Operations:
    - addEvidence()
    - viewAllEvidence()
    - searchEvidenceById()
    - searchEvidenceByRecordId()
    - updateEvidence()
    - deleteEvidence()
  
  Officer Operations:
    - addOfficer()
    - viewAllOfficers()
    - searchOfficerById()
    - searchOfficerByName()
    - searchOfficerByRank()
    - updateOfficer()
    - deleteOfficer()
  
  Utility Methods:
    - getIntInput()
    - parseDate(String)
    - displayWelcome()
    - displayDashboard()

Features:
  - Formatted tables for display
  - Input validation
  - Error messages
  - Confirmation dialogs
  - Menu-driven navigation
```

---

### 🔧 UTILITY CLASSES (2 Files)

#### FileManager.java
```
Location: src/main/java/com/crimerecord/util/FileManager.java
Purpose: File I/O and serialization operations
Size: ~40 lines
Key Methods:
  - createDataDirectory() - Create data/ folder
  - saveListToFile(List<T>, String) - Generic save
  - loadListFromFile(String) - Generic load
  - getCriminalsFile() - Return file path
  - getCrimeRecordsFile() - Return file path
  - getEvidenceFile() - Return file path
  - getOfficersFile() - Return file path
Features:
  - Generic type-safe operations
  - Exception handling
  - Directory creation
  - File persistence
Serialization:
  - Uses ObjectOutputStream for saving
  - Uses ObjectInputStream for loading
  - Binary format (.dat files)
```

#### IdGenerator.java
```
Location: src/main/java/com/crimerecord/util/IdGenerator.java
Purpose: Unique ID generation for all entities
Size: ~15 lines
Key Methods:
  - generateCriminalId() - Generate CRIM IDs
  - generateCrimeRecordId() - Generate REC IDs
  - generateEvidenceId() - Generate EVI IDs
  - generateOfficerId() - Generate OFF IDs
Synchronization:
  - All methods synchronized
  - Thread-safe counter increments
  - Prevents ID collisions
ID Formats:
  - Criminals: CRIM1001, CRIM1002, ...
  - Records: REC5001, REC5002, ...
  - Evidence: EVI3001, EVI3002, ...
  - Officers: OFF2001, OFF2002, ...
```

---

## 📊 SUMMARY TABLE

| Category | Files | Purpose |
|----------|-------|---------|
| Entry Point | 1 | Main application launcher |
| Model | 4 | Entity/Data classes |
| DAO | 4 | Data persistence layer |
| Service | 4 | Business logic layer |
| UI | 1 | User interface |
| Utility | 2 | Helper utilities |
| **TOTAL** | **16** | **Complete application** |

---

## 🔄 DEPENDENCIES GRAPH

```
Main.java
    ↓
CrimeRecordManagementUI
    ├── CriminalService
    │   └── CriminalDAO
    │       └── FileManager
    ├── CrimeRecordService
    │   └── CrimeRecordDAO
    │       └── FileManager
    ├── EvidenceService
    │   └── EvidenceDAO
    │       └── FileManager
    └── OfficerService
        └── OfficerDAO
            └── FileManager

IdGenerator (Used by all Services)
FileManager (Used by all DAOs)
```

---

## 📝 CODE METRICS

| Metric | Count |
|--------|-------|
| Total Classes | 16 |
| Total Methods | 150+ |
| Total Lines of Code | 2,500+ |
| Model Methods | 40 |
| DAO Methods | 60 |
| Service Methods | 50 |
| UI Methods | 80+ |
| Utility Methods | 10 |

---

## ✅ COMPILATION ORDER

The files should be compiled in this order (automatically handled by compile.bat):

1. Model classes (No dependencies)
2. Utility classes (ID Generator and FileManager)
3. DAO classes (Depend on Models and FileManager)
4. Service classes (Depend on DAO classes)
5. UI class (Depends on Service classes)
6. Main class (Depends on UI class)

---

## 🎯 RELATIONSHIPS & CONNECTIONS

### Criminal-Related Classes
- Criminal.java (Model)
- CriminalDAO.java (Data Access)
- CriminalService.java (Business Logic)
- Referenced in UI: manageCriminals() method

### Crime Record-Related Classes
- CrimeRecord.java (Model)
- CrimeRecordDAO.java (Data Access)
- CrimeRecordService.java (Business Logic)
- References Criminal via criminalId FK
- References Officer via investigatingOfficerId FK

### Evidence-Related Classes
- Evidence.java (Model)
- EvidenceDAO.java (Data Access)
- EvidenceService.java (Business Logic)
- References CrimeRecord via recordId FK
- References Officer via officerInCharge FK

### Officer-Related Classes
- Officer.java (Model)
- OfficerDAO.java (Data Access)
- OfficerService.java (Business Logic)
- Referenced by CrimeRecord and Evidence

---

## 🔍 KEY IMPLEMENTATION DETAILS

### Generic Types
- Uses List<T> for type-safe collections
- FileManager uses generic <T> methods

### Lambda Expressions
- Stream API for filtering
- List.stream().filter().toList()

### Date/Time
- LocalDate for dates
- LocalDateTime for timestamps
- DateTimeFormatter for parsing

### Exceptions
- Try-catch for file operations
- Graceful error handling
- No propagation of checked exceptions

### Serialization
- All models implement Serializable
- ObjectOutputStream/ObjectInputStream used
- Binary format for efficiency

---

This is your complete Java project reference guide!

**Last Updated**: March 30, 2025
**Total Classes**: 16
**Total Lines**: 2,500+
**Status**: ✅ COMPLETE & COMPILED
