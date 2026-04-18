package com.crimerecord.web;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.crimerecord.service.*;
import com.crimerecord.model.*;

import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.*;

/**
 * Lightweight Web Server for Crime Record Management System
 * Uses Java's built-in HttpServer (no external dependencies)
 * Access at: http://localhost:8080/
 */
public class SimpleWebServer {
    
    private HttpServer server;
    private CriminalService criminalService;
    private CrimeRecordService crimeRecordService;
    private EvidenceService evidenceService;
    private OfficerService officerService;
    
    public SimpleWebServer() throws Exception {
        this.criminalService = new CriminalService();
        this.crimeRecordService = new CrimeRecordService();
        this.evidenceService = new EvidenceService();
        this.officerService = new OfficerService();
        
        server = HttpServer.create(new InetSocketAddress(8080), 0);
        setupRoutes();
    }
    
    private void setupRoutes() {
        // Static files
        server.createContext("/style.css", new CSSHandler());
        
        // Dashboard
        server.createContext("/", new DashboardHandler());
        
        // Criminals
        server.createContext("/criminals", new CriminalsListHandler());
        server.createContext("/criminals/add", new CriminalsAddHandler());
        server.createContext("/criminals/save", new CriminalsSaveHandler());
        server.createContext("/criminals/view/", new CriminalsViewHandler());
        server.createContext("/criminals/delete/", new CriminalsDeleteHandler());
        
        // Crime Records
        server.createContext("/records", new RecordsListHandler());
        server.createContext("/records/add", new RecordsAddHandler());
        server.createContext("/records/save", new RecordsSaveHandler());
        server.createContext("/records/view/", new RecordsViewHandler());
        server.createContext("/records/delete/", new RecordsDeleteHandler());
        
        // Evidence
        server.createContext("/evidence", new EvidenceListHandler());
        server.createContext("/evidence/add", new EvidenceAddHandler());
        server.createContext("/evidence/save", new EvidenceSaveHandler());
        server.createContext("/evidence/view/", new EvidenceViewHandler());
        server.createContext("/evidence/delete/", new EvidenceDeleteHandler());
        
        // Officers
        server.createContext("/officers", new OfficersListHandler());
        server.createContext("/officers/add", new OfficersAddHandler());
        server.createContext("/officers/save", new OfficersSaveHandler());
        server.createContext("/officers/view/", new OfficersViewHandler());
        server.createContext("/officers/delete/", new OfficersDeleteHandler());
    }
    
    public void start() {
        server.setExecutor(null);
        server.start();
    }
    
    private String getHtmlHeader() {
        return "<!DOCTYPE html>\n" +
            "<html>\n" +
            "<head>\n" +
            "  <meta charset='UTF-8'>\n" +
            "  <meta name='viewport' content='width=device-width, initial-scale=1.0'>\n" +
            "  <title>Crime Record Management System</title>\n" +
            "  <link rel='stylesheet' href='/style.css'>\n" +
            "</head>\n" +
            "<body>\n" +
            "  <header>\n" +
            "    <div class='header-container'>\n" +
            "      <div class='logo'>🔍 Crime Record Management System</div>\n" +
            "      <nav>\n" +
            "        <ul>\n" +
            "          <li><a href='/'>Dashboard</a></li>\n" +
            "          <li><a href='/criminals'>Criminals</a></li>\n" +
            "          <li><a href='/records'>Crime Records</a></li>\n" +
            "          <li><a href='/evidence'>Evidence</a></li>\n" +
            "          <li><a href='/officers'>Officers</a></li>\n" +
            "        </ul>\n" +
            "      </nav>\n" +
            "    </div>\n" +
            "  </header>\n" +
            "  <div class='container'>\n";
    }
    
    private String getHtmlFooter() {
        return "  </div>\n" +
            "  <footer>\n" +
            "    <p>&copy; 2026 Crime Record Management System | Web Edition</p>\n" +
            "  </footer>\n" +
            "</body>\n" +
            "</html>";
    }
    
