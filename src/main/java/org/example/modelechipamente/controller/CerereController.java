package org.example.modelechipamente.controller;

import org.example.modelechipamente.request.CerereRequest;
import org.example.modelechipamente.service.CerereService;
import org.example.modelechipamente.service.ClientService;
import org.example.modelechipamente.service.EchipamentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CerereController {
    private final CerereService cerereService;
    private final EchipamentService echipamentService;
    private final ClientService clientService;

    public CerereController(CerereService cerereService, EchipamentService echipamentService, ClientService clientService) {
        this.cerereService = cerereService;
        this.echipamentService = echipamentService;
        this.clientService = clientService;
    }

    @GetMapping("/cerere/create")
    public String creaza(Model model){
        model.addAttribute("cerereRequest",new CerereRequest());
        model.addAttribute("echipamanete",echipamentService.getAll());
        model.addAttribute("client",clientService.getAll());
        return "cerere/index";
    }

    @PostMapping("/cerere/create")
    public String salveazaProg(@ModelAttribute CerereRequest cerereRequest){
        cerereService.creaza(cerereRequest);
        return "redirect:/clienti/"+cerereRequest.getClientId();

    }
}
