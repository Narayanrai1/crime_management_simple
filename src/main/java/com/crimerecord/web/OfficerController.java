package com.crimerecord.web;

import com.crimerecord.model.Officer;
import com.crimerecord.service.OfficerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

/**
 * Officer Management Controller
 */
@Controller
@RequestMapping("/officers")
public class OfficerController {

    @Autowired
    private OfficerService officerService;

    @GetMapping
    public String listOfficers(Model model) {
        List<Officer> officers = officerService.getAllOfficers();
        model.addAttribute("officers", officers);
        model.addAttribute("totalOfficers", officers.size());
        return "officers/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("officer", new Officer());
        return "officers/form";
    }

    @PostMapping("/save")
    public String saveOfficer(
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam String badgeNumber,
            @RequestParam String rank,
            @RequestParam String department,
            @RequestParam String phone,
            @RequestParam String email,
            @RequestParam String joinDate,
            @RequestParam String status) {
        try {
            LocalDate date = LocalDate.parse(joinDate);
            officerService.addOfficer(firstName, lastName, badgeNumber, rank, department, phone, email, date, status);
            return "redirect:/officers";
        } catch (Exception e) {
            return "redirect:/officers/add?error=" + e.getMessage();
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteOfficer(@PathVariable String id) {
        officerService.deleteOfficer(id);
        return "redirect:/officers";
    }

    @GetMapping("/view/{id}")
    public String viewOfficer(@PathVariable String id, Model model) {
        Officer officer = officerService.getOfficerById(id);
        if (officer != null) {
            model.addAttribute("officer", officer);
            return "officers/view";
        }
        return "redirect:/officers";
    }
}
