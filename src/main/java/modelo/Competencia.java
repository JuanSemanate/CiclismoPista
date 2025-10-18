
package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Competencia {
    private String nombreEvento;
    private List<Equipo> equipos = new ArrayList<>();

    public Competencia(String nombreEvento) { this.nombreEvento = nombreEvento; }
    public void agregarEquipo(Equipo e) { if (e != null) equipos.add(e); }
    public List<Equipo> getEquipos() { return Collections.unmodifiableList(equipos); }

    public String generarReporte() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(nombreEvento).append(" ===\n");
        for (Equipo e : equipos) sb.append(e.obtenerDatosEquipo()).append("\n");
        return sb.toString();
    }
}
