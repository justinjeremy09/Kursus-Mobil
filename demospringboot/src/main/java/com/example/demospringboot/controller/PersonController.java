package com.example.demospringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demospringboot.entity.Instruktur;
import com.example.demospringboot.entity.Murid;
import com.example.demospringboot.service.InstrukturService;
import com.example.demospringboot.service.MuridService;
import com.example.demospringboot.service.PersonService;

import jakarta.servlet.http.HttpSession;

@Controller
public class PersonController {

    private final PersonService personService;
    private final InstrukturService instrukturService;
    private final MuridService muridService;

    public PersonController(PersonService personService,
                            InstrukturService instrukturService,
                            MuridService muridService) {
        this.personService = personService;
        this.instrukturService = instrukturService;
        this.muridService = muridService;
    }

    private boolean isNotLoggedIn(HttpSession session) {
        return session.getAttribute("userLogin") == null;
    }

    @GetMapping("/halaman")
    public String halaman(Model model, HttpSession session) {
        if (isNotLoggedIn(session)) return "redirect:/login";

        model.addAttribute("userLogin", session.getAttribute("userLogin"));
        model.addAttribute("role", session.getAttribute("role"));
        return "halaman";
    }

    @GetMapping("/person")
    public String listPersons(Model model, HttpSession session) {
        if (isNotLoggedIn(session)) return "redirect:/login";

        model.addAttribute("userLogin", session.getAttribute("userLogin"));
        model.addAttribute("dataPerson", personService.findAll());
        model.addAttribute("role", session.getAttribute("role"));
        return "person";
    }

    @GetMapping("/instruktur")
    public String listInstruktur(Model model, HttpSession session) {
        if (isNotLoggedIn(session)) return "redirect:/login";

        model.addAttribute("userLogin", session.getAttribute("userLogin"));
        model.addAttribute("dataInstruktur", instrukturService.findAll());
        model.addAttribute("instruktur", new Instruktur());
        model.addAttribute("role", session.getAttribute("role"));
        return "instruktur";
    }

    @GetMapping("/instruktur/edit/{id}")
public String editInstruktur(@PathVariable String id,
                             Model model,
                             HttpSession session) {

    if (isNotLoggedIn(session)) return "redirect:/login";

    Instruktur instruktur = instrukturService.findById(id);
    if (instruktur == null) instruktur = new Instruktur();

    model.addAttribute("userLogin", session.getAttribute("userLogin"));
    model.addAttribute("instruktur", instruktur);
    model.addAttribute("dataInstruktur", instrukturService.findAll());
    model.addAttribute("role", session.getAttribute("role"));

    return "instruktur";
}


    @PostMapping("/instruktur/save")
    public String saveInstruktur(@ModelAttribute("instruktur") Instruktur instruktur,
                                 HttpSession session) {
        if (isNotLoggedIn(session)) return "redirect:/login";

        instruktur.setRole("Instruktur");
        instrukturService.save(instruktur);

        return "redirect:/instruktur";
    }

    @GetMapping("/instruktur/delete/{id}")
    public String deleteInstruktur(@PathVariable String id,
                                   HttpSession session) {
        if (isNotLoggedIn(session)) return "redirect:/login";

        instrukturService.deleteById(id);
        return "redirect:/instruktur";
    }

    @GetMapping("/murid")
    public String listMurid(Model model, HttpSession session) {
        if (isNotLoggedIn(session)) return "redirect:/login";

        model.addAttribute("dataMurid", muridService.findAll());
        model.addAttribute("murid", new Murid());
        model.addAttribute("userLogin", session.getAttribute("userLogin"));
        model.addAttribute("role", session.getAttribute("role"));

        return "murid";
    }

   @GetMapping("/murid/edit/{id}")
public String editMurid(@PathVariable String id,
                        Model model,
                        HttpSession session) {

    if (isNotLoggedIn(session)) return "redirect:/login";

    Murid murid = muridService.findById(id);
    if (murid == null) murid = new Murid();

    model.addAttribute("murid", murid);
    model.addAttribute("dataMurid", muridService.findAll());
    model.addAttribute("userLogin", session.getAttribute("userLogin"));
    model.addAttribute("role", session.getAttribute("role"));

    return "murid";
}


    @PostMapping("/murid/save")
    public String saveMurid(@ModelAttribute("murid") Murid murid,
                            HttpSession session) {

        if (isNotLoggedIn(session)) return "redirect:/login";

        murid.setRole("Murid");
        muridService.save(murid);

        return "redirect:/murid";
    }

    @GetMapping("/murid/delete/{id}")
    public String deleteMurid(@PathVariable String id,
                              HttpSession session) {

        if (isNotLoggedIn(session)) return "redirect:/login";

        muridService.deleteById(id);
        return "redirect:/murid";
    }

    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        if (!isNotLoggedIn(session)) return "redirect:/halaman";
        return "login";
    }

    @PostMapping("/login")
    public String loginProcess(HttpSession session,
                               @RequestParam String username,
                               @RequestParam String password) {

        Instruktur instruktur = instrukturService.findByUsername(username);

        if (instruktur == null || !instruktur.getPassword().equals(password)) {
            return "redirect:/login?error";
        }

        session.setAttribute("userLogin", instruktur);
        session.setAttribute("role", "Instruktur");

        return "redirect:/halaman";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
