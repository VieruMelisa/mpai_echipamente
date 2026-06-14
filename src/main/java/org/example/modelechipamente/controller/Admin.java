package org.example.modelechipamente.controller;

import org.example.modelechipamente.model.Echipament;
import org.example.modelechipamente.service.CerereService;
import org.example.modelechipamente.service.EchipamentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Admin {
    private final CerereService cerereService;
    private final EchipamentService echipamentService;

    public Admin(CerereService cerereService, EchipamentService echipamentService) {
        this.cerereService = cerereService;
        this.echipamentService = echipamentService;
    }

    @GetMapping("/admin")
    public String admin(Model model,String stare){
        model.addAttribute("cereri",cerereService.getCerereByStare(stare));
        model.addAttribute("stareCerere",stare);
        model.addAttribute("echipamente",echipamentService.getAll());
        return "admin/index";
    }
}
