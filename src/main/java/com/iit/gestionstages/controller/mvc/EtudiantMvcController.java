package com.iit.gestionstages.controller.mvc;

import com.iit.gestionstages.entity.Etudiant;
import com.iit.gestionstages.entity.Stage;
import com.iit.gestionstages.service.EtudiantService;
import com.iit.gestionstages.service.StageService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/etudiant")
public class EtudiantMvcController {

    private final EtudiantService etudiantService;
    private final StageService stageService;

    public EtudiantMvcController(EtudiantService etudiantService, StageService stageService) {
        this.etudiantService = etudiantService;
        this.stageService = stageService;
    }

    @GetMapping
    public String selectEtudiant(Model model) {
        model.addAttribute("activeNav", "etudiant");
        model.addAttribute("etudiants", etudiantService.findAll());
        return "etudiant/index";
    }

    @GetMapping("/{etudiantId}")
    public String espaceEtudiant(@PathVariable Long etudiantId, Model model) {
        Etudiant etudiant = etudiantService.findById(etudiantId);
        Stage stage = stageService.findLatestByEtudiant(etudiantId).orElse(null);
        model.addAttribute("activeNav", "etudiant");
        model.addAttribute("etudiant", etudiant);
        model.addAttribute("stage", stage);
        return "etudiant/mon-stage";
    }

    @PostMapping("/{etudiantId}/stages/{stageId}/avancement")
    public String declarerAvancement(@PathVariable Long etudiantId,
                                   @PathVariable Long stageId,
                                   @RequestParam int pourcentageAvancement,
                                   @RequestParam(required = false) String noteAvancement,
                                   RedirectAttributes redirectAttributes) {
        stageService.declarerAvancement(stageId, pourcentageAvancement, noteAvancement);
        redirectAttributes.addFlashAttribute("successMessage", "Avancement des travaux enregistré.");
        return "redirect:/etudiant/" + etudiantId;
    }

    @PostMapping("/{etudiantId}/stages/{stageId}/livrable")
    public String deposerLivrable(@PathVariable Long etudiantId,
                                  @PathVariable Long stageId,
                                  @RequestParam String livrableTitre,
                                  @RequestParam String livrableUrl,
                                  RedirectAttributes redirectAttributes) {
        stageService.deposerLivrable(stageId, livrableTitre, livrableUrl);
        redirectAttributes.addFlashAttribute("successMessage", "Livrable déposé avec succès.");
        return "redirect:/etudiant/" + etudiantId;
    }
}
