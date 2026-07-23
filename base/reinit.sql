TRUNCATE TABLE ordinateur_etat, ordinateur, type_panne, etat, modele, marque RESTART IDENTITY CASCADE;

INSERT INTO marque(libelle) VALUES('Dell');
INSERT INTO marque(libelle) VALUES('HP');
INSERT INTO marque(libelle) VALUES('Lenovo');
INSERT INTO marque(libelle) VALUES('Acer');

INSERT INTO modele(id_marque, libelle) VALUES(1, 'Optiplex');
INSERT INTO modele(id_marque, libelle) VALUES(2, 'Prodesk');
INSERT INTO modele(id_marque, libelle) VALUES(3, 'ThinkCentre');
INSERT INTO modele(id_marque, libelle) VALUES(2, 'ProBook');
INSERT INTO modele(id_marque, libelle) VALUES(1, 'Lattitude');
INSERT INTO modele(id_marque, libelle) VALUES(1, 'Precision');
INSERT INTO modele(id_marque, libelle) VALUES(3, 'ThinkCentre');
INSERT INTO modele(id_marque, libelle) VALUES(4, 'Ventnon');

INSERT INTO etat(libelle) VALUES('fonctionnel');
INSERT INTO etat(libelle) VALUES('non-fonctionnel');

INSERT INTO type_panne(libelle) VALUES('Alimentation');
INSERT INTO type_panne(libelle) VALUES('Carte-mere');
INSERT INTO type_panne(libelle) VALUES('Disque-dure');

INSERT INTO ordinateur(id_modele, ram, processeur, disque_dur) VALUES(1, 16, 'Intel Core i7', 512);
INSERT INTO ordinateur(id_modele, ram, processeur, disque_dur) VALUES(2, 8, 'Intel Core i7', 256);
INSERT INTO ordinateur(id_modele, ram, processeur, disque_dur) VALUES(3, 8, 'Intel Core i5', 512);
INSERT INTO ordinateur(id_modele, ram, processeur, disque_dur) VALUES(4, 16, 'Intel Core i9', 512);
INSERT INTO ordinateur(id_modele, ram, processeur, disque_dur) VALUES(5, 16, 'Intel Core i5', 512);
INSERT INTO ordinateur(id_modele, ram, processeur, disque_dur) VALUES(6, 16, 'Intel Core i7', 256);
INSERT INTO ordinateur(id_modele, ram, processeur, disque_dur) VALUES(3, 8, 'Intel Core i9', 256);
INSERT INTO ordinateur(id_modele, ram, processeur, disque_dur) VALUES(8, 8, 'Intel Core i7', 256);

INSERT INTO ordinateur_etat(id_ordinateur, id_etat, id_type_panne, observations, date) VALUES(1, 1, NULL, 'Nety tsara', '2026-07-21');
INSERT INTO ordinateur_etat(id_ordinateur, id_etat, id_type_panne, observations, date) VALUES(1, 2, 3, 'tsy nandeha tampoka', '2026-07-22');
INSERT INTO ordinateur_etat(id_ordinateur, id_etat, id_type_panne, observations, date) VALUES(1, 1, NULL, 'zay vao nety', '2026-07-23');
INSERT INTO ordinateur_etat(id_ordinateur, id_etat, id_type_panne, observations, date) VALUES(2, 1, NULL, 'milamina', '2026-07-22');
INSERT INTO ordinateur_etat(id_ordinateur, id_etat, id_type_panne, observations, date) VALUES(2, 2, 1, 'tsy milamina', '2026-07-23');
INSERT INTO ordinateur_etat(id_ordinateur, id_etat, id_type_panne, observations, date) VALUES(3, 2, 1, 'tsy nandeha', '2026-07-21');
INSERT INTO ordinateur_etat(id_ordinateur, id_etat, id_type_panne, observations, date) VALUES(3, 1, NULL, 'nandeha', '2026-07-22');
INSERT INTO ordinateur_etat(id_ordinateur, id_etat, id_type_panne, observations, date) VALUES(3, 2, 2, 'tsy nandeha', '2026-07-23');
INSERT INTO ordinateur_etat(id_ordinateur, id_etat, id_type_panne, observations, date) VALUES(4, 1, NULL, 'tsy misy kianina', '2026-07-23');
INSERT INTO ordinateur_etat(id_ordinateur, id_etat, id_type_panne, observations, date) VALUES(5, 1, NULL, 'mandeha tsara', '2026-07-21');
INSERT INTO ordinateur_etat(id_ordinateur, id_etat, id_type_panne, observations, date) VALUES(5, 2, 3, 'tsy hay hoe ahoana', '2026-07-23');
INSERT INTO ordinateur_etat(id_ordinateur, id_etat, id_type_panne, observations, date) VALUES(6, 2, 1, 'tsy mety velona mihitsy', '2026-07-23');
INSERT INTO ordinateur_etat(id_ordinateur, id_etat, id_type_panne, observations, date) VALUES(7, 1, NULL, 'nandeha', '2026-07-21');
INSERT INTO ordinateur_etat(id_ordinateur, id_etat, id_type_panne, observations, date) VALUES(7, 2, 2, 'maty tampoka', '2026-07-23');
INSERT INTO ordinateur_etat(id_ordinateur, id_etat, id_type_panne, observations, date) VALUES(8, 1, NULL, 'milamina tsara', '2026-07-23');

