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
@Table(name = "departements")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Departement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nom;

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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entreprise_id",nullable = false)
    private Entreprise entreprise;

    @OneToMany(mappedBy = "departement",cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<User> users = new ArrayList<>();

    @OneToMany(mappedBy = "departement",cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Ticket> tickets = new ArrayList<>();

    //Methodes utilitaires
    public void addUser(User user){
        users.add(user);
        user.setDepartement(this);
    }

    public void removeUser(User user){
        users.remove(user);
        user.setDepartement(null);
    }

    public void addTicket(Ticket ticket){
        tickets.add(ticket);
        ticket.setDepartement(this);
    }

    public void removeTicket(Ticket ticket){
        tickets.remove(ticket);
        ticket.setDepartement(null);
    }



}
