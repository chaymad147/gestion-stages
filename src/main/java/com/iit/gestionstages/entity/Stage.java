package com.iit.gestionstages.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "stages")
public class Stage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le titre du stage est obligatoire")
    @Column(nullable = false)
    private String titre;

    @Column(length = 1500)
    private String description;

    @NotNull(message = "La date de début est obligatoire")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateDebut;

    @NotNull(message = "La date de fin est obligatoire")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateFin;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutStage statut = StatutStage.EN_ATTENTE;

    @Min(0)
    @Max(100)
    private int pourcentageAvancement = 0;

    @Column(length = 1000)
    private String noteAvancement;

    private String livrableTitre;

    private String livrableUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "etudiant_id")
    private Etudiant etudiant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entreprise_id")
    private Entreprise entreprise;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "enseignant_id")
    private Enseignant enseignant;

    @OneToMany(mappedBy = "stage", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("dateReunion DESC")
    private List<ReunionSuivi> reunions = new ArrayList<>();

    @OneToMany(mappedBy = "stage", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("dateCreation DESC")
    private List<Observation> observations = new ArrayList<>();

    @OneToMany(mappedBy = "stage", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("ordre ASC")
    private List<EtapeProgression> etapes = new ArrayList<>();

    public Stage() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }

    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }

    public StatutStage getStatut() { return statut; }
    public void setStatut(StatutStage statut) { this.statut = statut; }

    public int getPourcentageAvancement() { return pourcentageAvancement; }
    public void setPourcentageAvancement(int pourcentageAvancement) { this.pourcentageAvancement = pourcentageAvancement; }

    public String getNoteAvancement() { return noteAvancement; }
    public void setNoteAvancement(String noteAvancement) { this.noteAvancement = noteAvancement; }

    public String getLivrableTitre() { return livrableTitre; }
    public void setLivrableTitre(String livrableTitre) { this.livrableTitre = livrableTitre; }

    public String getLivrableUrl() { return livrableUrl; }
    public void setLivrableUrl(String livrableUrl) { this.livrableUrl = livrableUrl; }

    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant etudiant) { this.etudiant = etudiant; }

    public Entreprise getEntreprise() { return entreprise; }
    public void setEntreprise(Entreprise entreprise) { this.entreprise = entreprise; }

    public Enseignant getEnseignant() { return enseignant; }
    public void setEnseignant(Enseignant enseignant) { this.enseignant = enseignant; }

    public List<ReunionSuivi> getReunions() { return reunions; }
    public void setReunions(List<ReunionSuivi> reunions) { this.reunions = reunions; }

    public List<Observation> getObservations() { return observations; }
    public void setObservations(List<Observation> observations) { this.observations = observations; }

    public List<EtapeProgression> getEtapes() { return etapes; }
    public void setEtapes(List<EtapeProgression> etapes) { this.etapes = etapes; }
}
