package com.iit.gestionstages.controller.mvc;

import com.iit.gestionstages.service.EnseignantService;
import com.iit.gestionstages.service.EntrepriseService;
import com.iit.gestionstages.service.EtudiantService;
import com.iit.gestionstages.service.StageService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final EtudiantService etudiantService;
    private final EnseignantService enseignantService;
    private final EntrepriseService entrepriseService;
    private final StageService stageService;

    public HomeController(EtudiantService etudiantService,
                          EnseignantService enseignantService,
                          EntrepriseService entrepriseService,
                          StageService stageService) {
        this.etudiantService = etudiantService;
        this.enseignantService = enseignantService;
        this.entrepriseService = entrepriseService;
        this.stageService = stageService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("activeNav", "home");
        model.addAttribute("nbEtudiants", etudiantService.findAll().size());
        model.addAttribute("nbEnseignants", enseignantService.findAll().size());
        model.addAttribute("nbEntreprises", entrepriseService.findAll().size());
        model.addAttribute("nbStages", stageService.findAll().size());
        model.addAttribute("avancementMoyen", Math.round(stageService.getAvancementMoyen()));
        model.addAttribute("statsStatuts", stageService.getStatistiquesParStatut());
        return "index";
    }
}
