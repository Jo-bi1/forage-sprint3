package com.forage.controller;

import com.forage.entity.Client;
import com.forage.entity.Demande;
import com.forage.service.ClientService;
import com.forage.service.DemandeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/web")
public class WebController {
    
    private final ClientService clientService;
    private final DemandeService demandeService;
    
    // Page d'accueil
    @GetMapping("")
    public String home(Model model) {
        long totalClients = clientService.getAllClients().size();
        long totalDemandes = demandeService.getAllDemandes().size();
        
        model.addAttribute("totalClients", totalClients);
        model.addAttribute("totalDemandes", totalDemandes);
        return "new-home";
    }
    
    // ============= CLIENTS =============
    
    @GetMapping("/clients")
    public String listClients(Model model) {
        List<Client> clients = clientService.getAllClients();
        model.addAttribute("clients", clients);
        return "new-clients/list";
    }
    
    @GetMapping("/clients/new")
    public String createClientForm(Model model) {
        model.addAttribute("client", new Client());
        return "new-clients/form";
    }
    
    @PostMapping("/clients")
    public String saveClient(@ModelAttribute Client client, RedirectAttributes redirectAttributes) {
        try {
            clientService.createClient(client);
            redirectAttributes.addFlashAttribute("success", "Client créé avec succès");
            return "redirect:/web/clients";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur: " + e.getMessage());
            return "redirect:/web/clients/new";
        }
    }
    
    @GetMapping("/clients/edit/{id}")
    public String editClientForm(@PathVariable Long id, Model model) {
        return clientService.getClientById(id)
                .map(client -> {
                    model.addAttribute("client", client);
                    return "new-clients/form";
                })
                .orElse("redirect:/web/clients");
    }
    
    @PostMapping("/clients/update/{id}")
    public String updateClient(@PathVariable Long id, @ModelAttribute Client client, RedirectAttributes redirectAttributes) {
        try {
            clientService.updateClient(id, client);
            redirectAttributes.addFlashAttribute("success", "Client mis à jour avec succès");
            return "redirect:/web/clients";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur: " + e.getMessage());
            return "redirect:/web/clients/edit/" + id;
        }
    }
    
    @GetMapping("/clients/delete/{id}")
    public String deleteClient(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            clientService.deleteClient(id);
            redirectAttributes.addFlashAttribute("success", "Client supprimé avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur: " + e.getMessage());
        }
        return "redirect:/web/clients";
    }
}
