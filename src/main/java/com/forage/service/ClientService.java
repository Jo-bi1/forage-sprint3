package com.forage.service;

import com.forage.entity.Client;
import com.forage.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ClientService {
    
    private final ClientRepository clientRepository;
    
    public List<Client> getAllClients() {
        log.debug("Récupération de tous les clients");
        return clientRepository.findAll();
    }
    
    public Optional<Client> getClientById(Long id) {
        log.debug("Récupération du client avec l'ID: {}", id);
        return clientRepository.findById(id);
    }
    
    public Client createClient(Client client) {
        log.debug("Création d'un nouveau client: {}", client.getNom());
        
        if (clientRepository.existsByContact(client.getContact())) {
            throw new IllegalArgumentException("Un client avec ce contact existe déjà: " + client.getContact());
        }
        
        Client savedClient = clientRepository.save(client);
        log.info("Client créé avec succès: ID {}", savedClient.getId());
        return savedClient;
    }
    
    public Client updateClient(Long id, Client clientDetails) {
        log.debug("Mise à jour du client avec l'ID: {}", id);
        
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Client non trouvé avec l'ID: " + id));
        
        if (!client.getContact().equals(clientDetails.getContact()) && 
            clientRepository.existsByContact(clientDetails.getContact())) {
            throw new IllegalArgumentException("Un client avec ce contact existe déjà: " + clientDetails.getContact());
        }
        
        client.setNom(clientDetails.getNom());
        client.setContact(clientDetails.getContact());
        
        Client updatedClient = clientRepository.save(client);
        log.info("Client mis à jour avec succès: ID {}", updatedClient.getId());
        return updatedClient;
    }
    
    public void deleteClient(Long id) {
        log.debug("Suppression du client avec l'ID: {}", id);
        
        if (!clientRepository.existsById(id)) {
            throw new IllegalArgumentException("Client non trouvé avec l'ID: " + id);
        }
        
        clientRepository.deleteById(id);
        log.info("Client supprimé avec succès: ID {}", id);
    }
    
    public List<Client> searchClients(String search) {
        log.debug("Recherche de clients avec: {}", search);
        return clientRepository.searchClients(search);
    }
}
