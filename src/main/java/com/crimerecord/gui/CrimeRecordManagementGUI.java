package com.crimerecord.gui;

import com.crimerecord.service.*;
import com.crimerecord.model.*;
import com.crimerecord.util.IdGenerator;
import javax.swing.*;
import java.awt.*;

public class CrimeRecordManagementGUI extends JFrame {
    
    private JTabbedPane tabbedPane;
    private CriminalService criminalService;
    private CrimeRecordService crimeRecordService;
    private EvidenceService evidenceService;
    private OfficerService officerService;
    
    public CrimeRecordManagementGUI() {
        // Set look and feel BEFORE creating any components
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        setTitle("Crime Record Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setResizable(true);
        
        // Initialize ID generator from existing data FIRST
        IdGenerator.initializeFromExistingData();
        
        // Initialize services (shared across all panels)
        this.criminalService = new CriminalService();
        this.crimeRecordService = new CrimeRecordService();
        this.evidenceService = new EvidenceService();
        this.officerService = new OfficerService();
        
        // Create tabbed pane
        tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        
        // Create panels sharing the SAME service instances
        DashboardPanel dashboardPanel = new DashboardPanel(criminalService, crimeRecordService, evidenceService, officerService);
        
        // Add tabs - pass shared services to each panel
        tabbedPane.addTab("Dashboard", dashboardPanel);
        tabbedPane.addTab("Criminals", new CriminalPanel(criminalService));
        tabbedPane.addTab("Crime Records", new CrimeRecordPanel(crimeRecordService, criminalService, officerService));
        tabbedPane.addTab("Evidence", new EvidencePanel(evidenceService, crimeRecordService));
        tabbedPane.addTab("Officers", new OfficerPanel(officerService));
        
        // Refresh dashboard when switching tabs
        tabbedPane.addChangeListener(e -> {
            Component selected = tabbedPane.getSelectedComponent();
            if (selected instanceof DashboardPanel) {
                ((DashboardPanel) selected).refreshDashboard();
            }
        });
        
        add(tabbedPane);
        setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CrimeRecordManagementGUI());
    }
}
