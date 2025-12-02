package com.example.demospringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demospringboot.entity.Manual;
import com.example.demospringboot.entity.Matic;
import com.example.demospringboot.service.ManualService;
import com.example.demospringboot.service.MaticService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("")
public class MobilController {

    private final ManualService manualService;
    private final MaticService maticService;

    public MobilController(ManualService manualService, MaticService maticService) {
        this.manualService = manualService;
        this.maticService = maticService;
    }

    @GetMapping("/mobil")
    public String listAll(Model model, HttpSession session) {

        if (session.getAttribute("userLogin") == null) {
            return "redirect:/login";
        }

        model.addAttribute("userLogin", session.getAttribute("userLogin"));
        model.addAttribute("manual", manualService.findAll());
        model.addAttribute("matic", maticService.findAll());

        model.addAttribute("manualForm", new Manual());
        model.addAttribute("maticForm", new Matic());

        return "mobil";
    }


    @GetMapping("/manual")
    public String listManual(Model model, HttpSession session) {

        if (session.getAttribute("userLogin") == null) {
            return "redirect:/login";
        }

        model.addAttribute("userLogin", session.getAttribute("userLogin"));
        model.addAttribute("manual", manualService.findAll());
        model.addAttribute("manualForm", new Manual());

        return "manual";
    }

    @PostMapping("/saveManual")
    public String saveManual(@ModelAttribute Manual manual, HttpSession session) {

        if (session.getAttribute("userLogin") == null) {
            return "redirect:/login";
        }

        manualService.save(manual);
        return "redirect:/manual";
    }

    @GetMapping("/manual/edit/{platNomor}")
    public String editManual(@PathVariable String platNomor, Model model, HttpSession session) {

        if (session.getAttribute("userLogin") == null) {
            return "redirect:/login";
        }

        Manual manual = manualService.findById(platNomor);

        model.addAttribute("userLogin", session.getAttribute("userLogin"));
        model.addAttribute("manual", manualService.findAll());
        model.addAttribute("manualForm", manual);

        return "manual";
    }

    @GetMapping("/manual/delete/{platNomor}")
    public String deleteManual(@PathVariable String platNomor, HttpSession session) {

        if (session.getAttribute("userLogin") == null) {
            return "redirect:/login";
        }

        manualService.deleteById(platNomor);
        return "redirect:/manual";
    }


    @GetMapping("/matic")
    public String listMatic(Model model, HttpSession session) {

        if (session.getAttribute("userLogin") == null) {
            return "redirect:/login";
        }

        model.addAttribute("userLogin", session.getAttribute("userLogin"));
        model.addAttribute("matic", maticService.findAll());
        model.addAttribute("maticForm", new Matic());

        return "matic";
    }

    @PostMapping("/saveMatic")
    public String saveMatic(@ModelAttribute Matic matic, HttpSession session) {

        if (session.getAttribute("userLogin") == null) {
            return "redirect:/login";
        }

        maticService.save(matic);
        return "redirect:/matic";
    }

    @GetMapping("/matic/edit/{platNomor}")
    public String editMatic(@PathVariable String platNomor, Model model, HttpSession session) {

        if (session.getAttribute("userLogin") == null) {
            return "redirect:/login";
        }

        Matic matic = maticService.findById(platNomor);

        model.addAttribute("userLogin", session.getAttribute("userLogin"));
        model.addAttribute("matic", maticService.findAll());
        model.addAttribute("maticForm", matic);

        return "matic";
    }

    @GetMapping("/matic/delete/{platNomor}")
    public String deleteMatic(@PathVariable String platNomor, HttpSession session) {

        if (session.getAttribute("userLogin") == null) {
            return "redirect:/login";
        }

        maticService.deleteById(platNomor);
        return "redirect:/matic";
    }
}
