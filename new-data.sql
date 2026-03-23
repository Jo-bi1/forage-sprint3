CREATE DATABASE forage;
\c forage;

CREATE TABLE Client(
    id SERIAL PRIMARY KEY,
    nom VARCHAR(50),
    contact VARCHAR(50)
);


CREATE TABLE Demande(
    id SERIAL PRIMARY KEY,
    Client_id INT not null REFERENCES Client(id),
    date_demande DATE,
    description TEXT,
    lieu TEXT,
    district TEXT
);

CREATE TABLE Type_Devis(
    id SERIAL PRIMARY KEY,
    libelle VARCHAR(50)
);

CREATE TABLE Devis(
    id SERIAL PRIMARY KEY,
    montant_total NUMERIC(12,2) NOT NULL,
    type_devis_id INT NOT NULL REFERENCES Type_Devis(id),
    demande_id INT NOT NULL REFERENCES Demande(id),
    date_devis DATE NOT NULL
);

CREATE TABLE Detail_Devis(
    id SERIAL PRIMARY KEY,
    devis_id INT NOT NULL REFERENCES Devis(id),
    libelle VARCHAR(50),
    quantite INT NOT NULL,
    prix_unitaire NUMERIC(12,2) NOT NULL,
    montant NUMERIC(12,2) NOT NULL
);

CREATE TABLE Statut(
    id SERIAL PRIMARY KEY,
    libelle VARCHAR(50) --exemple: Forage commence, Forage termine, etc.
);

CREATE TABLE Travaux(
    id SERIAL PRIMARY KEY,
    demande_id INT NOT NULL REFERENCES Demande(id),
    statut_id INT NOT NULL REFERENCES Statut(id),
    date_debut DATE,
    date_fin DATE
);

CREATE TABLE Demande_Status(
    Travaux_id INT NOT NULL REFERENCES Travaux(id),
    Status_id INT NOT NULL REFERENCES Statut(id),
    date DATE
);