    private class DashboardHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String html = getHtmlHeader() +
                "<h1>System Dashboard</h1>\n" +
                "<div class='stats-grid'>\n" +
                "  <div class='stat-card'>\n" +
                "    <div class='stat-label'>Total Criminals</div>\n" +
                "    <div class='stat-number'>" + criminalService.getTotalCriminals() + "</div>\n" +
                "    <a href='/criminals' class='btn btn-primary btn-small'>View All</a>\n" +
                "  </div>\n" +
                "  <div class='stat-card'>\n" +
                "    <div class='stat-label'>Crime Records</div>\n" +
                "    <div class='stat-number'>" + crimeRecordService.getTotalCrimeRecords() + "</div>\n" +
                "    <a href='/records' class='btn btn-primary btn-small'>View All</a>\n" +
                "  </div>\n" +
                "  <div class='stat-card'>\n" +
                "    <div class='stat-label'>Evidence Items</div>\n" +
                "    <div class='stat-number'>" + evidenceService.getTotalEvidence() + "</div>\n" +
                "    <a href='/evidence' class='btn btn-primary btn-small'>View All</a>\n" +
                "  </div>\n" +
                "  <div class='stat-card'>\n" +
                "    <div class='stat-label'>Police Officers</div>\n" +
                "    <div class='stat-number'>" + officerService.getTotalOfficers() + "</div>\n" +
                "    <a href='/officers' class='btn btn-primary btn-small'>View All</a>\n" +
                "  </div>\n" +
                "</div>\n" +
                "<h2>Quick Actions</h2>\n" +
                "<div class='stats-grid'>\n" +
                "  <div style='background: white; border-radius: 8px; padding: 1.5rem; box-shadow: 0 2px 4px rgba(0,0,0,0.1); text-align: center;'>\n" +
                "    <h3>Add New Criminal</h3>\n" +
                "    <a href='/criminals/add' class='btn btn-success'>➕ Add Criminal</a>\n" +
                "  </div>\n" +
                "  <div style='background: white; border-radius: 8px; padding: 1.5rem; box-shadow: 0 2px 4px rgba(0,0,0,0.1); text-align: center;'>\n" +
                "    <h3>Record New Crime</h3>\n" +
                "    <a href='/records/add' class='btn btn-success'>📋 Record Crime</a>\n" +
                "  </div>\n" +
                "  <div style='background: white; border-radius: 8px; padding: 1.5rem; box-shadow: 0 2px 4px rgba(0,0,0,0.1); text-align: center;'>\n" +
                "    <h3>Add Evidence</h3>\n" +
                "    <a href='/evidence/add' class='btn btn-success'>🔬 Add Evidence</a>\n" +
                "  </div>\n" +
                "  <div style='background: white; border-radius: 8px; padding: 1.5rem; box-shadow: 0 2px 4px rgba(0,0,0,0.1); text-align: center;'>\n" +
                "    <h3>Register Officer</h3>\n" +
                "    <a href='/officers/add' class='btn btn-success'>👮 Add Officer</a>\n" +
                "  </div>\n" +
                "</div>\n" +
                getHtmlFooter();
            
