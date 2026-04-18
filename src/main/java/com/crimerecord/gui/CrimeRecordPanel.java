package com.crimerecord.gui;

import com.crimerecord.service.CrimeRecordService;
import com.crimerecord.service.CriminalService;
import com.crimerecord.service.OfficerService;
import com.crimerecord.model.CrimeRecord;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class CrimeRecordPanel extends JPanel {
    private CrimeRecordService crimeRecordService;
    private CriminalService criminalService;
    private OfficerService officerService;
    private JTable recordTable;
    private DefaultTableModel tableModel;
    private JTextField criminalIdField, crimeTypeField, descriptionField, crimeDateField, locationField, officerIdField;
    private JComboBox<String> severityField, statusField, searchTypeCombo;
    private JTextField searchField;

    public CrimeRecordPanel(CrimeRecordService crs, CriminalService cs, OfficerService os) {
        this.crimeRecordService = crs; this.criminalService = cs; this.officerService = os;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JSplitPane sp = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, createFormPanel(), createTablePanel());
        sp.setDividerLocation(350);
        add(sp, BorderLayout.CENTER);
        refreshTable();
    }

    private JPanel createFormPanel() {
        JPanel p = new JPanel(); p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createTitledBorder("Add / Update Crime Record"));
        p.add(new JLabel("Criminal ID *:")); criminalIdField = new JTextField(20); criminalIdField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(criminalIdField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Crime Type *:")); crimeTypeField = new JTextField(20); crimeTypeField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(crimeTypeField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Description:")); descriptionField = new JTextField(20); descriptionField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(descriptionField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Crime Date (yyyy-MM-dd) *:")); crimeDateField = new JTextField(20); crimeDateField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(crimeDateField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Location:")); locationField = new JTextField(20); locationField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(locationField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Severity:")); severityField = new JComboBox<>(new String[]{"LOW","MEDIUM","HIGH","CRITICAL"}); severityField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(severityField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Status:")); statusField = new JComboBox<>(new String[]{"OPEN","UNDER_INVESTIGATION","CLOSED","SOLVED"}); statusField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(statusField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Officer ID:")); officerIdField = new JTextField(20); officerIdField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(officerIdField); p.add(Box.createVerticalStrut(15));

        JPanel bp1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        JButton addBtn = new JButton("Add Record"); addBtn.setBackground(new Color(46,139,87)); addBtn.setForeground(Color.WHITE);
        JButton updBtn = new JButton("Update Selected"); JButton clrBtn = new JButton("Clear Form");
        addBtn.addActionListener(e -> addRecord()); updBtn.addActionListener(e -> updateSelected()); clrBtn.addActionListener(e -> clearForm());
        bp1.add(addBtn); bp1.add(updBtn); bp1.add(clrBtn); p.add(bp1); p.add(Box.createVerticalStrut(5));

        JPanel bp2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        JButton delBtn = new JButton("Delete Selected"); delBtn.setBackground(new Color(178,34,34)); delBtn.setForeground(Color.WHITE);
        JButton refBtn = new JButton("Refresh"); JButton ldBtn = new JButton("Load Selected");
        delBtn.addActionListener(e -> deleteSelected()); refBtn.addActionListener(e -> refreshTable()); ldBtn.addActionListener(e -> loadSelectedToForm());
        bp2.add(ldBtn); bp2.add(delBtn); bp2.add(refBtn); p.add(bp2);
        p.add(Box.createVerticalGlue());
        return p;
    }

    private JPanel createTablePanel() {
        JPanel p = new JPanel(new BorderLayout(5, 5)); p.setBorder(BorderFactory.createTitledBorder("Crime Records"));
        JPanel sp = new JPanel(new FlowLayout(FlowLayout.LEFT)); sp.add(new JLabel("Search:"));
        searchField = new JTextField(15); sp.add(searchField);
        searchTypeCombo = new JComboBox<>(new String[]{"Criminal ID","Record ID","Crime Type","Status"}); sp.add(searchTypeCombo);
        JButton sBtn = new JButton("Search"); sBtn.addActionListener(e -> searchRecords()); sp.add(sBtn);
        JButton saBtn = new JButton("Show All"); saBtn.addActionListener(e -> refreshTable()); sp.add(saBtn);
        p.add(sp, BorderLayout.NORTH);
        tableModel = new DefaultTableModel(new String[]{"Record ID","Criminal ID","Crime Type","Date","Location","Severity","Status","Officer"},0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        recordTable = new JTable(tableModel); recordTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        recordTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); recordTable.setAutoCreateRowSorter(true);
        recordTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) { if (e.getClickCount()==2) loadSelectedToForm(); }
        });
        p.add(new JScrollPane(recordTable), BorderLayout.CENTER);
        return p;
    }

    private void addRecord() {
        try {
            String cid = criminalIdField.getText().trim(), ct = crimeTypeField.getText().trim(), cd = crimeDateField.getText().trim();
            if (cid.isEmpty()||ct.isEmpty()||cd.isEmpty()) { JOptionPane.showMessageDialog(this,"Fill all required fields (*)","Error",JOptionPane.WARNING_MESSAGE); return; }
            LocalDate d; try { d = LocalDate.parse(cd); } catch (DateTimeParseException ex) { JOptionPane.showMessageDialog(this,"Invalid date! Use yyyy-MM-dd","Error",JOptionPane.ERROR_MESSAGE); return; }
            String rid = crimeRecordService.addCrimeRecord(cid, ct, descriptionField.getText().trim(), d, locationField.getText().trim(), (String)severityField.getSelectedItem(), (String)statusField.getSelectedItem(), officerIdField.getText().trim());
            JOptionPane.showMessageDialog(this,"Crime Record added! ID: "+rid,"Success",JOptionPane.INFORMATION_MESSAGE);
            clearForm(); refreshTable();
        } catch (Exception e) { JOptionPane.showMessageDialog(this,"Error: "+e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }

    private void updateSelected() {
        int row = recordTable.getSelectedRow(); if (row==-1) { JOptionPane.showMessageDialog(this,"Select a record first","Error",JOptionPane.WARNING_MESSAGE); return; }
        int mr = recordTable.convertRowIndexToModel(row); String rid = (String) tableModel.getValueAt(mr,0);
        CrimeRecord r = crimeRecordService.getCrimeRecordById(rid); if (r==null) { JOptionPane.showMessageDialog(this,"Record not found!","Error",JOptionPane.ERROR_MESSAGE); refreshTable(); return; }
        try {
            String cd = crimeDateField.getText().trim();
            if (!cd.isEmpty()) { try { r.setCrimeDate(LocalDate.parse(cd)); } catch (DateTimeParseException ex) { JOptionPane.showMessageDialog(this,"Invalid date!","Error",JOptionPane.ERROR_MESSAGE); return; } }
            r.setCriminalId(criminalIdField.getText().trim()); r.setCrimeType(crimeTypeField.getText().trim());
            r.setDescription(descriptionField.getText().trim()); r.setLocation(locationField.getText().trim());
            r.setSeverity((String)severityField.getSelectedItem()); r.setStatus((String)statusField.getSelectedItem());
            r.setInvestigatingOfficerId(officerIdField.getText().trim());
            crimeRecordService.updateCrimeRecord(r);
            JOptionPane.showMessageDialog(this,"Record updated!","Success",JOptionPane.INFORMATION_MESSAGE); refreshTable();
        } catch (Exception e) { JOptionPane.showMessageDialog(this,"Error: "+e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }

    private void loadSelectedToForm() {
        int row = recordTable.getSelectedRow(); if (row==-1) return;
        int mr = recordTable.convertRowIndexToModel(row); String rid = (String) tableModel.getValueAt(mr,0);
        CrimeRecord r = crimeRecordService.getCrimeRecordById(rid); if (r==null) return;
        criminalIdField.setText(r.getCriminalId()!=null?r.getCriminalId():""); crimeTypeField.setText(r.getCrimeType()!=null?r.getCrimeType():"");
        descriptionField.setText(r.getDescription()!=null?r.getDescription():""); crimeDateField.setText(r.getCrimeDate()!=null?r.getCrimeDate().toString():"");
        locationField.setText(r.getLocation()!=null?r.getLocation():""); officerIdField.setText(r.getInvestigatingOfficerId()!=null?r.getInvestigatingOfficerId():"");
        setCombo(severityField, r.getSeverity()); setCombo(statusField, r.getStatus());
    }

    private void searchRecords() {
        String q = searchField.getText().trim(); if (q.isEmpty()) { refreshTable(); return; }
        String t = (String) searchTypeCombo.getSelectedItem(); List<CrimeRecord> res;
        switch (t) {
            case "Record ID": CrimeRecord s = crimeRecordService.getCrimeRecordById(q); res = s!=null?List.of(s):List.of(); break;
            case "Criminal ID": res = crimeRecordService.getCrimeRecordsByCriminalId(q); break;
            case "Crime Type": res = crimeRecordService.getCrimeRecordsByType(q); break;
            case "Status": res = crimeRecordService.getCrimeRecordsByStatus(q); break;
            default: res = crimeRecordService.getAllCrimeRecords();
        }
        populateTable(res); if (res.isEmpty()) JOptionPane.showMessageDialog(this,"No records found.","Search",JOptionPane.INFORMATION_MESSAGE);
    }

    private void clearForm() { criminalIdField.setText(""); crimeTypeField.setText(""); descriptionField.setText(""); crimeDateField.setText(""); locationField.setText(""); severityField.setSelectedIndex(0); statusField.setSelectedIndex(0); officerIdField.setText(""); recordTable.clearSelection(); }
    private void refreshTable() { populateTable(crimeRecordService.getAllCrimeRecords()); }
    private void populateTable(List<CrimeRecord> records) {
        tableModel.setRowCount(0);
        for (CrimeRecord r : records) tableModel.addRow(new Object[]{r.getRecordId(),r.getCriminalId(),r.getCrimeType(),r.getCrimeDate(),r.getLocation(),r.getSeverity(),r.getStatus(),r.getInvestigatingOfficerId()});
    }
    private void deleteSelected() {
        int row = recordTable.getSelectedRow(); if (row==-1) { JOptionPane.showMessageDialog(this,"Select a record","Error",JOptionPane.WARNING_MESSAGE); return; }
        int mr = recordTable.convertRowIndexToModel(row); String rid = (String)tableModel.getValueAt(mr,0);
        if (JOptionPane.showConfirmDialog(this,"Delete record "+rid+"?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) {
            crimeRecordService.deleteCrimeRecord(rid); JOptionPane.showMessageDialog(this,"Deleted!","Success",JOptionPane.INFORMATION_MESSAGE); clearForm(); refreshTable();
        }
    }
    private void setCombo(JComboBox<String> c, String v) { if(v!=null) for(int i=0;i<c.getItemCount();i++) if(c.getItemAt(i).equalsIgnoreCase(v)){c.setSelectedIndex(i);return;} }
}
