package com.mohamedbakaryyattoura.backend_ticketing.entity;

public enum Status {
    NOUVEAU("Nouveau"),
    EN_ATTENTE("En attente"),
    EN_COURS("En cours"),
    RESOLU("Résolu"),
    FERME("Fermé"),
    REJETE("Rejeté");

    private final String libelle;

    Status(String libelle){
        this.libelle = libelle;
    }

    public String getLibelle(){
        return libelle;
    }

}
