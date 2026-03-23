package com.forage.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "Travaux")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewTravaux {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "La demande est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "demande_id", nullable = false)
    private NewDemande demande;
    
    @NotNull(message = "Le statut est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "statut_id", nullable = false)
    private NewStatut statut;
    
    @Column(name = "date_debut")
    private LocalDate dateDebut;
    
    @Column(name = "date_fin")
    private LocalDate dateFin;
    
    @OneToMany(mappedBy = "travaux", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<NewDemandeStatus> demandeStatus;
}
