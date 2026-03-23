package com.forage.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Entity
@Table(name = "Type_Devis")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TypeDevis {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Le libellé est obligatoire")
    @Size(max = 50, message = "Le libellé ne doit pas dépasser 50 caractères")
    @Column(name = "libelle", nullable = false, length = 50)
    private String libelle;
    
    @OneToMany(mappedBy = "typeDevis", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Devis> devis;
}
