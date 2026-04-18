package com.crimerecord.gui;

import com.crimerecord.service.OfficerService;
import com.crimerecord.model.Officer;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class OfficerPanel extends JPanel {
    private OfficerService officerService;
    private JTable officerTable;
    private DefaultTableModel tableModel;
    private JTextField firstNameField, lastNameField, badgeField, departmentField, phoneField, emailField, joinDateField;
    private JComboBox<String> rankField, statusField, searchTypeCombo;
    private JTextField searchField;

    public OfficerPanel(OfficerService os) {
        this.officerService = os;
        setLayout(new BorderLayout(10, 10)); setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JSplitPane sp = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, createFormPanel(), createTablePanel());
        sp.setDividerLocation(350); add(sp, BorderLayout.CENTER); refreshTable();
    }

    private JPanel createFormPanel() {
        JPanel p = new JPanel(); p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createTitledBorder("Add / Update Officer"));
        p.add(new JLabel("First Name *:")); firstNameField = new JTextField(20); firstNameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(firstNameField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Last Name *:")); lastNameField = new JTextField(20); lastNameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(lastNameField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Badge Number *:")); badgeField = new JTextField(20); badgeField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(badgeField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Rank:")); rankField = new JComboBox<>(new String[]{"CONSTABLE","SERGEANT","INSPECTOR","COMMISSIONER"}); rankField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(rankField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Department:")); departmentField = new JTextField(20); departmentField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(departmentField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Phone:")); phoneField = new JTextField(20); phoneField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(phoneField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Email:")); emailField = new JTextField(20); emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(emailField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Join Date (yyyy-MM-dd) *:")); joinDateField = new JTextField(20); joinDateField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(joinDateField); p.add(Box.createVerticalStrut(5));
        p.add(new JLabel("Status:")); statusField = new JComboBox<>(new String[]{"ACTIVE","ON_LEAVE","RETIRED"}); statusField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); p.add(statusField); p.add(Box.createVerticalStrut(15));

        JPanel bp1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        JButton addBtn = new JButton("Add Officer"); addBtn.setBackground(new Color(46,139,87)); addBtn.setForeground(Color.WHITE);
        JButton updBtn = new JButton("Update Selected"); JButton clrBtn = new JButton("Clear Form");
        addBtn.addActionListener(e -> addOfficer()); updBtn.addActionListener(e -> updateSelected()); clrBtn.addActionListener(e -> clearForm());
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
        JPanel p = new JPanel(new BorderLayout(5, 5)); p.setBorder(BorderFactory.createTitledBorder("Police Officers"));
        JPanel sp = new JPanel(new FlowLayout(FlowLayout.LEFT)); sp.add(new JLabel("Search:"));
        searchField = new JTextField(15); sp.add(searchField);
        searchTypeCombo = new JComboBox<>(new String[]{"Name","Officer ID","Rank","Department"}); sp.add(searchTypeCombo);
        JButton sBtn = new JButton("Search"); sBtn.addActionListener(e -> searchOfficers()); sp.add(sBtn);
        JButton saBtn = new JButton("Show All"); saBtn.addActionListener(e -> refreshTable()); sp.add(saBtn);
        p.add(sp, BorderLayout.NORTH);
        tableModel = new DefaultTableModel(new String[]{"Officer ID","First Name","Last Name","Badge","Rank","Department","Phone","Email","Status"},0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        officerTable = new JTable(tableModel); officerTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        officerTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); officerTable.setAutoCreateRowSorter(true);
        officerTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) { if (e.getClickCount()==2) loadSelectedToForm(); }
        });
        p.add(new JScrollPane(officerTable), BorderLayout.CENTER);
        return p;
    }

    private void addOfficer() {
        try {
            String fn = firstNameField.getText().trim(), ln = lastNameField.getText().trim(), bg = badgeField.getText().trim(), jd = joinDateField.getText().trim();
            if (fn.isEmpty()||ln.isEmpty()||bg.isEmpty()||jd.isEmpty()) { JOptionPane.showMessageDialog(this,"Fill required fields (*)","Error",JOptionPane.WARNING_MESSAGE); return; }
            LocalDate d; try { d = LocalDate.parse(jd); } catch (DateTimeParseException ex) { JOptionPane.showMessageDialog(this,"Invalid date!","Error",JOptionPane.ERROR_MESSAGE); return; }
            String oid = officerService.addOfficer(fn, ln, bg, (String)rankField.getSelectedItem(), departmentField.getText().trim(), phoneField.getText().trim(), emailField.getText().trim(), d, (String)statusField.getSelectedItem());
            JOptionPane.showMessageDialog(this,"Officer added! ID: "+oid,"Success",JOptionPane.INFORMATION_MESSAGE);
            clearForm(); refreshTable();
        } catch (Exception e) { JOptionPane.showMessageDialog(this,"Error: "+e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }

    private void updateSelected() {
        int row = officerTable.getSelectedRow(); if (row==-1) { JOptionPane.showMessageDialog(this,"Select an officer first","Error",JOptionPane.WARNING_MESSAGE); return; }
        int mr = officerTable.convertRowIndexToModel(row); String oid = (String) tableModel.getValueAt(mr,0);
        Officer o = officerService.getOfficerById(oid); if (o==null) { JOptionPane.showMessageDialog(this,"Not found!","Error",JOptionPane.ERROR_MESSAGE); refreshTable(); return; }
        try {
            String jd = joinDateField.getText().trim();
            if (!jd.isEmpty()) { try { o.setJoinDate(LocalDate.parse(jd)); } catch (DateTimeParseException ex) { JOptionPane.showMessageDialog(this,"Invalid date!","Error",JOptionPane.ERROR_MESSAGE); return; } }
            o.setFirstName(firstNameField.getText().trim()); o.setLastName(lastNameField.getText().trim());
            o.setBadgeNumber(badgeField.getText().trim()); o.setRank((String)rankField.getSelectedItem());
            o.setDepartment(departmentField.getText().trim()); o.setPhoneNumber(phoneField.getText().trim());
            o.setEmail(emailField.getText().trim()); o.setStatus((String)statusField.getSelectedItem());
            officerService.updateOfficer(o);
            JOptionPane.showMessageDialog(this,"Officer updated!","Success",JOptionPane.INFORMATION_MESSAGE); refreshTable();
        } catch (Exception e) { JOptionPane.showMessageDialog(this,"Error: "+e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }

    private void loadSelectedToForm() {
        int row = officerTable.getSelectedRow(); if (row==-1) return;
        int mr = officerTable.convertRowIndexToModel(row); String oid = (String) tableModel.getValueAt(mr,0);
        Officer o = officerService.getOfficerById(oid); if (o==null) return;
        firstNameField.setText(o.getFirstName()!=null?o.getFirstName():""); lastNameField.setText(o.getLastName()!=null?o.getLastName():"");
        badgeField.setText(o.getBadgeNumber()!=null?o.getBadgeNumber():""); departmentField.setText(o.getDepartment()!=null?o.getDepartment():"");
        phoneField.setText(o.getPhoneNumber()!=null?o.getPhoneNumber():""); emailField.setText(o.getEmail()!=null?o.getEmail():"");
        joinDateField.setText(o.getJoinDate()!=null?o.getJoinDate().toString():"");
        setCombo(rankField, o.getRank()); setCombo(statusField, o.getStatus());
    }

    private void searchOfficers() {
        String q = searchField.getText().trim(); if (q.isEmpty()) { refreshTable(); return; }
        String t = (String) searchTypeCombo.getSelectedItem(); List<Officer> res;
        switch (t) {
            case "Officer ID": Officer s = officerService.getOfficerById(q); res = s!=null?List.of(s):List.of(); break;
            case "Rank": res = officerService.getOfficersByRank(q); break;
            case "Department": res = officerService.getOfficersByDepartment(q); break;
            case "Name": default:
                String lq = q.toLowerCase(); List<Officer> all = officerService.getAllOfficers();
                res = all.stream().filter(o -> o.getFirstName().toLowerCase().contains(lq)||o.getLastName().toLowerCase().contains(lq)).toList(); break;
        }
        populateTable(res); if (res.isEmpty()) JOptionPane.showMessageDialog(this,"No officers found.","Search",JOptionPane.INFORMATION_MESSAGE);
    }

    private void clearForm() { firstNameField.setText(""); lastNameField.setText(""); badgeField.setText(""); rankField.setSelectedIndex(0); departmentField.setText(""); phoneField.setText(""); emailField.setText(""); joinDateField.setText(""); statusField.setSelectedIndex(0); officerTable.clearSelection(); }
    private void refreshTable() { populateTable(officerService.getAllOfficers()); }
    private void populateTable(List<Officer> officers) {
        tableModel.setRowCount(0);
        for (Officer o : officers) tableModel.addRow(new Object[]{o.getOfficerId(),o.getFirstName(),o.getLastName(),o.getBadgeNumber(),o.getRank(),o.getDepartment(),o.getPhoneNumber(),o.getEmail(),o.getStatus()});
    }
    private void deleteSelected() {
        int row = officerTable.getSelectedRow(); if (row==-1) { JOptionPane.showMessageDialog(this,"Select an officer","Error",JOptionPane.WARNING_MESSAGE); return; }
        int mr = officerTable.convertRowIndexToModel(row); String oid = (String)tableModel.getValueAt(mr,0);
        if (JOptionPane.showConfirmDialog(this,"Delete officer "+oid+"?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) {
            officerService.deleteOfficer(oid); JOptionPane.showMessageDialog(this,"Deleted!","Success",JOptionPane.INFORMATION_MESSAGE); clearForm(); refreshTable();
        }
    }
    private void setCombo(JComboBox<String> c, String v) { if(v!=null) for(int i=0;i<c.getItemCount();i++) if(c.getItemAt(i).equalsIgnoreCase(v)){c.setSelectedIndex(i);return;} }
}
