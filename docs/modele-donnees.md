\# Modèle de données



```mermaid

erDiagram

&#x20;   SPECIALITE ||--o{ MEDECIN : "regroupe"

&#x20;   MEDECIN ||--o{ HORAIRE : "consulte pendant"

&#x20;   MEDECIN ||--o{ RENDEZ\_VOUS : "assure"

&#x20;   PATIENT ||--o{ RENDEZ\_VOUS : "réserve"



&#x20;   SPECIALITE {

&#x20;       bigint id PK

&#x20;       varchar nom UK

&#x20;   }

&#x20;   MEDECIN {

&#x20;       bigint id PK

&#x20;       varchar nom

&#x20;       varchar prenom

&#x20;       varchar email UK

&#x20;       bigint specialite\_id FK

&#x20;   }

&#x20;   HORAIRE {

&#x20;       bigint id PK

&#x20;       bigint medecin\_id FK

&#x20;       varchar jour

&#x20;       time heure\_debut

&#x20;       time heure\_fin

&#x20;   }

&#x20;   PATIENT {

&#x20;       bigint id PK

&#x20;       varchar nom

&#x20;       varchar prenom

&#x20;       varchar email UK

&#x20;       varchar telephone

&#x20;   }

&#x20;   RENDEZ\_VOUS {

&#x20;       bigint id PK

&#x20;       bigint medecin\_id FK

&#x20;       bigint patient\_id FK

&#x20;       timestamp debut

&#x20;       timestamp fin

&#x20;       varchar motif

&#x20;       varchar statut

&#x20;   }

```

