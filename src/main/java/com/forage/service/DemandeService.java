package com.forage.service;

import com.forage.entity.Demande;
import com.forage.repository.DemandeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class DemandeService {
    
    private final DemandeRepository demandeRepository;
    
    public List<Demande> getAllDemandes() {
        log.debug("Récupération de toutes les demandes");
        return demandeRepository.findAll();
    }
    
    public Optional<Demande> getDemandeById(Long id) {
        log.debug("Récupération de la demande avec l'ID: {}", id);
        return demandeRepository.findById(id);
    }
    
    public List<Demande> getDemandesByClientId(Long clientId) {
        log.debug("Récupération des demandes du client ID: {}", clientId);
        return demandeRepository.findByClientId(clientId);
    }
    
    public Demande createDemande(Demande demande) {
        log.debug("Création d'une nouvelle demande pour le client ID: {}", demande.getClient().getId());
        
        if (demande.getDateDemande() == null) {
            demande.setDateDemande(LocalDate.now());
        }
        
        Demande savedDemande = demandeRepository.save(demande);
        log.info("Demande créée avec succès: ID {}", savedDemande.getId());
        return savedDemande;
    }
    
    public Demande updateDemande(Long id, Demande demandeDetails) {
        log.debug("Mise à jour de la demande avec l'ID: {}", id);
        
        Demande demande = demandeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Demande non trouvée avec l'ID: " + id));
        
        demande.setClient(demandeDetails.getClient());
        demande.setDateDemande(demandeDetails.getDateDemande());
        demande.setLieu(demandeDetails.getLieu());
        demande.setDistrict(demandeDetails.getDistrict());
        
        Demande updatedDemande = demandeRepository.save(demande);
        log.info("Demande mise à jour avec succès: ID {}", updatedDemande.getId());
        return updatedDemande;
    }
    
    public void deleteDemande(Long id) {
        log.debug("Suppression de la demande avec l'ID: {}", id);
        
        if (!demandeRepository.existsById(id)) {
            throw new IllegalArgumentException("Demande non trouvée avec l'ID: " + id);
        }
        
        demandeRepository.deleteById(id);
        log.info("Demande supprimée avec succès: ID {}", id);
    }
    
    public List<Demande> searchDemandes(String search) {
        log.debug("Recherche de demandes avec: {}", search);
        return demandeRepository.searchDemandes(search);
    }
    
    public List<Demande> getDemandesByDateRange(LocalDate startDate, LocalDate endDate) {
        log.debug("Récupération des demandes entre {} et {}", startDate, endDate);
        return demandeRepository.findByDateDemandeBetween(startDate, endDate);
    }
}
