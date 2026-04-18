package com.crimerecord.web;

import com.crimerecord.model.Criminal;
import com.crimerecord.service.CriminalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

/**
 * Criminal Management Controller
 */
@Controller
@RequestMapping("/criminals")
public class CriminalController {

    @Autowired
    private CriminalService criminalService;

    @GetMapping
    public String listCriminals(Model model) {
        List<Criminal> criminals = criminalService.getAllCriminals();
        model.addAttribute("criminals", criminals);
        model.addAttribute("totalCriminals", criminals.size());
        return "criminals/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("criminal", new Criminal());
        return "criminals/form";
    }

    @PostMapping("/save")
    public String saveCriminal(
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam String dob,
            @RequestParam String gender,
            @RequestParam String address,
            @RequestParam String phone,
            @RequestParam String email,
            @RequestParam String status) {
        try {
            LocalDate dateOfBirth = LocalDate.parse(dob);
            criminalService.addCriminal(firstName, lastName, dateOfBirth, gender, address, phone, email, status);
            return "redirect:/criminals";
        } catch (Exception e) {
            return "redirect:/criminals/add?error=" + e.getMessage();
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteCriminal(@PathVariable String id) {
        criminalService.deleteCriminal(id);
        return "redirect:/criminals";
    }

    @GetMapping("/view/{id}")
    public String viewCriminal(@PathVariable String id, Model model) {
        Criminal criminal = criminalService.getCriminalById(id);
        if (criminal != null) {
            model.addAttribute("criminal", criminal);
            return "criminals/view";
        }
        return "redirect:/criminals";
    }
}
