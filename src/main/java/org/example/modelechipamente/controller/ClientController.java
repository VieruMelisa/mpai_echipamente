package org.example.modelechipamente.controller;

import org.example.modelechipamente.service.CerereService;
import org.example.modelechipamente.service.ClientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ClientController {
    private final ClientService clientService;
    private final CerereService cerereService;

    public ClientController(ClientService clientService, CerereService cerereService) {
        this.clientService = clientService;
        this.cerereService = cerereService;
    }

    @GetMapping("/clienti")
    public String getClienti(Model model){
        model.addAttribute("clienti",clientService.getAll());
        return "client/index";
    }
    @GetMapping("/clienti/{id}")
    public String getClienti(Model model,@PathVariable Long id){
        model.addAttribute("cereri",cerereService.getCerereCleint(id));
        return "client/cereri";
    }
}
