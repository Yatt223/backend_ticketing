package com.mohamedbakaryyattoura.backend_ticketing.entity;

public enum TypeNotification {
    CREATION_TICKET("Création de ticket"),
    ASSIGNATION_TICKET("Assignation de ticket"),
    CHANGEMENT_STATUT("Changement de statut"),
    NOUVEAU_COMMENTAIRE("Nouveau commentaire"),
    CLOTURE_TICKET("Clôture de ticket"),
    REOUVERTURE_TICKET("Réouverture de ticket");


    private final String libelle;

    TypeNotification(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }


}
