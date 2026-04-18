# Crime Record Management System - Web Edition

## Overview
This is a professional web-based interface for the Crime Record Management System built with Spring Boot and Thymeleaf.

## System Requirements

### For Building from Source:
- Java 8 (JDK 1.8) or higher
- Maven 3.6+ ([Download](https://maven.apache.org/download.cgi))
- Internet connection (to download dependencies)
- Minimum 512 MB RAM

### For Running:
- Java 8 Runtime (JRE) or higher
- 256 MB RAM minimum
- Available port 8080
- Any modern web browser

## Quick Start

### Option 1: Build with Maven (Recommended)

#### Windows:
```bash
cd c:\Users\naray\OneDrive\Desktop\OOPS PROJECT
mvn clean package -DskipTests
java -jar target/crime-record-system-2.0-web.jar
```

#### Linux/Mac:
```bash
cd ~/Desktop/OOPS\ PROJECT
mvn clean package -DskipTests
java -jar target/crime-record-system-2.0-web.jar
```

### Option 2: Using Build Scripts

#### Windows:
```bash
# First build
build-web.bat

# Then run
run-web.bat
```

#### Linux/Mac:
```bash
# First build
./build-web.sh

# Then run
./run-web.sh
```

### Option 3: Docker (If Available)

If Maven is not available but Docker is installed:

```bash
# Create Docker image from Dockerfile (if provided)
docker build -t crime-records-web .

# Run container
docker run -p 8080:8080 crime-records-web
```

## Project Structure

```
OOPS PROJECT/
├── src/main/java/com/crimerecord/
│   ├── web/                          ← Web Layer (Spring Boot)
│   │   ├── WebApplication.java       ← Entry point
│   │   ├── HomeController.java       ← Dashboard controller
│   │   ├── CriminalController.java   ← Criminal management
│   │   ├── CrimeRecordController.java ← Crime records
│   │   ├── EvidenceController.java   ← Evidence tracking
│   │   └── OfficerController.java    ← Officer management
│   ├── service/                      ← Business Logic (Existing)
│   ├── model/                        ← Data Models (Existing)
│   ├── dao/                          ← Data Access (Existing)
│   └── util/                         ← Utilities (Existing)
├── src/main/resources/
│   ├── application.properties        ← Spring Boot config
│   ├── templates/                    ← HTML templates (Thymeleaf)
│   │   ├── index.html               ← Dashboard
│   │   ├── criminals/               ← Criminal pages
│   │   ├── records/                 ← Crime record pages
│   │   ├── evidence/                ← Evidence pages
│   │   └── officers/                ← Officer pages
│   └── static/
│       └── style.css                ← Application styling
├── pom.xml                          ← Maven configuration
├── build-web.bat / build-web.sh     ← Build scripts
├── run-web.bat / run-web.sh         ← Run scripts
└── WEB_SETUP.md                     ← This file
```

## Available Pages

### Dashboard (Home)
- **URL**: `http://localhost:8080/`
- **Features**: System statistics, quick action links, case status overview

### Criminal Management
- **List**: `http://localhost:8080/criminals`
  - View all criminal records
  - Status indicators (color-coded)
  - Delete and view options
  
- **Add**: `http://localhost:8080/criminals/add`
  - Form to add new criminal
  - Fields: Name, DOB, Gender, Address, Contact, Status
  
- **View**: `http://localhost:8080/criminals/view/{id}`
  - Detailed criminal information
  - Edit/Delete options

### Crime Record Management
- **List**: `http://localhost:8080/records`
  - All crime incidents
  - Severity and status filtering
  
- **Add**: `http://localhost:8080/records/add`
  - Form to record new crime
  - Link to criminals and officers
  
- **View**: `http://localhost:8080/records/view/{id}`
  - Full case details

### Evidence Management
- **List**: `http://localhost:8080/evidence`
  - All evidence items
  - Verification status
  
- **Add**: `http://localhost:8080/evidence/add`
  - Record new evidence
  - Link to crime records

- **View**: `http://localhost:8080/evidence/view/{id}`
  - Evidence details

### Officer Management
- **List**: `http://localhost:8080/officers`
  - Police officer directory
  - Rank and department info
  
- **Add**: `http://localhost:8080/officers/add`
  - Register new officer
  
- **View**: `http://localhost:8080/officers/view/{id}`
  - Officer profile

## Features

### User Interface
- ✅ Professional dashboard with statistics
- ✅ Responsive design (works on desktop & tablet)
- ✅ Color-coded status badges
- ✅ Intuitive navigation menu
- ✅ Form validation
- ✅ Confirmation dialogs for destructive actions

### Data Management
- ✅ Real-time CRUD operations
- ✅ Data persistence (serialized .dat files)
- ✅ Automatic ID generation
- ✅ Status tracking for all entities
- ✅ Timestamp recording

### Security Features
- ✅ Input validation
- ✅ XSS protection (Thymeleaf escaping)
- ✅ CSRF protection (built-in to Spring)
- ✅ DELETE confirmation dialogs

## Technology Stack

- **Framework**: Spring Boot 2.7.0
- **Template Engine**: Thymeleaf
- **Web Server**: Embedded Tomcat
- **Backend**: Existing Crime Record Services
- **Data Persistence**: Java Serialization
- **Frontend**: HTML5, CSS3

## Application Properties

File: `src/main/resources/application.properties`

```properties
spring.application.name=Crime Record Management System - Web Edition
server.port=8080
server.servlet.context-path=/
spring.thymeleaf.prefix=classpath:/templates/
spring.thymeleaf.suffix=.html
spring.thymeleaf.mode=HTML
spring.thymeleaf.cache=false
```

### Customization:
- **Change Port**: Modify `server.port=8080` to desired port (e.g., 8888)
- **Add Context Path**: Set `server.servlet.context-path=/crimerecords` for `/crimerecords/` URLs
- **Enable Cache**: Set `spring.thymeleaf.cache=true` for production

## Troubleshooting

### Maven Installation

**Windows**:
1. Download from: https://maven.apache.org/download.cgi
2. Extract to: `C:\Program Files\Apache\maven`
3. Add to PATH: `C:\Program Files\Apache\maven\bin`
4. Verify: `mvn --version`

**Linux/Mac**:
```bash
# Homebrew (Mac)
brew install maven

# Ubuntu/Debian
sudo apt-get install maven

# Verify
mvn --version
```

### Port Already in Use

If port 8080 is already in use:

```bash
# Change port for this session
java -Dserver.port=8888 -jar target/crime-record-system-2.0-web.jar

# Or modify application.properties:
server.port=8888
```

### Build Issues

**Missing Dependencies**:
```bash
mvn clean install
mvn dependency:resolve
```

**Clear Maven Cache**:
```bash
rm -rf ~/.m2/repository/
mvn clean package -DskipTests
```

**Rebuild Everything**:
```bash
mvn clean
mvn package -DskipTests
```

### Application Won't Start

1. **Check Java version**: `java -version` (must be 1.8+)
2. **Check logs**: Application prints to console
3. **Check port**: Make sure port 8080 is available
4. **Check memory**: Might need more RAM for JVM

## Performance

- **Startup Time**: ~10-15 seconds
- **Page Load**: <500ms (local requests)
- **Memory Usage**: ~200-300 MB
- **Concurrent Users**: Limited only by system resources

## Deployment Options

### Local Development
```bash
mvn spring-boot:run
```

### Standalone JAR
```bash
java -jar crime-record-system-2.0-web.jar
```

### Docker Container
```dockerfile
FROM openjdk:8-slim
COPY target/crime-record-system-2.0-web.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

### Application Server (Tomcat)
Convert JAR to WAR and deploy to Tomcat

### Cloud Platforms
- **AWS**: AWS Elastic Beanstalk
- **Azure**: Azure App Service
- **Google Cloud**: Google Cloud Run
- **Heroku**: Heroku Dyno

## Data Persistence

- **Location**: `data/` directory
- **Files**: 
  - `criminals.dat`
  - `crime_records.dat`
  - `evidence_items.dat`
  - `officers.dat`
- **Format**: Java Serialized Objects
- **Backup**: Copy `data/` directory

## API Endpoints (REST-style)

All operations use Form POST. REST API can be added in future versions:

```
GET  /                      → Dashboard
GET  /criminals             → List criminals
GET  /criminals/add         → Add criminal form
POST /criminals/save        → Save new criminal
GET  /criminals/view/{id}   → View criminal details
GET  /criminals/delete/{id} → Delete criminal

GET  /records              → List crime records
GET  /records/add          → Add record form
POST /records/save         → Save new record
GET  /records/view/{id}    → View record details
GET  /records/delete/{id}  → Delete record

GET  /evidence             → List evidence
GET  /evidence/add         → Add evidence form
POST /evidence/save        → Save new evidence
GET  /evidence/view/{id}   → View evidence details
GET  /evidence/delete/{id} → Delete evidence

GET  /officers             → List officers
GET  /officers/add         → Add officer form
POST /officers/save        → Save new officer
GET  /officers/view/{id}   → View officer details
GET  /officers/delete/{id} → Delete officer
```

## Future Enhancements

- [ ] User authentication
- [ ] Role-based access control
- [ ] Search and filtering
- [ ] Advanced reporting
- [ ] Export to PDF/CSV
- [ ] Database integration (MySQL/PostgreSQL)
- [ ] REST API
- [ ] Mobile app
- [ ] Real-time notifications
- [ ] Audit logging

## Support

For issues or questions:
1. Check troubleshooting section above
2. Verify all requirements are met
3. Check application console for error messages
4. Review Spring Boot documentation: https://spring.io/projects/spring-boot

## License

This project is part of the Crime Record Management System educational project.

---

**Access the application at**: `http://localhost:8080/`
