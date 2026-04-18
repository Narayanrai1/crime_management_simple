package com.crimerecord.gui;

import com.crimerecord.service.CriminalService;
import com.crimerecord.model.Criminal;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class CriminalPanel extends JPanel {
    
    private CriminalService criminalService;
    private JTable criminalTable;
    private DefaultTableModel tableModel;
    
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField dobField;
    private JComboBox<String> genderField;
    private JTextField addressField;
    private JTextField phoneField;
    private JTextField emailField;
    private JComboBox<String> statusField;
    
    // Search fields
    private JTextField searchField;
    private JComboBox<String> searchTypeCombo;
    
    public CriminalPanel(CriminalService criminalService) {
        this.criminalService = criminalService;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create left panel for form
        JPanel leftPanel = createFormPanel();
        
        // Create right panel for table
        JPanel rightPanel = createTablePanel();
        
        // Split pane
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        splitPane.setDividerLocation(350);
        
        add(splitPane, BorderLayout.CENTER);
        
        refreshTable();
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Add / Update Criminal"));
        
        // First Name
        panel.add(createLabel("First Name *:"));
        firstNameField = new JTextField(20);
        firstNameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        panel.add(firstNameField);
        panel.add(Box.createVerticalStrut(5));
        
        // Last Name
        panel.add(createLabel("Last Name *:"));
        lastNameField = new JTextField(20);
        lastNameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        panel.add(lastNameField);
        panel.add(Box.createVerticalStrut(5));
        
        // DOB
        panel.add(createLabel("Date of Birth (yyyy-MM-dd) *:"));
        dobField = new JTextField(20);
        dobField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        panel.add(dobField);
        panel.add(Box.createVerticalStrut(5));
        
        // Gender
        panel.add(createLabel("Gender:"));
        genderField = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        genderField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        panel.add(genderField);
        panel.add(Box.createVerticalStrut(5));
        
        // Address
        panel.add(createLabel("Address:"));
        addressField = new JTextField(20);
        addressField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        panel.add(addressField);
        panel.add(Box.createVerticalStrut(5));
        
        // Phone
        panel.add(createLabel("Phone Number:"));
        phoneField = new JTextField(20);
        phoneField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        panel.add(phoneField);
        panel.add(Box.createVerticalStrut(5));
        
        // Email
        panel.add(createLabel("Email:"));
        emailField = new JTextField(20);
        emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        panel.add(emailField);
        panel.add(Box.createVerticalStrut(5));
        
        // Status
        panel.add(createLabel("Status:"));
        statusField = new JComboBox<>(new String[]{"ACTIVE", "ARRESTED", "DECEASED", "RELEASED"});
        statusField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        panel.add(statusField);
        panel.add(Box.createVerticalStrut(15));
        
        // Buttons row 1
        JPanel buttonPanel1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        JButton addButton = new JButton("Add Criminal");
        JButton updateButton = new JButton("Update Selected");
        JButton clearButton = new JButton("Clear Form");
        
        addButton.setBackground(new Color(46, 139, 87));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        
        addButton.addActionListener(e -> addCriminal());
        updateButton.addActionListener(e -> updateSelected());
        clearButton.addActionListener(e -> clearForm());
        
        buttonPanel1.add(addButton);
        buttonPanel1.add(updateButton);
        buttonPanel1.add(clearButton);
        panel.add(buttonPanel1);
        
        panel.add(Box.createVerticalStrut(5));
        
        // Buttons row 2
        JPanel buttonPanel2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        JButton deleteButton = new JButton("Delete Selected");
        JButton refreshButton = new JButton("Refresh");
        JButton loadButton = new JButton("Load Selected");
        
        deleteButton.setBackground(new Color(178, 34, 34));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);
        
        deleteButton.addActionListener(e -> deleteSelected());
        refreshButton.addActionListener(e -> refreshTable());
        loadButton.addActionListener(e -> loadSelectedToForm());
        
        buttonPanel2.add(loadButton);
        buttonPanel2.add(deleteButton);
        buttonPanel2.add(refreshButton);
        panel.add(buttonPanel2);
        
        panel.add(Box.createVerticalGlue());
        
        return panel;
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Criminal Records"));
        
        // Search bar at top
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search:"));
        searchField = new JTextField(15);
        searchPanel.add(searchField);
        searchTypeCombo = new JComboBox<>(new String[]{"Name", "ID", "Status"});
        searchPanel.add(searchTypeCombo);
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(e -> searchCriminals());
        searchPanel.add(searchButton);
        JButton showAllButton = new JButton("Show All");
        showAllButton.addActionListener(e -> refreshTable());
        searchPanel.add(showAllButton);
        panel.add(searchPanel, BorderLayout.NORTH);
        
        // Table model with columns
        tableModel = new DefaultTableModel(
            new String[]{"ID", "First Name", "Last Name", "DOB", "Gender", "Address", "Phone", "Email", "Status"},
            0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        criminalTable = new JTable(tableModel);
        criminalTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        criminalTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        criminalTable.setAutoCreateRowSorter(true);
        
        // Double-click to load into form
        criminalTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    loadSelectedToForm();
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(criminalTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Status bar at bottom
        JLabel statusBar = new JLabel(" Total records: 0");
        panel.add(statusBar, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void addCriminal() {
        try {
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String dob = dobField.getText().trim();
            String gender = (String) genderField.getSelectedItem();
            String address = addressField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            String status = (String) statusField.getSelectedItem();
            
            // Validate required fields
            if (firstName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "First Name is required!", "Validation Error", JOptionPane.WARNING_MESSAGE);
                firstNameField.requestFocus();
                return;
            }
            if (lastName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Last Name is required!", "Validation Error", JOptionPane.WARNING_MESSAGE);
                lastNameField.requestFocus();
                return;
            }
            if (dob.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Date of Birth is required!", "Validation Error", JOptionPane.WARNING_MESSAGE);
                dobField.requestFocus();
                return;
            }
            
            // Validate date format
            LocalDate dobDate;
            try {
                dobDate = LocalDate.parse(dob);
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Invalid date format! Use yyyy-MM-dd (e.g., 1990-05-15)", "Date Error", JOptionPane.ERROR_MESSAGE);
                dobField.requestFocus();
                return;
            }
            
            String criminalId = criminalService.addCriminal(firstName, lastName, dobDate, gender, address, phone, email, status);
            
            JOptionPane.showMessageDialog(this, 
                "Criminal added successfully!\nID: " + criminalId, 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
            refreshTable();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error adding criminal: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void updateSelected() {
        int row = criminalTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a criminal from the table first, then modify the form fields.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Convert view row to model row (in case of sorting)
        int modelRow = criminalTable.convertRowIndexToModel(row);
        String criminalId = (String) tableModel.getValueAt(modelRow, 0);
        Criminal criminal = criminalService.getCriminalById(criminalId);
        
        if (criminal == null) {
            JOptionPane.showMessageDialog(this, "Criminal not found! Please refresh.", "Error", JOptionPane.ERROR_MESSAGE);
            refreshTable();
            return;
        }
        
        try {
            // Update from form fields
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String dob = dobField.getText().trim();
            
            if (firstName.isEmpty() || lastName.isEmpty() || dob.isEmpty()) {
                JOptionPane.showMessageDialog(this, "First Name, Last Name, and DOB are required!", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            LocalDate dobDate;
            try {
                dobDate = LocalDate.parse(dob);
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Invalid date format! Use yyyy-MM-dd", "Date Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            criminal.setFirstName(firstName);
            criminal.setLastName(lastName);
            criminal.setDateOfBirth(dobDate);
            criminal.setGender((String) genderField.getSelectedItem());
            criminal.setAddress(addressField.getText().trim());
            criminal.setPhoneNumber(phoneField.getText().trim());
            criminal.setEmail(emailField.getText().trim());
            criminal.setStatus((String) statusField.getSelectedItem());
            
            criminalService.updateCriminal(criminal);
            
            JOptionPane.showMessageDialog(this, "Criminal " + criminalId + " updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            refreshTable();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating criminal: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadSelectedToForm() {
        int row = criminalTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a criminal from the table.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int modelRow = criminalTable.convertRowIndexToModel(row);
        String criminalId = (String) tableModel.getValueAt(modelRow, 0);
        Criminal criminal = criminalService.getCriminalById(criminalId);
        
        if (criminal != null) {
            firstNameField.setText(criminal.getFirstName());
            lastNameField.setText(criminal.getLastName());
            dobField.setText(criminal.getDateOfBirth() != null ? criminal.getDateOfBirth().toString() : "");
            
            // Set gender
            String gender = criminal.getGender();
            if (gender != null) {
                for (int i = 0; i < genderField.getItemCount(); i++) {
                    if (genderField.getItemAt(i).equalsIgnoreCase(gender)) {
                        genderField.setSelectedIndex(i);
                        break;
                    }
                }
            }
            
            addressField.setText(criminal.getAddress() != null ? criminal.getAddress() : "");
            phoneField.setText(criminal.getPhoneNumber() != null ? criminal.getPhoneNumber() : "");
            emailField.setText(criminal.getEmail() != null ? criminal.getEmail() : "");
            
            // Set status
            String status = criminal.getStatus();
            if (status != null) {
                for (int i = 0; i < statusField.getItemCount(); i++) {
                    if (statusField.getItemAt(i).equalsIgnoreCase(status)) {
                        statusField.setSelectedIndex(i);
                        break;
                    }
                }
            }
        }
    }
    
    private void searchCriminals() {
        String query = searchField.getText().trim();
        if (query.isEmpty()) {
            refreshTable();
            return;
        }
        
        String searchType = (String) searchTypeCombo.getSelectedItem();
        List<Criminal> results;
        
        switch (searchType) {
            case "ID":
                Criminal single = criminalService.getCriminalById(query);
                results = single != null ? List.of(single) : List.of();
                break;
            case "Status":
                results = criminalService.getCriminalsByStatus(query);
                break;
            case "Name":
            default:
                // Search by first or last name (partial match)
                List<Criminal> all = criminalService.getAllCriminals();
                String lowerQuery = query.toLowerCase();
                results = all.stream()
                    .filter(c -> c.getFirstName().toLowerCase().contains(lowerQuery) || 
                                 c.getLastName().toLowerCase().contains(lowerQuery))
                    .toList();
                break;
        }
        
        populateTable(results);
    }
    
    private void clearForm() {
        firstNameField.setText("");
        lastNameField.setText("");
        dobField.setText("");
        genderField.setSelectedIndex(0);
        addressField.setText("");
        phoneField.setText("");
        emailField.setText("");
        statusField.setSelectedIndex(0);
        criminalTable.clearSelection();
    }
    
    private void refreshTable() {
        List<Criminal> criminals = criminalService.getAllCriminals();
        populateTable(criminals);
    }
    
    private void populateTable(List<Criminal> criminals) {
        tableModel.setRowCount(0);
        
        for (Criminal c : criminals) {
            tableModel.addRow(new Object[]{
                c.getCriminalId(),
                c.getFirstName(),
                c.getLastName(),
                c.getDateOfBirth(),
                c.getGender(),
                c.getAddress(),
                c.getPhoneNumber(),
                c.getEmail(),
                c.getStatus()
            });
        }
        
        // Update status bar
        Component parent = criminalTable.getParent();
        while (parent != null && !(parent instanceof JPanel && ((JPanel) parent).getBorder() != null)) {
            parent = parent.getParent();
        }
        if (parent instanceof JPanel) {
            for (Component comp : ((JPanel) parent).getComponents()) {
                if (comp instanceof JLabel) {
                    ((JLabel) comp).setText(" Total records: " + criminals.size());
                }
            }
        }
    }
    
    private void deleteSelected() {
        int row = criminalTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a criminal to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int modelRow = criminalTable.convertRowIndexToModel(row);
        String criminalId = (String) tableModel.getValueAt(modelRow, 0);
        String name = tableModel.getValueAt(modelRow, 1) + " " + tableModel.getValueAt(modelRow, 2);
        
        int result = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete criminal:\n" + criminalId + " - " + name + "?", 
            "Confirm Deletion", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        
        if (result == JOptionPane.YES_OPTION) {
            criminalService.deleteCriminal(criminalId);
            JOptionPane.showMessageDialog(this, "Criminal " + criminalId + " deleted successfully!", "Deleted", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
            refreshTable();
        }
    }
    
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }
}
