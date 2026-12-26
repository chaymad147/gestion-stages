package com.iit.gestionstages.controller.mvc;

import com.iit.gestionstages.entity.Enseignant;
import com.iit.gestionstages.entity.Observation;
import com.iit.gestionstages.entity.ReunionSuivi;
import com.iit.gestionstages.entity.Stage;
import com.iit.gestionstages.service.EnseignantService;
import com.iit.gestionstages.service.EtudiantService;
import com.iit.gestionstages.service.StageService;
import com.iit.gestionstages.service.SuiviService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/enseignant")
public class EnseignantMvcController {

    private final EnseignantService enseignantService;
    private final EtudiantService etudiantService;
    private final StageService stageService;
    private final SuiviService suiviService;

    public EnseignantMvcController(EnseignantService enseignantService,
                                   EtudiantService etudiantService,
                                   StageService stageService,
                                   SuiviService suiviService) {
        this.enseignantService = enseignantService;
        this.etudiantService = etudiantService;
        this.stageService = stageService;
        this.suiviService = suiviService;
    }

    @GetMapping
    public String selectEnseignant(Model model) {
        model.addAttribute("activeNav", "enseignant");
        model.addAttribute("enseignants", enseignantService.findAll());
        return "enseignant/index";
    }

    @GetMapping("/{enseignantId}")
    public String dashboardEnseignant(@PathVariable Long enseignantId, Model model) {
        Enseignant enseignant = enseignantService.findById(enseignantId);
        model.addAttribute("activeNav", "enseignant");
        model.addAttribute("enseignant", enseignant);
        model.addAttribute("etudiants", etudiantService.findByEncadrant(enseignantId));
        model.addAttribute("stages", stageService.findByEnseignant(enseignantId));
        return "enseignant/dashboard";
    }

    @GetMapping("/stages/{stageId}")
    public String suiviStage(@PathVariable Long stageId, Model model) {
        Stage stage = stageService.findById(stageId);
        model.addAttribute("activeNav", "enseignant");
        model.addAttribute("stage", stage);
        model.addAttribute("reunion", new ReunionSuivi());
        model.addAttribute("observation", new Observation());
        return "enseignant/stage-suivi";
    }

    @PostMapping("/stages/{stageId}/reunions")
    public String ajouterReunion(@PathVariable Long stageId,
                                 @Valid @ModelAttribute("reunion") ReunionSuivi reunion,
                                 BindingResult result,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("activeNav", "enseignant");
            model.addAttribute("stage", stageService.findById(stageId));
            model.addAttribute("observation", new Observation());
            return "enseignant/stage-suivi";
        }
        suiviService.ajouterReunion(stageId, reunion);
        redirectAttributes.addFlashAttribute("successMessage", "Réunion de suivi ajoutée.");
        return "redirect:/enseignant/stages/" + stageId;
    }

    @PostMapping("/stages/{stageId}/reunions/{reunionId}/supprimer")
    public String supprimerReunion(@PathVariable Long stageId,
                                   @PathVariable Long reunionId,
                                   RedirectAttributes redirectAttributes) {
        suiviService.supprimerReunion(reunionId);
        redirectAttributes.addFlashAttribute("successMessage", "Réunion supprimée.");
        return "redirect:/enseignant/stages/" + stageId;
    }

    @PostMapping("/stages/{stageId}/observations")
    public String ajouterObservation(@PathVariable Long stageId,
                                     @Valid @ModelAttribute("observation") Observation observation,
                                     BindingResult result,
                                     Model model,
                                     RedirectAttributes redirectAttributes) {
        Stage stage = stageService.findById(stageId);
        if (result.hasErrors()) {
            model.addAttribute("activeNav", "enseignant");
            model.addAttribute("stage", stage);
            model.addAttribute("reunion", new ReunionSuivi());
            return "enseignant/stage-suivi";
        }
        String auteur = stage.getEnseignant() != null ? stage.getEnseignant().getNomComplet() : "Enseignant encadrant";
        suiviService.ajouterObservation(stageId, observation, auteur);
        redirectAttributes.addFlashAttribute("successMessage", "Observation et recommandation ajoutées.");
        return "redirect:/enseignant/stages/" + stageId;
    }

    @PostMapping("/stages/{stageId}/etapes/{etapeId}/toggle")
    public String basculerEtape(@PathVariable Long stageId,
                                @PathVariable Long etapeId,
                                RedirectAttributes redirectAttributes) {
        suiviService.basculerValidationEtape(etapeId);
        redirectAttributes.addFlashAttribute("successMessage", "État de l'étape mis à jour.");
        return "redirect:/enseignant/stages/" + stageId;
    }
}
