package com.iit.gestionstages.entity;

public enum StatutStage {
    EN_ATTENTE("En attente"),
    EN_COURS("En cours"),
    VALIDE("Validé"),
    TERMINE("Terminé");

    private final String libelle;

    StatutStage(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}
