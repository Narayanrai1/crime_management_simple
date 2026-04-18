# Crime Record Management System

## Project Overview

A comprehensive Java-based Crime Record Management System designed for police departments and law enforcement agencies to manage criminal records, crime incidents, evidence, and officer information.

## Features

### 1. Criminal Management
- Add new criminal records with personal details
- Search criminals by ID or name
- Update criminal information
- Delete criminal records
- View complete criminal history with status tracking

### 2. Crime Record Management
- Create crime records linked to criminals
- Track crime type, date, location, and severity
- Search records by type, status, or severity level
- Update crime status (OPEN, UNDER_INVESTIGATION, CLOSED, SOLVED)
- Assign investigating officers to cases

### 3. Evidence Management
- Add evidence items to crime records
- Track evidence type (PHYSICAL, DOCUMENT, DIGITAL, WITNESS_STATEMENT)
- Monitor evidence verification status
- Search evidence by record or type
- Track evidence storage location

### 4. Officer Management
- Manage police officer records
- Track officer rank, department, and assignment
- Search officers by rank or department
- Update officer information
- Maintain officer status (ACTIVE, ON_LEAVE, RETIRED)

### 5. Dashboard
- View system statistics
- Monitor total criminals, records, evidence, and officers
- Track open and solved cases

## Project Structure

```
OOPS PROJECT/
├── src/
│   └── main/
│       └── java/
│           └── com/crimerecord/
│               ├── Main.java                      (Entry point)
│               ├── model/
│               │   ├── Criminal.java
│               │   ├── CrimeRecord.java
│               │   ├── Evidence.java
│               │   └── Officer.java
│               ├── dao/
│               │   ├── CriminalDAO.java
│               │   ├── CrimeRecordDAO.java
│               │   ├── EvidenceDAO.java
│               │   └── OfficerDAO.java
│               ├── service/
│               │   ├── CriminalService.java
│               │   ├── CrimeRecordService.java
│               │   ├── EvidenceService.java
│               │   └── OfficerService.java
│               ├── ui/
│               │   └── CrimeRecordManagementUI.java
│               └── util/
│                   ├── FileManager.java
│                   └── IdGenerator.java
└── data/                                          (Data persistence)
    ├── criminals.dat
    ├── crimerecords.dat
    ├── evidence.dat
    └── officers.dat
```

## Technology Stack

- **Java 8+** - Core language
- **Object-Oriented Programming** - Design principles
- **File Serialization** - Data persistence
- **MVC Architecture** - Model-View-Controller pattern

## Build Instructions

### Prerequisites
- JDK 8 or higher
- Windows/Linux/Mac OS

### Compilation (Windows)

```batch
cd "C:\Users\naray\OneDrive\Desktop\OOPS PROJECT"
compile.bat
```

### Compilation (Linux/Mac)

```bash
cd ~/Desktop/OOPS\ PROJECT
chmod +x compile.sh
./compile.sh
```

### Running the Application

```batch
run.bat
```

Or manually:

```bash
cd "C:\Users\naray\OneDrive\Desktop\OOPS PROJECT"
java -cp bin com.crimerecord.Main
```

## Usage Guide

### Main Menu Options

1. **Manage Criminals** - Add, view, search, update, and delete criminal records
2. **Manage Crime Records** - Create and manage crime incidents
3. **Manage Evidence** - Track physical and digital evidence
4. **Manage Officers** - Maintain officer directory
5. **View Dashboard** - System statistics and reports
6. **Exit** - Close the application

### Adding a Criminal

1. Select option 1 from main menu
2. Select "Add Criminal"
3. Enter required information:
   - Name (First and Last)
   - Date of Birth (yyyy-MM-dd format)
   - Gender
   - Address
   - Phone and Email
   - Status (ACTIVE, ARRESTED, DECEASED, RELEASED)

### Creating a Crime Record

1. Select option 2 from main menu
2. Select "Add Crime Record"
3. Enter:
   - Criminal ID (must exist)
   - Crime Type (Theft, Assault, Homicide, etc.)
   - Description
   - Crime Date (yyyy-MM-dd)
   - Location
   - Severity (LOW, MEDIUM, HIGH, CRITICAL)
   - Status (OPEN, UNDER_INVESTIGATION, CLOSED, SOLVED)
   - Investigating Officer ID

### Adding Evidence

1. Select option 3 from main menu
2. Select "Add Evidence"
3. Provide:
   - Crime Record ID
   - Evidence Type
   - Description
   - Storage Location
   - Found Date
   - Officer in Charge
   - Verification Status
   - Evidence Status

## Data Persistence

All data is automatically saved to serialized Java objects in the `data/` folder:

- `criminals.dat` - Criminal records
- `crimerecords.dat` - Crime incident records
- `evidence.dat` - Evidence items
- `officers.dat` - Police officer directory

Data is loaded automatically on application startup and saved after each modification.

## Code Structure

### Model Classes
- **Criminal**: Stores criminal information
- **CrimeRecord**: Stores crime incident details
- **Evidence**: Stores evidence-related information
- **Officer**: Stores police officer information

### DAO Classes
- **CriminalDAO**: Database operations for criminals
- **CrimeRecordDAO**: Database operations for crime records
- **EvidenceDAO**: Database operations for evidence
- **OfficerDAO**: Database operations for officers

### Service Classes
- **CriminalService**: Business logic for criminals
- **CrimeRecordService**: Business logic for crime records
- **EvidenceService**: Business logic for evidence
- **OfficerService**: Business logic for officers

### Utility Classes
- **FileManager**: File I/O and serialization operations
- **IdGenerator**: Generates unique IDs for records

### UI Class
- **CrimeRecordManagementUI**: Interactive menu and user interface

## Error Handling

The system includes comprehensive error handling for:
- Invalid user input
- File operations
- Data validation
- Missing records

## Sample Data

To test the application, you can:
1. Add sample criminals
2. Create crime records for those criminals
3. Add evidence to records
4. Add police officers
5. Search and update records
6. View dashboard statistics

## Future Enhancements

1. **Database Integration** - Replace file serialization with SQL database
2. **Web Interface** - Add REST API and web dashboard
3. **Reporting** - Generate PDF/Excel reports
4. **Search Filters** - Advanced filtering and sorting options
5. **User Authentication** - Login system with role-based access
6. **Image Storage** - Store criminal mugshots and evidence photos
7. **GPS Integration** - Track crime hotspots
8. **Data Export** - Export records to CSV/PDF

## Troubleshooting

### No Data Directory
The system automatically creates the `data/` folder. If compilation fails:
1. Ensure write permissions in project directory
2. Check Java version compatibility

### Date Format Errors
Always use `yyyy-MM-dd` format for dates (e.g., 2025-03-30)

### Character Encoding Issues
If special characters don't display correctly, run with UTF-8:
```bash
java -Dfile.encoding=UTF-8 -cp bin com.crimerecord.Main
```

## License

This project is created for educational purposes.

## Support

For issues or questions, review the code comments and documentation in each class.

---

**Version**: 1.0  
**Last Updated**: March 2025
