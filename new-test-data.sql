-- Données de test pour le nouveau schéma de base de données
-- Exécuter ce script après avoir créé les tables avec new-data.sql

-- Insertion des types de devis
INSERT INTO Type_Devis (libelle) VALUES 
('Forage simple'),
('Forage profond'),
('Installation pompe'),
('Maintenance'),
('Etude géologique');

-- Insertion des statuts
INSERT INTO Statut (libelle) VALUES 
('En attente'),
('En cours'),
('Terminé'),
('Annulé'),
('En pause');

-- Insertion des clients (schéma simplifié)
INSERT INTO Client (nom, contact) VALUES 
('Dupont Jean', '0123456789'),
('Martin Marie', 'marie.martin@email.com'),
('Bernard Pierre', '0345678901'),
('Petit Sophie', 'sophie.petit@mobile.fr'),
('Durand Michel', '0567890123'),
('Lefevre Isabelle', '0612345678'),
('Moreau Thomas', 'thomas.moreau@email.com'),
('Robert Camille', 'camille.robert@tel.fr');

-- Insertion des demandes
INSERT INTO Demande (Client_id, date_demande, lieu, district) VALUES 
(1, '2024-01-15', '123 Rue de la Forêt', 'District Nord'),
(2, '2024-01-20', '456 Avenue des Sources', 'District Sud'),
(3, '2024-02-01', '789 Chemin du Puits', 'District Est'),
(4, '2024-01-10', '321 Impasse de l''Eau', 'District Ouest'),
(5, '2024-02-05', '654 Place de la Fontaine', 'District Centre'),
(6, '2024-02-10', '987 Route des Cascades', 'District Nord'),
(7, '2024-02-15', '147 Boulevard des Rivières', 'District Sud'),
(8, '2024-02-20', '258 Allée des Sources', 'District Est');

-- Insertion des devis
INSERT INTO Devis (montant_total, type_devis_id, demande_id, date_devis) VALUES 
(2500.50, 1, 1, '2024-01-16'),
(3200.00, 2, 2, '2024-01-21'),
(1800.75, 3, 3, '2024-02-02'),
(4500.00, 2, 4, '2024-01-11'),
(2100.25, 1, 5, '2024-02-06'),
(3800.00, 2, 6, '2024-02-11'),
(1500.50, 4, 7, '2024-02-16'),
(5200.00, 2, 8, '2024-02-21');

-- Insertion des détails de devis
INSERT INTO Detail_Devis (devis_id, libelle, quantite, prix_unitaire, montant) VALUES 
(1, 'Forage 15m', 1, 2000.00, 2000.00),
(1, 'Pompe manuelle', 1, 500.50, 500.50),
(2, 'Forage 25m', 1, 2800.00, 2800.00),
(2, 'Installation électrique', 1, 400.00, 400.00),
(3, 'Pompe électrique', 1, 1500.00, 1500.00),
(3, 'Tuyauterie', 10, 30.07, 300.75),
(4, 'Forage 30m', 1, 3500.00, 3500.00),
(4, 'Système de filtration', 1, 1000.00, 1000.00);

-- Insertion des travaux
INSERT INTO Travaux (demande_id, statut_id, date_debut, date_fin) VALUES 
(1, 3, '2024-01-17', '2024-01-20'),  -- Terminé
(2, 2, '2024-01-22', NULL),           -- En cours
(3, 1, '2024-02-03', NULL),           -- En attente
(4, 3, '2024-01-12', '2024-01-18'),  -- Terminé
(5, 4, '2024-02-07', NULL),           -- Annulé
(6, 2, '2024-02-12', NULL),           -- En cours
(7, 1, '2024-02-17', NULL),           -- En attente
(8, 2, '2024-02-22', NULL);           -- En cours

-- Insertion des relations demande/statut
INSERT INTO Demande_Status (Travaux_id, Status_id, date) VALUES 
(1, 1, '2024-01-17'),  -- En attente
(1, 2, '2024-01-18'),  -- En cours
(1, 3, '2024-01-20'),  -- Terminé
(2, 1, '2024-01-22'),  -- En attente
(2, 2, '2024-01-23'),  -- En cours
(4, 1, '2024-01-12'),  -- En attente
(4, 2, '2024-01-13'),  -- En cours
(4, 3, '2024-01-18'),  -- Terminé
(5, 4, '2024-02-07');  -- Annulé