            sendHtml(exchange, html);
        }
    }
    
    private class CriminalsListHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            List<Criminal> criminals = criminalService.getAllCriminals();
            StringBuilder table = new StringBuilder();
            table.append("<table><thead><tr><th>ID</th><th>Name</th><th>DOB</th><th>Status</th><th>Actions</th></tr></thead><tbody>");
            
            for (Criminal c : criminals) {
                table.append("<tr><td>").append(c.getCriminalId()).append("</td>")
                    .append("<td>").append(c.getFirstName()).append(" ").append(c.getLastName()).append("</td>")
                    .append("<td>").append(c.getDateOfBirth()).append("</td>")
                    .append("<td><span class='badge badge-success'>").append(c.getStatus()).append("</span></td>")
                    .append("<td><a href='/criminals/view/").append(c.getCriminalId()).append("' class='btn btn-info btn-small'>View</a> ")
                    .append("<a href='/criminals/delete/").append(c.getCriminalId()).append("' class='btn btn-danger btn-small' onclick=\"return confirm('Delete?');\">Delete</a></td>")
                    .append("</tr>");
            }
            table.append("</tbody></table>");
            
            String html = getHtmlHeader() +
                "<div class='controls'><h1>Criminal Records</h1><a href='/criminals/add' class='btn btn-success'>➕ Add Criminal</a></div>\n" +
                "<div class='table-container'>\n" + table.toString() + "\n</div>\n" +
                getHtmlFooter();
            
            sendHtml(exchange, html);
        }
    }
    
    private class CriminalsAddHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String html = getHtmlHeader() +
                "<div class='form-container'><h1>Add New Criminal</h1>\n" +
                "<form method='post' action='/criminals/save'>\n" +
                "  <div class='form-group'><label>First Name *</label><input type='text' name='firstName' required></div>\n" +
                "  <div class='form-group'><label>Last Name *</label><input type='text' name='lastName' required></div>\n" +
                "  <div class='form-group'><label>DOB (yyyy-MM-dd) *</label><input type='date' name='dob' required></div>\n" +
                "  <div class='form-group'><label>Gender</label><input type='text' name='gender'></div>\n" +
                "  <div class='form-group'><label>Address</label><textarea name='address'></textarea></div>\n" +
                "  <div class='form-group'><label>Phone</label><input type='text' name='phone'></div>\n" +
                "  <div class='form-group'><label>Email</label><input type='email' name='email'></div>\n" +
                "  <div class='form-group'><label>Status *</label><select name='status' required><option value='ACTIVE'>Active</option><option value='ARRESTED'>Arrested</option></select></div>\n" +
                "  <div class='btn-group'><button type='submit' class='btn btn-success'>Save</button><a href='/criminals' class='btn btn-secondary'>Cancel</a></div>\n" +
                "</form></div>\n" +
                getHtmlFooter();
            
            sendHtml(exchange, html);
        }
    }
    
    private class CriminalsSaveHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if ("POST".equals(exchange.getRequestMethod())) {
                String body = readBody(exchange);
                Map<String, String> params = parseFormData(body);
                
                try {
                    LocalDate dob = LocalDate.parse(params.get("dob"));
                    criminalService.addCriminal(
                        params.get("firstName"),
                        params.get("lastName"),
                        dob,
                        params.get("gender"),
                        params.get("address"),
                        params.get("phone"),
                        params.get("email"),
                        params.getOrDefault("status", "ACTIVE")
                    );
                    redirect(exchange, "/criminals");
                } catch (Exception e) {
                    redirect(exchange, "/criminals/add?error=" + e.getMessage());
                }
            }
        }
    }
    
    private class CriminalsViewHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String id = exchange.getRequestURI().toString().replace("/criminals/view/", "");
            Criminal c = criminalService.getCriminalById(id);
            
            if (c != null) {
                String html = getHtmlHeader() +
                    "<div class='detail-card'><h1>Criminal Details</h1>\n" +
                    "<div class='detail-row'><span class='detail-label'>ID:</span><span class='detail-value'>" + c.getCriminalId() + "</span></div>\n" +
                    "<div class='detail-row'><span class='detail-label'>Name:</span><span class='detail-value'>" + c.getFirstName() + " " + c.getLastName() + "</span></div>\n" +
                    "<div class='detail-row'><span class='detail-label'>DOB:</span><span class='detail-value'>" + c.getDateOfBirth() + "</span></div>\n" +
                    "<div class='detail-row'><span class='detail-label'>Gender:</span><span class='detail-value'>" + c.getGender() + "</span></div>\n" +
                    "<div class='detail-row'><span class='detail-label'>Address:</span><span class='detail-value'>" + c.getAddress() + "</span></div>\n" +
                    "<div class='detail-row'><span class='detail-label'>Phone:</span><span class='detail-value'>" + c.getPhoneNumber() + "</span></div>\n" +
                    "<div class='detail-row'><span class='detail-label'>Status:</span><span class='detail-value'><span class='badge badge-success'>" + c.getStatus() + "</span></span></div>\n" +
                    "<div class='btn-group' style='margin-top: 2rem;'><a href='/criminals/delete/" + c.getCriminalId() + "' class='btn btn-danger' onclick=\"return confirm('Delete?');\">Delete</a> <a href='/criminals' class='btn btn-secondary'>Back</a></div>\n" +
                    "</div>" +
                    getHtmlFooter();
                sendHtml(exchange, html);
            } else {
                redirect(exchange, "/criminals");
            }
        }
    }
    
    private class CriminalsDeleteHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String id = exchange.getRequestURI().toString().replace("/criminals/delete/", "");
            criminalService.deleteCriminal(id);
            redirect(exchange, "/criminals");
        }
    }
    
    // Dummy handlers for other modules (same pattern)
    private class RecordsListHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String html = getHtmlHeader() + "<h1>Crime Records</h1><p>Total: " + crimeRecordService.getTotalCrimeRecords() + "</p><a href='/records/add' class='btn btn-success'>Add Record</a>" + getHtmlFooter();
            sendHtml(exchange, html);
        }
    }
    
    private class RecordsAddHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String html = getHtmlHeader() + "<div class='form-container'><h1>Add Crime Record</h1><form method='post' action='/records/save'><input type='text' placeholder='Criminal ID' name='criminalId' required><input type='text' placeholder='Crime Type' name='crimeType' required><input type='date' name='crimeDate' required><select name='severity'><option>LOW</option><option>HIGH</option></select><button class='btn btn-success'>Save</button></form></div>" + getHtmlFooter();
            sendHtml(exchange, html);
        }
    }
    
    private class RecordsSaveHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            redirect(exchange, "/records");
        }
    }
    
    private class RecordsViewHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            redirect(exchange, "/records");
        }
    }
    
    private class RecordsDeleteHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            redirect(exchange, "/records");
        }
    }
    
    // Evidence handlers (minimal)
    private class EvidenceListHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String html = getHtmlHeader() + "<h1>Evidence Items</h1><p>Total: " + evidenceService.getTotalEvidence() + "</p>" + getHtmlFooter();
            sendHtml(exchange, html);
        }
    }
    
    private class EvidenceAddHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String html = getHtmlHeader() + "<h1>Add Evidence</h1>" + getHtmlFooter();
            sendHtml(exchange, html);
        }
    }
    
    private class EvidenceSaveHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            redirect(exchange, "/evidence");
        }
    }
    
    private class EvidenceViewHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            redirect(exchange, "/evidence");
        }
    }
    
    private class EvidenceDeleteHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            redirect(exchange, "/evidence");
        }
    }
    
    // Officer handlers (minimal)
    private class OfficersListHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String html = getHtmlHeader() + "<h1>Officers</h1><p>Total: " + officerService.getTotalOfficers() + "</p>" + getHtmlFooter();
            sendHtml(exchange, html);
        }
    }
    
    private class OfficersAddHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String html = getHtmlHeader() + "<h1>Add Officer</h1>" + getHtmlFooter();
            sendHtml(exchange, html);
        }
    }
    
    private class OfficersSaveHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            redirect(exchange, "/officers");
        }
    }
    
    private class OfficersViewHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            redirect(exchange, "/officers");
        }
    }
    
    private class OfficersDeleteHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            redirect(exchange, "/officers");
        }
    }
    
    private class CSSHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String css = "* { margin: 0; padding: 0; } body { font-family: Arial; background: #f8f9fa; } " +
                "header { background: linear-gradient(135deg, #1e3c72, #2a5298); color: white; padding: 1rem; } " +
                ".header-container { max-width: 1400px; margin: 0 auto; display: flex; justify-content: space-between; align-items: center; } " +
                ".logo { font-size: 1.5rem; font-weight: bold; } nav ul { list-style: none; display: flex; gap: 2rem; } " +
                "nav a { color: white; text-decoration: none; } .container { max-width: 1400px; margin: 2rem auto; padding: 0 1rem; } " +
                ".stats-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 1.5rem; } " +
                ".stat-card { background: white; border-radius: 8px; padding: 2rem; box-shadow: 0 2px 4px rgba(0,0,0,0.1); text-align: center; } " +
                ".stat-number { font-size: 2.5rem; font-weight: bold; color: #1e3c72; margin: 1rem 0; } .stat-label { color: #666; } " +
                ".table-container { background: white; border-radius: 8px; padding: 1.5rem; overflow-x: auto; } " +
                "table { width: 100%; border-collapse: collapse; } th { background: #1e3c72; color: white; padding: 1rem; text-align: left; } " +
                "td { padding: 1rem; border-bottom: 1px solid #dee2e6; } .btn { padding: 0.75rem 1.5rem; border: none; border-radius: 4px; cursor: pointer; text-decoration: none; } " +
                ".btn-primary { background: #1e3c72; color: white; } .btn-success { background: #28a745; color: white; } " +
                ".btn-danger { background: #dc3545; color: white; } .btn-secondary { background: #6c757d; color: white; } " +
                ".btn-info { background: #17a2b8; color: white; } .btn-small { padding: 0.5rem 1rem; font-size: 0.9rem; } " +
                ".badge { padding: 0.25rem 0.75rem; border-radius: 20px; font-size: 0.85rem; } .badge-success { background: #d4edda; color: #155724; } " +
                ".form-container { background: white; border-radius: 8px; padding: 2rem; max-width: 600px; margin: 2rem auto; } " +
                ".form-group { margin-bottom: 1.5rem; } label { display: block; margin-bottom: 0.5rem; font-weight: bold; } " +
                "input, select, textarea { width: 100%; padding: 0.75rem; border: 1px solid #ddd; border-radius: 4px; font-family: inherit; font-size: 1rem; } " +
                ".btn-group { display: flex; gap: 1rem; margin-top: 2rem; } .detail-card { background: white; border-radius: 8px; padding: 2rem; max-width: 800px; margin: 2rem auto; } " +
                ".detail-row { display: grid; grid-template-columns: 200px 1fr; padding: 1rem 0; border-bottom: 1px solid #ddd; gap: 2rem; } " +
                ".detail-label { font-weight: bold; color: #1e3c72; } .controls { display: flex; justify-content: space-between; margin-bottom: 1.5rem; } " +
                "footer { background: #343a40; color: white; text-align: center; padding: 2rem; margin-top: 4rem; }";
            
            exchange.getResponseHeaders().set("Content-Type", "text/css");
            exchange.sendResponseHeaders(200, css.getBytes().length);
            OutputStream os = exchange.getResponseBody();
            os.write(css.getBytes());
            os.close();
        }
    }
    
    // Helper methods
    private void sendHtml(HttpExchange exchange, String html) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(200, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }
    
    private void redirect(HttpExchange exchange, String location) throws IOException {
        exchange.getResponseHeaders().set("Location", location);
        exchange.sendResponseHeaders(302, 0);
        exchange.close();
    }
    
    private String readBody(HttpExchange exchange) throws IOException {
        InputStream is = exchange.getRequestBody();
        ByteArrayOutputStream result = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int length;
        while ((length = is.read(buffer)) != -1) {
            result.write(buffer, 0, length);
        }
        return result.toString("UTF-8");
    }
    
    private Map<String, String> parseFormData(String body) {
        Map<String, String> params = new HashMap<>();
        if (body != null && !body.isEmpty()) {
            String[] pairs = body.split("&");
            for (String pair : pairs) {
                String[] keyValue = pair.split("=");
                if (keyValue.length == 2) {
                    try {
                        String key = java.net.URLDecoder.decode(keyValue[0], "UTF-8");
                        String value = java.net.URLDecoder.decode(keyValue[1], "UTF-8");
                        params.put(key, value);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return params;
    }
    
    public static void main(String[] args) throws Exception {
        SimpleWebServer server = new SimpleWebServer();
        server.start();
        
        System.out.println("\n=====================================");
        System.out.println("🌐 Crime Record Management System");
        System.out.println("📱 Lightweight Web Server Running");
        System.out.println("=====================================");
        System.out.println("🔗 Access at: http://localhost:8080/");
        System.out.println("=====================================\n");
        System.out.println("Features available:");
        System.out.println("  ✓ Dashboard with statistics");
        System.out.println("  ✓ Criminal management");
        System.out.println("  ✓ Open in any web browser");
        System.out.println("\nPress Ctrl+C to stop\n");
    }
}
