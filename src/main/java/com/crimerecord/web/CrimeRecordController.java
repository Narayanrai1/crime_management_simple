package com.crimerecord.web;

import com.crimerecord.model.CrimeRecord;
import com.crimerecord.service.CrimeRecordService;
import com.crimerecord.service.CriminalService;
import com.crimerecord.service.OfficerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

/**
 * Crime Record Management Controller
 */
@Controller
@RequestMapping("/records")
public class CrimeRecordController {

    @Autowired
    private CrimeRecordService crimeRecordService;

    @Autowired
    private CriminalService criminalService;

    @Autowired
    private OfficerService officerService;

    @GetMapping
    public String listRecords(Model model) {
        List<CrimeRecord> records = crimeRecordService.getAllCrimeRecords();
        model.addAttribute("records", records);
        model.addAttribute("totalRecords", records.size());
        return "records/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("criminals", criminalService.getAllCriminals());
        model.addAttribute("officers", officerService.getAllOfficers());
        model.addAttribute("record", new CrimeRecord());
        return "records/form";
    }

    @PostMapping("/save")
    public String saveRecord(
            @RequestParam String criminalId,
            @RequestParam String crimeType,
            @RequestParam String description,
            @RequestParam String crimeDate,
            @RequestParam String location,
            @RequestParam String severity,
            @RequestParam String status,
            @RequestParam String officerId) {
        try {
            LocalDate date = LocalDate.parse(crimeDate);
            crimeRecordService.addCrimeRecord(criminalId, crimeType, description, date, location, severity, status, officerId);
            return "redirect:/records";
        } catch (Exception e) {
            return "redirect:/records/add?error=" + e.getMessage();
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteRecord(@PathVariable String id) {
        crimeRecordService.deleteCrimeRecord(id);
        return "redirect:/records";
    }

    @GetMapping("/view/{id}")
    public String viewRecord(@PathVariable String id, Model model) {
        CrimeRecord record = crimeRecordService.getCrimeRecordById(id);
        if (record != null) {
            model.addAttribute("record", record);
            return "records/view";
        }
        return "redirect:/records";
    }
}
