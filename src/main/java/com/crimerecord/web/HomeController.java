package com.crimerecord.web;

import com.crimerecord.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Home/Dashboard Controller
 */
@Controller
@RequestMapping("/")
public class HomeController {

    @Autowired
    private CriminalService criminalService;

    @Autowired
    private CrimeRecordService crimeRecordService;

    @Autowired
    private EvidenceService evidenceService;

    @Autowired
    private OfficerService officerService;

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("totalCriminals", criminalService.getTotalCriminals());
        model.addAttribute("totalRecords", crimeRecordService.getTotalCrimeRecords());
        model.addAttribute("totalEvidence", evidenceService.getTotalEvidence());
        model.addAttribute("totalOfficers", officerService.getTotalOfficers());
        
        model.addAttribute("openCases", crimeRecordService.getCrimeRecordsByStatus("OPEN").size());
        model.addAttribute("investigatingCases", crimeRecordService.getCrimeRecordsByStatus("UNDER_INVESTIGATION").size());
        model.addAttribute("solvedCases", crimeRecordService.getCrimeRecordsByStatus("SOLVED").size());
        
        return "index";
    }
}
