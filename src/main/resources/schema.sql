CREATE TABLE IF NOT EXISTS client(
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
     name VARCHAR(255),
    email VARCHAR(255),
    password VARCHAR(255),
    phone VARCHAR(255),
    address VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS facture(
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    id_client INTEGER,
    libelle VARCHAR(255),
    montant DOUBLE
);