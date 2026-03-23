package com.forage.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "Detail_Devis")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewDetailDevis {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "Le devis est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "devis_id", nullable = false)
    private NewDevis devis;
    
    @Size(max = 50, message = "Le libellé ne doit pas dépasser 50 caractères")
    @Column(name = "libelle", length = 50)
    private String libelle;
    
    @NotNull(message = "La quantité est obligatoire")
    @Column(name = "quantite", nullable = false)
    private Integer quantite;
    
    @NotNull(message = "Le prix unitaire est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "Le prix doit être supérieur à 0")
    @Column(name = "prix_unitaire", nullable = false, precision = 12, scale = 2)
    private BigDecimal prixUnitaire;
    
    @NotNull(message = "Le montant est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "Le montant doit être supérieur à 0")
    @Column(name = "montant", nullable = false, precision = 12, scale = 2)
    private BigDecimal montant;
}
