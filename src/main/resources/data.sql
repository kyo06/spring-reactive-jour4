-- ==========================
-- CLIENTS
-- ==========================

INSERT INTO client (name, email, password, phone, address)
VALUES
    ('Jean Dupont', 'jean.dupont@test.fr', 'password123', '0102030405', '10 Rue de Paris, Paris'),
    ('Marie Martin', 'marie.martin@test.fr', 'password123', '0607080910', '25 Avenue de Lyon, Lyon'),
    ('Pierre Durand', 'pierre.durand@test.fr', 'password123', '0611223344', '15 Boulevard Victor Hugo, Marseille'),
    ('Sophie Bernard', 'sophie.bernard@test.fr', 'password123', '0677889900', '8 Place Bellecour, Lyon'),
    ('Lucas Petit', 'lucas.petit@test.fr', 'password123', '0699887766', '3 Rue Nationale, Lille');

-- ==========================
-- FACTURES
-- ==========================

INSERT INTO facture (id_client, libelle, montant)
VALUES
    (1, 'Abonnement Internet', 49.99),
    (1, 'Téléphonie Mobile', 19.99),
    (1, 'Maintenance Informatique', 89.50),

    (2, 'Assurance Habitation', 120.00),
    (2, 'Électricité', 75.30),

    (3, 'Hébergement Web', 15.99),
    (3, 'Nom de domaine', 9.99),

    (4, 'Formation Spring Boot', 450.00),
    (4, 'Support Technique', 120.00),

    (5, 'Licence Logicielle', 299.99),
    (5, 'Renouvellement Licence', 99.99);