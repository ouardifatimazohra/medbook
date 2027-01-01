package ma.upf.medbook.rendezvous;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Duration;
import java.time.LocalDateTime;
import ma.upf.medbook.medecin.Medecin;
import ma.upf.medbook.patient.Patient;

@Entity
@Table(name = "rendez_vous")
public class RendezVous {

    public static final Duration DUREE = Duration.ofMinutes(30);

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "medecin_id", nullable = false)
    private Medecin medecin;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @Column(nullable = false)
    private LocalDateTime debut;

    @Column(nullable = false)
    private LocalDateTime fin;

    @Column(length = 255)
    private String motif;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private StatutRendezVous statut;

    protected RendezVous() {
        // Requis par JPA
    }

    public RendezVous(Medecin medecin, Patient patient, LocalDateTime debut, String motif) {
        this.medecin = medecin;
        this.patient = patient;
        this.debut = debut;
        this.fin = debut.plus(DUREE);
        this.motif = motif;
        this.statut = StatutRendezVous.PLANIFIE;
    }

    public Long getId() {
        return id;
    }

    public Medecin getMedecin() {
        return medecin;
    }

    public Patient getPatient() {
        return patient;
    }

    public LocalDateTime getDebut() {
        return debut;
    }

    public LocalDateTime getFin() {
        return fin;
    }

    public String getMotif() {
        return motif;
    }

    public StatutRendezVous getStatut() {
        return statut;
    }
}