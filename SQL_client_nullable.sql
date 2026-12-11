-- À exécuter UNE fois dans phpMyAdmin (onglet SQL, base autoloc_db) si la table client existe déjà :
-- Hibernate (ddl-auto=update) ne retire pas les contraintes NOT NULL existantes.
ALTER TABLE client MODIFY email VARCHAR(100) NULL, MODIFY telephone VARCHAR(20) NULL;
