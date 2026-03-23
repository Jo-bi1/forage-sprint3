package com.forage.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "Demande_Status")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewDemandeStatus {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "Les travaux sont obligatoires")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Travaux_id", nullable = false)
    private NewTravaux travaux;
    
    @NotNull(message = "Le statut est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Status_id", nullable = false)
    private NewStatut statut;
    
    @Column(name = "date")
    private LocalDate date;
}
