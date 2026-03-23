package com.forage.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "Demande")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Demande {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "Le client est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Client_id", nullable = false)
    private Client client;
    
    @Column(name = "date_demande")
    private LocalDate dateDemande;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "lieu", columnDefinition = "TEXT")
    private String lieu;
    
    @Column(name = "district", columnDefinition = "TEXT")
    private String district;
    
    @OneToMany(mappedBy = "demande", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Devis> devis;
    
    @OneToMany(mappedBy = "demande", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Travaux> travaux;
}
