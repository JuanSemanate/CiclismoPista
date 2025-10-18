
package controlador;

import modelo.*;
import java.util.*;


public class ControladorCompetencia {

    // Estructura anidada: calculamos tabla desde equipos/competidores
    public Map<Competidor, Integer> generarTablaPuntos(List<Equipo> equipos, int puntosBase) {
        Map<Competidor, Integer> tabla = new HashMap<>();
        for (Equipo e : equipos) {
            for (Competidor c : e.getCompetidores()) {
                tabla.put(c, puntosBase);
            }
        }
        // ordenar desc (aunque todos tengan el mismo base, dejamos la estructura)
        List<Map.Entry<Competidor,Integer>> ord = new ArrayList<>(tabla.entrySet());
        ord.sort((a,b)->Integer.compare(b.getValue(), a.getValue()));
        LinkedHashMap<Competidor,Integer> res = new LinkedHashMap<>();
        for (var en : ord) res.put(en.getKey(), en.getValue());
        return res;
    }
}
