package com.iit.gestionstages.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "entreprises")
public class Entreprise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom de l'entreprise est obligatoire")
    @Column(nullable = false)
    private String nom;

    @NotBlank(message = "Le secteur d'activité est obligatoire")
    private String secteur;

    private String adresse;

    @Email(message = "Format d'email invalide")
    private String emailContact;

    private String telephoneContact;

    private String encadrantExterne;

    @OneToMany(mappedBy = "entreprise")
    private List<Stage> stages = new ArrayList<>();

    public Entreprise() {}

    public Entreprise(String nom, String secteur, String adresse, String emailContact, String telephoneContact, String encadrantExterne) {
        this.nom = nom;
        this.secteur = secteur;
        this.adresse = adresse;
        this.emailContact = emailContact;
        this.telephoneContact = telephoneContact;
        this.encadrantExterne = encadrantExterne;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getSecteur() { return secteur; }
    public void setSecteur(String secteur) { this.secteur = secteur; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public String getEmailContact() { return emailContact; }
    public void setEmailContact(String emailContact) { this.emailContact = emailContact; }

    public String getTelephoneContact() { return telephoneContact; }
    public void setTelephoneContact(String telephoneContact) { this.telephoneContact = telephoneContact; }

    public String getEncadrantExterne() { return encadrantExterne; }
    public void setEncadrantExterne(String encadrantExterne) { this.encadrantExterne = encadrantExterne; }

    public List<Stage> getStages() { return stages; }
    public void setStages(List<Stage> stages) { this.stages = stages; }
}
