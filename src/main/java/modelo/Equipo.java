
package modelo;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Equipo {
    private String nombre;
    private String pais;
    private List<Competidor> competidores = new ArrayList<>();

    public Equipo(String nombre, String pais) {
        this.nombre = nombre;
        this.pais = pais;
    }

    public void agregarCompetidor(Competidor c) { if (c != null) competidores.add(c); }

    public String getNombre() { return nombre; }
    public String getPais() { return pais; }
    public List<Competidor> getCompetidores() { return Collections.unmodifiableList(competidores); }

    public String obtenerDatosEquipo() {
        StringBuilder sb = new StringBuilder();
        sb.append(nombre).append(" (").append(pais).append(")\n");
        for (Competidor c : competidores) sb.append(" - ").append(c.obtenerDatos()).append("\n");
        return sb.toString();
    }
}
