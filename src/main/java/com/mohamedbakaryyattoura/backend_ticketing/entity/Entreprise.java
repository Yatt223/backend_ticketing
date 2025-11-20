package com.mohamedbakaryyattoura.backend_ticketing.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "entreprises")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Entreprise {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(length = 200)
    private String adresse;

    @Column(nullable = false,unique = true)
    private String email;

    @Column(length = 20)
    private String telephone;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Boolean actif = true;

    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    private LocalDateTime dateCreation;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime dateModification;

    @OneToMany(mappedBy = "entreprise",cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Departement> departements = new ArrayList<>();

    //Methodes utilitaire pour generer la relation bidirectionnelle
    public void addDepartement(Departement departement){
        departements.add(departement);
        departement.setEntreprise(this);
    }

    public void removeDepartement(Departement departement){
        departements.remove(departement);
        departement.setEntreprise(null);
    }

}
