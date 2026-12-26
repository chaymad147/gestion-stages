package com.iit.gestionstages.controller.mvc;

import com.iit.gestionstages.entity.Enseignant;
import com.iit.gestionstages.entity.Entreprise;
import com.iit.gestionstages.entity.Etudiant;
import com.iit.gestionstages.entity.Stage;
import com.iit.gestionstages.entity.StatutStage;
import com.iit.gestionstages.service.EnseignantService;
import com.iit.gestionstages.service.EntrepriseService;
import com.iit.gestionstages.service.EtudiantService;
import com.iit.gestionstages.service.StageService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminMvcController {

    private final EtudiantService etudiantService;
    private final EnseignantService enseignantService;
    private final EntrepriseService entrepriseService;
    private final StageService stageService;

    public AdminMvcController(EtudiantService etudiantService,
                              EnseignantService enseignantService,
                              EntrepriseService entrepriseService,
                              StageService stageService) {
        this.etudiantService = etudiantService;
        this.enseignantService = enseignantService;
        this.entrepriseService = entrepriseService;
        this.stageService = stageService;
    }

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("activeNav", "admin");
        model.addAttribute("stages", stageService.findAll());
        model.addAttribute("statsStatuts", stageService.getStatistiquesParStatut());
        model.addAttribute("avancementMoyen", Math.round(stageService.getAvancementMoyen()));
        model.addAttribute("nbEtudiants", etudiantService.findAll().size());
        model.addAttribute("nbEnseignants", enseignantService.findAll().size());
        model.addAttribute("nbEntreprises", entrepriseService.findAll().size());
        return "admin/dashboard";
    }

    // ==================== ETUDIANTS ====================

    @GetMapping("/etudiants")
    public String listEtudiants(Model model) {
        model.addAttribute("activeNav", "admin-etudiants");
        model.addAttribute("etudiants", etudiantService.findAll());
        model.addAttribute("enseignants", enseignantService.findAll());
        return "admin/etudiants";
    }

    @GetMapping("/etudiants/nouveau")
    public String newEtudiantForm(Model model) {
        model.addAttribute("activeNav", "admin-etudiants");
        model.addAttribute("etudiant", new Etudiant());
        model.addAttribute("enseignants", enseignantService.findAll());
        return "admin/etudiant-form";
    }

    @GetMapping("/etudiants/{id}/modifier")
    public String editEtudiantForm(@PathVariable Long id, Model model) {
        model.addAttribute("activeNav", "admin-etudiants");
        model.addAttribute("etudiant", etudiantService.findById(id));
        model.addAttribute("enseignants", enseignantService.findAll());
        return "admin/etudiant-form";
    }

    @PostMapping("/etudiants/enregistrer")
    public String saveEtudiant(@Valid @ModelAttribute("etudiant") Etudiant etudiant,
                               BindingResult result,
                               @RequestParam(required = false) Long encadrantId,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("activeNav", "admin-etudiants");
            model.addAttribute("enseignants", enseignantService.findAll());
            return "admin/etudiant-form";
        }
        if (encadrantId != null) {
            etudiant.setEncadrant(enseignantService.findById(encadrantId));
        } else {
            etudiant.setEncadrant(null);
        }
        etudiantService.save(etudiant);
        redirectAttributes.addFlashAttribute("successMessage", "Étudiant enregistré avec succès.");
        return "redirect:/admin/etudiants";
    }

    @PostMapping("/etudiants/{id}/affecter")
    public String affecterEncadrant(@PathVariable Long id,
                                    @RequestParam(required = false) Long enseignantId,
                                    RedirectAttributes redirectAttributes) {
        etudiantService.affecterEncadrant(id, enseignantId);
        redirectAttributes.addFlashAttribute("successMessage", "Affectation de l'encadrant mise à jour.");
        return "redirect:/admin/etudiants";
    }

    @PostMapping("/etudiants/{id}/supprimer")
    public String deleteEtudiant(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        etudiantService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Étudiant supprimé.");
        return "redirect:/admin/etudiants";
    }

    // ==================== ENSEIGNANTS ====================

    @GetMapping("/enseignants")
    public String listEnseignants(Model model) {
        model.addAttribute("activeNav", "admin-enseignants");
        model.addAttribute("enseignants", enseignantService.findAll());
        return "admin/enseignants";
    }

    @GetMapping("/enseignants/nouveau")
    public String newEnseignantForm(Model model) {
        model.addAttribute("activeNav", "admin-enseignants");
        model.addAttribute("enseignant", new Enseignant());
        return "admin/enseignant-form";
    }

    @GetMapping("/enseignants/{id}/modifier")
    public String editEnseignantForm(@PathVariable Long id, Model model) {
        model.addAttribute("activeNav", "admin-enseignants");
        model.addAttribute("enseignant", enseignantService.findById(id));
        return "admin/enseignant-form";
    }

    @PostMapping("/enseignants/enregistrer")
    public String saveEnseignant(@Valid @ModelAttribute("enseignant") Enseignant enseignant,
                                 BindingResult result,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("activeNav", "admin-enseignants");
            return "admin/enseignant-form";
        }
        enseignantService.save(enseignant);
        redirectAttributes.addFlashAttribute("successMessage", "Enseignant enregistré avec succès.");
        return "redirect:/admin/enseignants";
    }

    @PostMapping("/enseignants/{id}/supprimer")
    public String deleteEnseignant(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        enseignantService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Enseignant supprimé.");
        return "redirect:/admin/enseignants";
    }

    // ==================== ENTREPRISES ====================

    @GetMapping("/entreprises")
    public String listEntreprises(Model model) {
        model.addAttribute("activeNav", "admin-entreprises");
        model.addAttribute("entreprises", entrepriseService.findAll());
        return "admin/entreprises";
    }

    @GetMapping("/entreprises/nouvelle")
    public String newEntrepriseForm(Model model) {
        model.addAttribute("activeNav", "admin-entreprises");
        model.addAttribute("entreprise", new Entreprise());
        return "admin/entreprise-form";
    }

    @GetMapping("/entreprises/{id}/modifier")
    public String editEntrepriseForm(@PathVariable Long id, Model model) {
        model.addAttribute("activeNav", "admin-entreprises");
        model.addAttribute("entreprise", entrepriseService.findById(id));
        return "admin/entreprise-form";
    }

    @PostMapping("/entreprises/enregistrer")
    public String saveEntreprise(@Valid @ModelAttribute("entreprise") Entreprise entreprise,
                                 BindingResult result,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("activeNav", "admin-entreprises");
            return "admin/entreprise-form";
        }
        entrepriseService.save(entreprise);
        redirectAttributes.addFlashAttribute("successMessage", "Entreprise enregistrée avec succès.");
        return "redirect:/admin/entreprises";
    }

    @PostMapping("/entreprises/{id}/supprimer")
    public String deleteEntreprise(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        entrepriseService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Entreprise supprimée.");
        return "redirect:/admin/entreprises";
    }

    // ==================== STAGES ====================

    @GetMapping("/stages")
    public String listStages(Model model) {
        model.addAttribute("activeNav", "admin-stages");
        model.addAttribute("stages", stageService.findAll());
        model.addAttribute("statsStatuts", stageService.getStatistiquesParStatut());
        return "admin/stages";
    }

    @GetMapping("/stages/nouveau")
    public String newStageForm(Model model) {
        model.addAttribute("activeNav", "admin-stages");
        model.addAttribute("stage", new Stage());
        prepareStageFormModel(model);
        return "admin/stage-form";
    }

    @GetMapping("/stages/{id}/modifier")
    public String editStageForm(@PathVariable Long id, Model model) {
        model.addAttribute("activeNav", "admin-stages");
        model.addAttribute("stage", stageService.findById(id));
        prepareStageFormModel(model);
        return "admin/stage-form";
    }

    @PostMapping("/stages/enregistrer")
    public String saveStage(@Valid @ModelAttribute("stage") Stage stage,
                            BindingResult result,
                            @RequestParam(required = false) Long etudiantId,
                            @RequestParam(required = false) Long entrepriseId,
                            @RequestParam(required = false) Long enseignantId,
                            Model model,
                            RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("activeNav", "admin-stages");
            prepareStageFormModel(model);
            return "admin/stage-form";
        }
        stage.setEtudiant(etudiantId != null ? etudiantService.findById(etudiantId) : null);
        stage.setEntreprise(entrepriseId != null ? entrepriseService.findById(entrepriseId) : null);
        stage.setEnseignant(enseignantId != null ? enseignantService.findById(enseignantId) : null);
        stageService.save(stage);
        redirectAttributes.addFlashAttribute("successMessage", "Stage enregistré avec succès.");
        return "redirect:/admin/stages";
    }

    @PostMapping("/stages/{id}/supprimer")
    public String deleteStage(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        stageService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Stage supprimé.");
        return "redirect:/admin/stages";
    }

    private void prepareStageFormModel(Model model) {
        model.addAttribute("etudiants", etudiantService.findAll());
        model.addAttribute("entreprises", entrepriseService.findAll());
        model.addAttribute("enseignants", enseignantService.findAll());
        model.addAttribute("statuts", StatutStage.values());
    }
}
