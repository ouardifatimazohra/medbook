package ma.upf.medbook.rendezvous;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;
import ma.upf.medbook.medecin.Medecin;
import ma.upf.medbook.patient.Patient;
import ma.upf.medbook.specialite.Specialite;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RendezVousTest {

    private final Medecin medecin =
            new Medecin("Alami", "Sara", "sara.alami@medbook.test", new Specialite("Cardiologie"));
    private final Patient patient =
            new Patient("Idrissi", "Omar", "omar.idrissi@medbook.test", "0600000000");

    @Test
    @DisplayName("Un nouveau rendez-vous dure 30 minutes")
    void nouveauRendezVousDureTrenteMinutes() {
        // Arrange : preparer les donnees
        LocalDateTime debut = LocalDateTime.of(2027, 1, 4, 10, 0);

        // Act : executer l'action testee
        RendezVous rendezVous = new RendezVous(medecin, patient, debut, "Consultation");

        // Assert : verifier le resultat
        assertThat(rendezVous.getFin()).isEqualTo(LocalDateTime.of(2027, 1, 4, 10, 30));
    }

    @Test
    @DisplayName("Un nouveau rendez-vous est planifie")
    void nouveauRendezVousEstPlanifie() {
        LocalDateTime debut = LocalDateTime.of(2027, 1, 4, 10, 0);

        RendezVous rendezVous = new RendezVous(medecin, patient, debut, null);

        assertThat(rendezVous.getStatut()).isEqualTo(StatutRendezVous.PLANIFIE);
    }
}