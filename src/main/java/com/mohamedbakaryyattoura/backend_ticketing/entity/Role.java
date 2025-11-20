package com.mohamedbakaryyattoura.backend_ticketing.entity;

public enum Role {
    ADMIN("Administrateur"),
    MANAGER("Manager"),
    USER("Utilisateur");

    private final String libelle;

    Role(String libelle){
        this.libelle = libelle;
    }

    public String getLibelle(){
        return libelle;
    }
}
