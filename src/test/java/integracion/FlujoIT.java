
package integracion;

import modelo.*;
import controlador.ControladorCompetencia;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class FlujoIT {
    @Test
    void integraEquiposCompetidoresYTabla() {
        Competencia comp = new Competencia("Evento");
        Equipo col = new Equipo("Colombia", "COL");
        Equipo esp = new Equipo("España", "ESP");
        col.agregarCompetidor(new Velocista("Laura", 24, "COL", 12, 1.68, 60, 980));
        esp.agregarCompetidor(new Fondista("Pedro", 26, "ESP", 20, 1.75, 68, 72));
        comp.agregarEquipo(col); comp.agregarEquipo(esp);
        var ctrl = new ControladorCompetencia();
        Map<Competidor,Integer> tabla = ctrl.generarTablaPuntos(comp.getEquipos(), 0);
        assertEquals(2, tabla.size());
    }
}
