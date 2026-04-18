package com.crimerecord.gui;

import com.crimerecord.service.*;
import com.crimerecord.model.CrimeRecord;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DashboardPanel extends JPanel {
    
    private CriminalService criminalService;
    private CrimeRecordService crimeRecordService;
    private EvidenceService evidenceService;
    private OfficerService officerService;
    
    private JLabel criminalCountLabel;
    private JLabel recordCountLabel;
    private JLabel evidenceCountLabel;
    private JLabel officerCountLabel;
    private JLabel openLabel;
    private JLabel investigatingLabel;
    private JLabel solvedLabel;
    private JLabel closedLabel;
    
    public DashboardPanel(CriminalService criminalService, CrimeRecordService crimeRecordService,
                         EvidenceService evidenceService, OfficerService officerService) {
        this.criminalService = criminalService;
        this.crimeRecordService = crimeRecordService;
        this.evidenceService = evidenceService;
        this.officerService = officerService;
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel title = new JLabel("SYSTEM DASHBOARD", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        add(title, BorderLayout.NORTH);
        
        // Stats grid
        JPanel gridPanel = new JPanel(new GridLayout(2, 3, 15, 15));
        
        // Stat cards
        criminalCountLabel = new JLabel("0", SwingConstants.CENTER);
        gridPanel.add(createStatCard("Total Criminals", criminalCountLabel, new Color(70, 130, 180)));
        
        recordCountLabel = new JLabel("0", SwingConstants.CENTER);
        gridPanel.add(createStatCard("Total Crime Records", recordCountLabel, new Color(220, 120, 60)));
        
        evidenceCountLabel = new JLabel("0", SwingConstants.CENTER);
        gridPanel.add(createStatCard("Total Evidence Items", evidenceCountLabel, new Color(100, 149, 237)));
        
        officerCountLabel = new JLabel("0", SwingConstants.CENTER);
        gridPanel.add(createStatCard("Total Officers", officerCountLabel, new Color(60, 179, 113)));
        
        gridPanel.add(createCaseStatPanel());
        
        // Refresh button
        JPanel refreshPanel = new JPanel();
        JButton refreshBtn = new JButton("Refresh Dashboard");
        refreshBtn.setFont(new Font("Arial", Font.BOLD, 14));
        refreshBtn.addActionListener(e -> refreshDashboard());
        refreshPanel.add(refreshBtn);
        gridPanel.add(refreshPanel);
        
        add(gridPanel, BorderLayout.CENTER);
        
        refreshDashboard();
    }
    
    private JPanel createStatCard(String title, JLabel valueLabel, Color bgColor) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder(title));
        panel.setBackground(bgColor);
        panel.setOpaque(true);
        
        valueLabel.setFont(new Font("Arial", Font.BOLD, 48));
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(Box.createVerticalGlue());
        panel.add(valueLabel);
        panel.add(Box.createVerticalGlue());
        
        return panel;
    }
    
    private JPanel createCaseStatPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Case Statistics"));
        panel.setBackground(new Color(255, 240, 200));
        panel.setOpaque(true);
        
        panel.add(Box.createVerticalStrut(10));
        
        openLabel = new JLabel("Open Cases: 0");
        openLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        openLabel.setForeground(new Color(178, 34, 34));
        panel.add(openLabel);
        panel.add(Box.createVerticalStrut(8));
        
        investigatingLabel = new JLabel("Under Investigation: 0");
        investigatingLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        investigatingLabel.setForeground(new Color(184, 134, 11));
        panel.add(investigatingLabel);
        panel.add(Box.createVerticalStrut(8));
        
        solvedLabel = new JLabel("Solved Cases: 0");
        solvedLabel.setFont(new Font("Arial", Font.BOLD, 16));
        solvedLabel.setForeground(new Color(0, 128, 0));
        panel.add(solvedLabel);
        panel.add(Box.createVerticalStrut(8));
        
        closedLabel = new JLabel("Closed Cases: 0");
        closedLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        panel.add(closedLabel);
        
        panel.add(Box.createVerticalGlue());
        
        return panel;
    }
    
    public void refreshDashboard() {
        criminalCountLabel.setText(String.valueOf(criminalService.getTotalCriminals()));
        recordCountLabel.setText(String.valueOf(crimeRecordService.getTotalCrimeRecords()));
        evidenceCountLabel.setText(String.valueOf(evidenceService.getTotalEvidence()));
        officerCountLabel.setText(String.valueOf(officerService.getTotalOfficers()));
        
        List<CrimeRecord> openCases = crimeRecordService.getCrimeRecordsByStatus("OPEN");
        List<CrimeRecord> solvedCases = crimeRecordService.getCrimeRecordsByStatus("SOLVED");
        List<CrimeRecord> investigatingCases = crimeRecordService.getCrimeRecordsByStatus("UNDER_INVESTIGATION");
        List<CrimeRecord> closedCases = crimeRecordService.getCrimeRecordsByStatus("CLOSED");
        
        openLabel.setText("Open Cases: " + openCases.size());
        investigatingLabel.setText("Under Investigation: " + investigatingCases.size());
        solvedLabel.setText("Solved Cases: " + solvedCases.size());
        closedLabel.setText("Closed Cases: " + closedCases.size());
    }
}
