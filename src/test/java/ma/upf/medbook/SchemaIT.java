package ma.upf.medbook;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DuplicateKeyException;

class SchemaIT extends IntegrationTestBase {

    private static final String AJOUTER_SPECIALITE = "INSERT INTO specialite (nom) VALUES (?)";

    @Test
    @DisplayName("Une specialite est enregistree")
    void specialiteEnregistree() {
        jdbcTemplate.update(AJOUTER_SPECIALITE, "Cardiologie");

        Integer nombre = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM specialite", Integer.class);
        assertThat(nombre).isEqualTo(1);
    }

    @Test
    @DisplayName("Deux specialites ne peuvent pas avoir le meme nom")
    void specialiteEnDoubleRefusee() {
        jdbcTemplate.update(AJOUTER_SPECIALITE, "Cardiologie");

        assertThatThrownBy(() -> jdbcTemplate.update(AJOUTER_SPECIALITE, "Cardiologie"))
                .isInstanceOf(DuplicateKeyException.class);
    }
}