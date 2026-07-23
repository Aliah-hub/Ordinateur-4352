CREATE TABLE marque(
    id_marque SERIAL PRIMARY KEY,
    libelle VARCHAR(100)
);

CREATE TABLE modele(
    id_modele SERIAL PRIMARY KEY,
    id_marque INT,
    libelle VARCHAR(100),
    CONSTRAINT fk_marque FOREIGN KEY (id_marque) REFERENCES marque(id_marque) ON DELETE CASCADE
);

CREATE TABLE ordinateur(
    id_ordinateur SERIAL PRIMARY KEY,
    id_modele INT,
    ram INT,
    processeur VARCHAR(100),
    disque_dur INT,
    CONSTRAINT fk_model FOREIGN KEY (id_modele) REFERENCES modele(id_modele) ON DELETE CASCADE
);

CREATE TABLE utilisateurs(
    id SERIAL PRIMARY KEY,
    login VARCHAR(100),
    mot_de_passe VARCHAR(100),
    role VARCHAR(50)
);

CREATE TABLE etat(
    id SERIAL PRIMARY KEY,
    libelle VARCHAR(100)
);

CREATE TABLE type_panne(
    id SERIAL PRIMARY KEY,
    libelle VARCHAR(100)
);

CREATE TABLE ordinateur_etat(
    id SERIAL PRIMARY KEY,
    id_ordinateur INT,
    id_etat INT,
    id_type_panne INT,
    observations VARCHAR(255),
    date DATE,
    CONSTRAINT fk_ordi FOREIGN KEY (id_ordinateur) REFERENCES ordinateur(id_ordinateur) ON DELETE CASCADE,
    CONSTRAINT fk_etat FOREIGN KEY (id_etat) REFERENCES etat(id) ON DELETE CASCADE,
    CONSTRAINT fk_type_panne FOREIGN KEY (id_type_panne) REFERENCES type_panne(id) ON DELETE SET NULL
);

INSERT INTO utilisateurs(login, mot_de_passe, role) VALUES('admin', 'admin', 'admin');
INSERT INTO utilisateurs(login, mot_de_passe, role) VALUES('Aliah', 'aliah', 'utilisateur');


