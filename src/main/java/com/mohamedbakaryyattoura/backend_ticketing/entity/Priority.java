package com.mohamedbakaryyattoura.backend_ticketing.entity;

public enum Priority {
    BASSE("Base"),
    MOYENNE("Moyenne"),
    HAUTE("Haute"),
    CRITIQUE("Critique");

    private final String libbelle;

    Priority(String libbelle){
        this.libbelle = libbelle;
    }

    public String getLibbelle(){
        return libbelle;
    }
}
