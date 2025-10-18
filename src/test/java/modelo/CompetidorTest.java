
package modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CompetidorTest {
    @Test
    void sobrecargaActualizaRanking() {
        Velocista v = new Velocista("Ana", 23, "COL", 15, 1.65, 58, 900);
        v.actualizarRanking(50);
        int r1 = v.getRankingMundial();
        v.actualizarRanking(40, 1.5);
        int r2 = v.getRankingMundial();
        assertTrue(r2 <= r1);
    }
}
