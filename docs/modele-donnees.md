# Modèle de données

```mermaid
erDiagram
    SPECIALITE ||--o{ MEDECIN : "regroupe"
    MEDECIN ||--o{ HORAIRE : "consulte pendant"
    MEDECIN ||--o{ RENDEZ_VOUS : "assure"
    PATIENT ||--o{ RENDEZ_VOUS : "réserve"

    SPECIALITE {
        bigint id PK
        varchar nom UK
    }
    MEDECIN {
        bigint id PK
        varchar nom
        varchar prenom
        varchar email UK
        bigint specialite_id FK
    }
    HORAIRE {
        bigint id PK
        bigint medecin_id FK
        varchar jour
        time heure_debut
        time heure_fin
    }
    PATIENT {
        bigint id PK
        varchar nom
        varchar prenom
        varchar email UK
        varchar telephone
    }
    RENDEZ_VOUS {
        bigint id PK
        bigint medecin_id FK
        bigint patient_id FK
        timestamp debut
        timestamp fin
        varchar motif
        varchar statut
    }
```