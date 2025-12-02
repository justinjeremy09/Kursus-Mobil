package com.example.demospringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demospringboot.entity.Transaksi;
import com.example.demospringboot.service.InstrukturService;
import com.example.demospringboot.service.MobilService;
import com.example.demospringboot.service.MuridService;
import com.example.demospringboot.service.TransaksiService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/transaksi")
public class TransaksiController {

    private final TransaksiService transaksiService;
    private final MuridService muridService;
    private final InstrukturService instrukturService;
    private final MobilService mobilService;

    public TransaksiController(
            TransaksiService transaksiService,
            MuridService muridService,
            InstrukturService instrukturService,
            MobilService mobilService
    ) {
        this.transaksiService = transaksiService;
        this.muridService = muridService;
        this.instrukturService = instrukturService;
        this.mobilService = mobilService;
    }

    private boolean isNotLoggedIn(HttpSession session) {
        return session.getAttribute("userLogin") == null;
    }

    @GetMapping
    public String transaksiPage(Model model, HttpSession session) {

        if (isNotLoggedIn(session)) return "redirect:/login";

        model.addAttribute("userLogin", session.getAttribute("userLogin"));
        model.addAttribute("role", session.getAttribute("role"));

        model.addAttribute("transaksis", transaksiService.findAll());
        model.addAttribute("transaksi", new Transaksi());

        model.addAttribute("muridList", muridService.findAll());
        model.addAttribute("instrukturList", instrukturService.findAll());
        model.addAttribute("mobilList", mobilService.findAll());

        return "transaksi";
    }

    @PostMapping("/save")
    public String save(
            @ModelAttribute("transaksi") Transaksi transaksi,
            @RequestParam("muridId") String muridId,
            @RequestParam("instrukturId") String instrukturId,
            @RequestParam("mobilPlat") String platNomor,
            HttpSession session
    ) {

        if (isNotLoggedIn(session)) return "redirect:/login";

        transaksi.setMurid(muridService.findById(muridId));
        transaksi.setInstruktur(instrukturService.findById(instrukturId));
        transaksi.setMobil(mobilService.findById(platNomor));

        transaksiService.save(transaksi);
        return "redirect:/transaksi";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable String id, Model model, HttpSession session) {

        if (isNotLoggedIn(session)) return "redirect:/login";

        model.addAttribute("userLogin", session.getAttribute("userLogin"));
        model.addAttribute("role", session.getAttribute("role"));

        model.addAttribute("transaksi", transaksiService.findById(id));
        model.addAttribute("transaksis", transaksiService.findAll());

        model.addAttribute("muridList", muridService.findAll());
        model.addAttribute("instrukturList", instrukturService.findAll());
        model.addAttribute("mobilList", mobilService.findAll());

        return "transaksi";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable String id, HttpSession session) {

        if (isNotLoggedIn(session)) return "redirect:/login";

        transaksiService.deleteById(id);
        return "redirect:/transaksi";
    }
}
