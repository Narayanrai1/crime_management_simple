package com.crimerecord.gui;

import com.crimerecord.service.EvidenceService;
import com.crimerecord.service.CrimeRecordService;
import com.crimerecord.model.Evidence;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class EvidencePanel extends JPanel {
    private EvidenceService evidenceService;
    private CrimeRecordService crimeRecordService;
    private JTable evidenceTable;
    private DefaultTableModel tableModel;
    private JTextField recordIdField, descriptionField, locationField, foundDateField, officerField;
    private JComboBox<String> typeField, statusField, searchTypeCombo;
    private JCheckBox verifiedCheckBox;
    private JTextField searchField;

    public EvidencePanel(EvidenceService es, CrimeRecordService crs) {
        this.evidenceService = es; this.crimeRecordService = crs;
        setLayout(new BorderLayout(10, 10)); setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JSplitPane sp = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, createFormPanel(), createTablePanel());
        sp.setDividerLocation(350); add(sp, BorderLayout.CENTER); refreshTable();
    }

    private JPanel createFormPanel() {
        JPanel p = new JPanel(); p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createTitledBorder("Add / Update Evidence"));
        p.add(new JLabel("Record ID *:")); recordIdField = new JTextField(20); recordIdField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(recordIdField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Type:")); typeField = new JComboBox<>(new String[]{"PHYSICAL","DOCUMENT","DIGITAL","WITNESS_STATEMENT"}); typeField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(typeField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Description:")); descriptionField = new JTextField(20); descriptionField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(descriptionField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Storage Location:")); locationField = new JTextField(20); locationField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(locationField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Found Date (yyyy-MM-dd) *:")); foundDateField = new JTextField(20); foundDateField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(foundDateField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Officer ID:")); officerField = new JTextField(20); officerField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(officerField); p.add(Box.createVerticalStrut(5));
        verifiedCheckBox = new JCheckBox("Is Verified?"); p.add(verifiedCheckBox); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Status:")); statusField = new JComboBox<>(new String[]{"COLLECTED","ANALYZED","ARCHIVED"}); statusField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(statusField); p.add(Box.createVerticalStrut(15));

        JPanel bp1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        JButton addBtn = new JButton("Add Evidence"); addBtn.setBackground(new Color(46,139,87)); addBtn.setForeground(Color.WHITE);
        JButton updBtn = new JButton("Update Selected"); JButton clrBtn = new JButton("Clear Form");
        addBtn.addActionListener(e -> addEvidence()); updBtn.addActionListener(e -> updateSelected()); clrBtn.addActionListener(e -> clearForm());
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
        JPanel p = new JPanel(new BorderLayout(5, 5)); p.setBorder(BorderFactory.createTitledBorder("Evidence Items"));
        JPanel sp = new JPanel(new FlowLayout(FlowLayout.LEFT)); sp.add(new JLabel("Search:"));
        searchField = new JTextField(15); sp.add(searchField);
        searchTypeCombo = new JComboBox<>(new String[]{"Evidence ID","Record ID","Type"}); sp.add(searchTypeCombo);
        JButton sBtn = new JButton("Search"); sBtn.addActionListener(e -> searchEvidence()); sp.add(sBtn);
        JButton saBtn = new JButton("Show All"); saBtn.addActionListener(e -> refreshTable()); sp.add(saBtn);
        p.add(sp, BorderLayout.NORTH);
        tableModel = new DefaultTableModel(new String[]{"Evidence ID","Record ID","Type","Description","Location","Found Date","Officer","Verified","Status"},0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        evidenceTable = new JTable(tableModel); evidenceTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        evidenceTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); evidenceTable.setAutoCreateRowSorter(true);
        evidenceTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) { if (e.getClickCount()==2) loadSelectedToForm(); }
        });
        p.add(new JScrollPane(evidenceTable), BorderLayout.CENTER);
        return p;
    }

    private void addEvidence() {
        try {
            String rid = recordIdField.getText().trim(), fd = foundDateField.getText().trim();
            if (rid.isEmpty()||fd.isEmpty()) { JOptionPane.showMessageDialog(this,"Fill required fields (*)","Error",JOptionPane.WARNING_MESSAGE); return; }
            LocalDate d; try { d = LocalDate.parse(fd); } catch (DateTimeParseException ex) { JOptionPane.showMessageDialog(this,"Invalid date!","Error",JOptionPane.ERROR_MESSAGE); return; }
            String eid = evidenceService.addEvidence(rid, (String)typeField.getSelectedItem(), descriptionField.getText().trim(), locationField.getText().trim(), d, officerField.getText().trim(), verifiedCheckBox.isSelected(), (String)statusField.getSelectedItem());
            JOptionPane.showMessageDialog(this,"Evidence added! ID: "+eid,"Success",JOptionPane.INFORMATION_MESSAGE);
            clearForm(); refreshTable();
        } catch (Exception e) { JOptionPane.showMessageDialog(this,"Error: "+e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }

    private void updateSelected() {
        int row = evidenceTable.getSelectedRow(); if (row==-1) { JOptionPane.showMessageDialog(this,"Select evidence first","Error",JOptionPane.WARNING_MESSAGE); return; }
        int mr = evidenceTable.convertRowIndexToModel(row); String eid = (String) tableModel.getValueAt(mr,0);
        Evidence ev = evidenceService.getEvidenceById(eid); if (ev==null) { JOptionPane.showMessageDialog(this,"Not found!","Error",JOptionPane.ERROR_MESSAGE); refreshTable(); return; }
        try {
            String fd = foundDateField.getText().trim();
            if (!fd.isEmpty()) { try { ev.setFoundDate(LocalDate.parse(fd)); } catch (DateTimeParseException ex) { JOptionPane.showMessageDialog(this,"Invalid date!","Error",JOptionPane.ERROR_MESSAGE); return; } }
            ev.setRecordId(recordIdField.getText().trim()); ev.setType((String)typeField.getSelectedItem());
            ev.setDescription(descriptionField.getText().trim()); ev.setLocation(locationField.getText().trim());
            ev.setOfficerInCharge(officerField.getText().trim()); ev.setVerified(verifiedCheckBox.isSelected());
            ev.setStatus((String)statusField.getSelectedItem());
            evidenceService.updateEvidence(ev);
            JOptionPane.showMessageDialog(this,"Evidence updated!","Success",JOptionPane.INFORMATION_MESSAGE); refreshTable();
        } catch (Exception e) { JOptionPane.showMessageDialog(this,"Error: "+e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }

    private void loadSelectedToForm() {
        int row = evidenceTable.getSelectedRow(); if (row==-1) return;
        int mr = evidenceTable.convertRowIndexToModel(row); String eid = (String) tableModel.getValueAt(mr,0);
        Evidence ev = evidenceService.getEvidenceById(eid); if (ev==null) return;
        recordIdField.setText(ev.getRecordId()!=null?ev.getRecordId():"");
        descriptionField.setText(ev.getDescription()!=null?ev.getDescription():"");
        locationField.setText(ev.getLocation()!=null?ev.getLocation():"");
        foundDateField.setText(ev.getFoundDate()!=null?ev.getFoundDate().toString():"");
        officerField.setText(ev.getOfficerInCharge()!=null?ev.getOfficerInCharge():"");
        verifiedCheckBox.setSelected(ev.isVerified());
        setCombo(typeField, ev.getType()); setCombo(statusField, ev.getStatus());
    }

    private void searchEvidence() {
        String q = searchField.getText().trim(); if (q.isEmpty()) { refreshTable(); return; }
        String t = (String) searchTypeCombo.getSelectedItem(); List<Evidence> res;
        switch (t) {
            case "Evidence ID": Evidence s = evidenceService.getEvidenceById(q); res = s!=null?List.of(s):List.of(); break;
            case "Record ID": res = evidenceService.getEvidenceByRecordId(q); break;
            case "Type": res = evidenceService.getEvidenceByType(q); break;
            default: res = evidenceService.getAllEvidence();
        }
        populateTable(res); if (res.isEmpty()) JOptionPane.showMessageDialog(this,"No evidence found.","Search",JOptionPane.INFORMATION_MESSAGE);
    }

    private void clearForm() { recordIdField.setText(""); typeField.setSelectedIndex(0); descriptionField.setText(""); locationField.setText(""); foundDateField.setText(""); officerField.setText(""); verifiedCheckBox.setSelected(false); statusField.setSelectedIndex(0); evidenceTable.clearSelection(); }
    private void refreshTable() { populateTable(evidenceService.getAllEvidence()); }
    private void populateTable(List<Evidence> evs) {
        tableModel.setRowCount(0);
        for (Evidence e : evs) tableModel.addRow(new Object[]{e.getEvidenceId(),e.getRecordId(),e.getType(),e.getDescription(),e.getLocation(),e.getFoundDate(),e.getOfficerInCharge(),e.isVerified()?"Yes":"No",e.getStatus()});
    }
    private void deleteSelected() {
        int row = evidenceTable.getSelectedRow(); if (row==-1) { JOptionPane.showMessageDialog(this,"Select evidence","Error",JOptionPane.WARNING_MESSAGE); return; }
        int mr = evidenceTable.convertRowIndexToModel(row); String eid = (String)tableModel.getValueAt(mr,0);
        if (JOptionPane.showConfirmDialog(this,"Delete evidence "+eid+"?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) {
            evidenceService.deleteEvidence(eid); JOptionPane.showMessageDialog(this,"Deleted!","Success",JOptionPane.INFORMATION_MESSAGE); clearForm(); refreshTable();
        }
    }
    private void setCombo(JComboBox<String> c, String v) { if(v!=null) for(int i=0;i<c.getItemCount();i++) if(c.getItemAt(i).equalsIgnoreCase(v)){c.setSelectedIndex(i);return;} }
}
