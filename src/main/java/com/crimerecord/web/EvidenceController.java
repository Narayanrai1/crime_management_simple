package com.crimerecord.web;

import com.crimerecord.model.Evidence;
import com.crimerecord.service.EvidenceService;
import com.crimerecord.service.CrimeRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

/**
 * Evidence Management Controller
 */
@Controller
@RequestMapping("/evidence")
public class EvidenceController {

    @Autowired
    private EvidenceService evidenceService;

    @Autowired
    private CrimeRecordService crimeRecordService;

    @GetMapping
    public String listEvidence(Model model) {
        List<Evidence> evidences = evidenceService.getAllEvidence();
        model.addAttribute("evidences", evidences);
        model.addAttribute("totalEvidence", evidences.size());
        return "evidence/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("records", crimeRecordService.getAllCrimeRecords());
        model.addAttribute("evidence", new Evidence());
        return "evidence/form";
    }

    @PostMapping("/save")
    public String saveEvidence(
            @RequestParam String recordId,
            @RequestParam String type,
            @RequestParam String description,
            @RequestParam String location,
            @RequestParam String foundDate,
            @RequestParam String officerInCharge,
            @RequestParam(required = false) boolean verified,
            @RequestParam String status) {
        try {
            LocalDate date = LocalDate.parse(foundDate);
            evidenceService.addEvidence(recordId, type, description, location, date, officerInCharge, verified, status);
            return "redirect:/evidence";
        } catch (Exception e) {
            return "redirect:/evidence/add?error=" + e.getMessage();
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteEvidence(@PathVariable String id) {
        evidenceService.deleteEvidence(id);
        return "redirect:/evidence";
    }

    @GetMapping("/view/{id}")
    public String viewEvidence(@PathVariable String id, Model model) {
        Evidence evidence = evidenceService.getEvidenceById(id);
        if (evidence != null) {
            model.addAttribute("evidence", evidence);
            return "evidence/view";
        }
        return "redirect:/evidence";
    }
}
