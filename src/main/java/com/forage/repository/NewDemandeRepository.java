package com.forage.repository;

import com.forage.entity.Demande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface DemandeRepository extends JpaRepository<Demande, Long> {
    
    List<Demande> findByClientId(Long clientId);
    
    List<Demande> findByDateDemandeBetween(LocalDate startDate, LocalDate endDate);
    
    List<Demande> findByLieuContainingIgnoreCase(String lieu);
    
    List<Demande> findByDistrictContainingIgnoreCase(String district);
    
    @Query("SELECT d FROM Demande d WHERE " +
           "LOWER(d.lieu) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(d.district) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(d.client.nom) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(d.client.contact) LIKE LOWER(CONCAT('%', :search, '%'))")
    List<Demande> searchDemandes(@Param("search") String search);
}
