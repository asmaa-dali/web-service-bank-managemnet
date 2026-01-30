CREATE DATABASE GestionBanque;
USE GestionBanque;

CREATE TABLE Client (
   NumClient INT PRIMARY KEY AUTO_INCREMENT, -- incrementation automatique du num de client 
   NomPrenom VARCHAR(255),
   -- Email VARCHAR(255),
   RaisonSocial VARCHAR(255),
   RC CHAR(17) UNIQUE NOT NULL, -- registre de commerce
   ArtImp CHAR(11) UNIQUE NOT NULL -- numero darticle
);

CREATE TABLE Banque (
   NumBanque INT PRIMARY KEY AUTO_INCREMENT,
   NomBanque VARCHAR(255),
   Adresse VARCHAR(255)
);

CREATE TABLE Adherant (
   NumCompte INT PRIMARY KEY UNIQUE NOT NULL,
   NumBanque INT,
   NumClient INT,
   FOREIGN KEY (NumBanque) REFERENCES Banque(NumBanque),
   FOREIGN KEY (NumClient) REFERENCES Client(NumClient)
);
CREATE TABLE OpBancaire (
   NumOperation INT PRIMARY KEY AUTO_INCREMENT,
   NumBanque INT,
   NumCompte INT,
   DateOp DATE,
   NumCheque VARCHAR(50),
   LibelleCheque VARCHAR(255),
   Debit DECIMAL(10,2),
   Credit DECIMAL(10,2),
   FOREIGN KEY (NumBanque) REFERENCES Banque(NumBanque) ON DELETE CASCADE,
   FOREIGN KEY (NumCompte) REFERENCES Adherant(NumCompte) ON DELETE CASCADE
);
SHOW TABLES;
SET FOREIGN_KEY_CHECKS = 0; -- Désactiver les contraintes de clés étrangères
TRUNCATE TABLE Client;
TRUNCATE TABLE Banque;
SET FOREIGN_KEY_CHECKS = 1; -- Réactiver les contraintes de clés étrangères







INSERT INTO Client (NomPrenom, RaisonSocial, RC, ArtImp) VALUES
('Ali Bensalem',  'Bensalem Industries', 'RC123456789ABCDE1', '12345678901'),
('Sofia Larbi',  'Larbi Commerce', 'RC987654321ABCDE2', '98765432102'),
('Karim Touati',  'Touati Tech', 'RC456123789ABCDE3', '45612378903'),
('Leila Hamdi', 'Hamdi Solutions', 'RC789456123ABCDE4', '78945612304'),
('Nadia Ferhat',  'Ferhat Digital', 'RC654987321ABCDE6', '65498732106'),
('Samir Ouali',  'Ouali Construction', 'RC147258369ABCDE7', '14725836907'),
('Fatima Zohra Belhadj',  'Belhadj Co.', 'RC369852147ABCDE8', '36985214708'),
('Mohamed Amrani', 'Amrani Auto', 'RC258369147ABCDE9', '25836914709'),
('Yasmine Boudjemaa',  'Boudjemaa Design', 'RC159753468ABCDE0', '15975346810');

INSERT INTO Banque (NomBanque, Adresse) VALUES
('Banque Nationale Algérie (BNA)', 'Rue Didouche Mourad, Alger'),
('Banque Extérieure Algérie (BEA)', 'Avenue Ahmed Ghermoul, Alger'),
('Crédit Populaire Algérie (CPA)', 'Rue Hassiba Ben Bouali, Alger'),
('Banque de lAgriculture et du Développement Rural (BADR)', 'Rue Hassani Issad, Alger'),
('Banque de Développement Local (BDL)', 'Place des Martyrs, Alger'),
('Société Générale Algérie', 'Rue Ben M’hidi, Oran'),
('Trust Bank Algeria', 'Avenue de l’Indépendance, Constantine'),
('Arab Bank Algeria', 'Avenue de la Palestine, Annaba'),
('Natixis Algérie', 'Boulevard Sidi Yahia, Hydra, Alger'),
('Al Salam Bank Algérie', 'Avenue de l’ALN, Béjaïa');


