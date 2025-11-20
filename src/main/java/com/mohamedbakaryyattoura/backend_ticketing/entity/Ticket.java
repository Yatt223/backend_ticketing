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
@Table(name = "tickets")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20, unique = true)
    private String reference;

    @Column(nullable = false, length = 200)
    private String titre;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private Status statut;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private Priority priorite;

    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    private LocalDateTime dateCreation;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime dateModification;

    @Column
    private LocalDateTime dateCloture;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categorie_id",nullable = false)
    private Category categorie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "departement_id",nullable = false)
    private Departement departement;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "createur_id",nullable = false)
    private User createur;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigne_a_id")
    private User assigneA;

    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL,orphanRemoval = true)
    @Builder.Default
    private List<Comment> commentaires = new ArrayList<>();

    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL,orphanRemoval = true)
    @Builder.Default
    private List<Notification> notifications = new ArrayList<>();

    // Methode utilitaires
    public void addCommentaire(Comment comment){
        commentaires.add(comment);
        comment.setTicket(this);
    }

    public void removeCommentaire(Comment comment){
        commentaires.remove(comment);
        comment.setTicket(null);
    }

    public void addNotification(Notification notification){
        notifications.add(notification);
        notification.setTicket(this);
    }

    public boolean estCloture(){
        return dateCloture != null;
    }
    public boolean estOuvert(){
        return statut == Status.NOUVEAU
                || statut == Status.EN_ATTENTE
                || statut == Status.EN_COURS;
    }


}
