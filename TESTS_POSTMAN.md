# Tests Postman / Swagger (port 8081)  — Swagger : http://localhost:8081/swagger-ui.html

Prérequis : créer 2 agences, 3 véhicules (marques/statuts/tarifs variés, dont une marque "Peugeot", un tarif > 100 et un statut DISPONIBLE),
1 client et 2 réservations pour ce client.

## Atelier JPQL
| # | Requête |
|---|---------|
| 1 | GET /vehicule/getByAgence/1 |
| 2 | GET /reservation/getByClient/1 |
| 3 | GET /agence/countVehicules      -> [["Tunis",3],["Sfax",0]] |
| 4 | GET /client/countReservations   -> [["Ben Ali","Ahmed",2]] |

## Atelier Keywords
| Scénario | Keyword | Requête |
|---|---|---|
| 1  | findByMarque | GET /vehicule/marque/Peugeot |
| 5  | findByMarqueContaining | GET /vehicule/marque-contient?chaine=eu |
| 8  | findByTarifJournalierGreaterThan | GET /vehicule/tarif-superieur?tarif=100 |
| 11 | findByMarqueAndStatut | GET /vehicule/disponibles/marque/Peugeot |
| 17 | findByStatutOrderByTarifJournalierAsc | GET /vehicule/disponibles/tarif-croissant |

## Exemples de corps JSON
POST /agence            {"nom":"Agence Tunis","ville":"Tunis","adresse":"Av. Habib Bourguiba","telephone":"71000000"}
POST /vehicule          {"immatriculation":"123 TUN 4567","marque":"Peugeot","modele":"208","categorie":"CITADINE","tarifJournalier":120.00,"statut":"DISPONIBLE","agence":{"idAgence":1}}
POST /client            {"nom":"Ben Ali","prenom":"Ahmed","email":"a@b.tn","telephone":"20000000","numPermis":"P123","dateInscription":"2026-12-01"}
POST /reservation       {"dateDebut":"2026-12-15","dateFin":"2026-12-20","statut":"CONFIRMEE","client":{"idClient":1},"vehicule":{"idVehicule":1}}