INSERT INTO Adherant (NumCompte, NumBanque, NumClient) VALUES
(101, 1, 1),  -- Ali Bensalem -> Banque Nationale d'Algérie (BNA)
(102, 1, 2),  -- Sofia Larbi -> Banque Extérieure d'Algérie (BEA)
(103, 3, 3),  -- Karim Touati -> Crédit Populaire d'Algérie (CPA)
(104, 3, 4),  -- Leila Hamdi -> Banque de l'Agriculture et du Développement Rural (BADR)
(105, 5, 5),  -- Rachid Meziane -> Banque de Développement Local (BDL)
(106, 6, 6),  -- Nadia Ferhat -> Société Générale Algérie
(107, 6, 7),  -- Samir Ouali -> Trust Bank Algeria
(108, 8, 8),  -- Fatima Zohra Belhadj -> Arab Bank Algeria
(109, 10, 9);  -- Mohamed Amrani -> Natixis Algérie


INSERT INTO OpBancaire (NumBanque, NumCompte, DateOp, NumCheque, LibelleCheque, Debit, Credit) VALUES
(1, 101, '2024-03-01', 'CHQ123456', 'Paiement facture électricité', 5000.00, 0.00),
(1, 101, '2024-03-02', 'CHQ654321', 'Virement salaire', 0.00, 20000.00),
(1, 102, '2024-03-03', 'CHQ789012', 'Achat matériel informatique', 12000.00, 0.00),
(3, 103, '2024-03-04', 'CHQ345678', 'Encaissement client', 0.00, 15000.00),
(3, 104, '2024-03-05', 'CHQ901234', 'Remboursement prêt', 8000.00, 0.00),
(5, 105, '2024-03-06', 'CHQ567890', 'Versement initial', 0.00, 50000.00),
(6, 106, '2024-03-07', 'CHQ112233', 'Frais de gestion', 3000.00, 0.00),
(6, 107, '2024-03-08', 'CHQ445566', 'Achat fournitures', 2500.00, 0.00),
(8, 108, '2024-03-09', 'CHQ778899', 'Virement partenaire', 0.00, 18000.00),
(10, 109, '2024-03-10', 'CHQ998877', 'Paiement loyer', 7000.00, 0.00);

INSERT INTO OpBancaire (NumBanque, NumCompte, DateOp, NumCheque, LibelleCheque, Debit, Credit) VALUES
-- Transactions pour le client 5 (NumCompte = 105, NumBanque = 5)
(5, 105, '2024-03-09', 'CHQ111111', 'Paiement fournisseur', 12000.00, 0.00),
(5, 105, '2024-03-09', 'CHQ222222', 'Encaissement facture client', 0.00, 25000.00),
(5, 105, '2024-03-09', 'CHQ333333', 'Virement vers épargne', 8000.00, 0.00),
(5, 105, '2024-03-09', 'CHQ444444', 'Paiement impôts', 5000.00, 0.00),
(5, 105, '2024-03-09', 'CHQ555555', 'Virement partenaire', 0.00, 15000.00),

-- Transactions pour le client 6 (NumCompte = 106, NumBanque = 6)
(6, 106, '2024-03-09', 'CHQ666666', 'Remboursement prêt', 7000.00, 0.00),
(6, 106, '2024-03-09', 'CHQ777777', 'Encaissement projet', 0.00, 30000.00),
(6, 106, '2024-03-09', 'CHQ888888', 'Paiement abonnement logiciel', 2000.00, 0.00),
(6, 106, '2024-03-09', 'CHQ999999', 'Règlement facture fournisseur', 10000.00, 0.00),
(6, 106, '2024-03-09', 'CHQ000000', 'Versement initial épargne', 0.00, 20000.00);

INSERT INTO OpBancaire (NumBanque, NumCompte, DateOp, NumCheque, LibelleCheque, Debit, Credit) VALUES
-- Transactions pour le client 5 (NumCompte = 105, NumBanque = 5)
(12, 105, '2024-03-09', 'CHQ111111', 'Paiement fournisseur', 12000.00, 0.00),
(12, 105, '2024-03-09', 'CHQ222222', 'Encaissement facture client', 0.00, 25000.00),
(5, 105, '2024-03-09', 'CHQ333333', 'Virement vers épargne', 8000.00, 0.00),
(5, 105, '2024-03-09', 'CHQ444444', 'Paiement impôts', 5000.00, 0.00),
(5, 105, '2024-03-09', 'CHQ555555', 'Virement partenaire', 0.00, 15000.00),

-- SELECT * FROM CLIENT ; 
-- DELETE FROM CLIENT WHERE   NumClient ='10';