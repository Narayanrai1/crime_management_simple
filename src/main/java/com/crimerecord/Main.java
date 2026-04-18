package com.crimerecord;

import com.crimerecord.gui.CrimeRecordManagementGUI;
import javax.swing.SwingUtilities;

/**
 * Main entry point for the Crime Record Management System
 */
public class Main {
    
    public static void main(String[] args) {
        // Launch GUI Application on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new CrimeRecordManagementGUI());
    }
}
