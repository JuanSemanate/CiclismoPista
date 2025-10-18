
package aplicacion;

import controlador.ControladorCompetencia;
import modelo.*;
import vista.VistaConsola;
import java.util.*;


public class Principal {
    public static void main(String[] args) {
        VistaConsola vista = new VistaConsola();
        vista.mostrar("=== Mundial de Ciclismo de Pista - Cali ===");
        String nombreEvento = vista.pedirTexto("Nombre del evento: ");
        Competencia competencia = new Competencia(
            nombreEvento.isBlank()? "Mundial de Ciclismo de Pista - Cali" : nombreEvento
        );

        int cantEquipos = vista.pedirEnteroPositivo("¿Cuántos equipos vas a registrar? ");
        for(int i=1;i<=cantEquipos;i++){
            vista.mostrar("\n-- Equipo #"+i+" --");
            String nomEquipo = vista.pedirTexto("Nombre del equipo: ");
            String paisEq = vista.pedirTexto("País del equipo: ");
            Equipo eq = new Equipo(nomEquipo, paisEq);

            int cantCompetidores = vista.pedirEnteroPositivo("¿Cuántos competidores en este equipo? ");
            for(int j=1;j<=cantCompetidores;j++){
                vista.mostrar("\nCompetidor #"+j);
                String nombre = vista.pedirTexto("Nombre: ");
                int edad = vista.pedirEnteroPositivo("Edad: ");
                String pais = vista.pedirTexto("País que representa: ");
                int ranking = vista.pedirEnteroPositivo("Ranking mundial (número): ");
                double est = vista.pedirDoublePositivo("Estatura (m): ");
                double peso = vista.pedirDoublePositivo("Peso (kg): ");
                int tipo = vista.pedirOpcion("Tipo (1=Velocista, 2=Fondista): ",1,2);
                Competidor c;
                if(tipo==1){
                    int potencia = vista.pedirEnteroPositivo("Potencia (entero): ");
                    c = new Velocista(nombre, edad, pais, ranking, est, peso, potencia);
                }else{
                    int resistencia = vista.pedirEnteroPositivo("Resistencia (entero): ");
                    c = new Fondista(nombre, edad, pais, ranking, est, peso, resistencia);
                }
                eq.agregarCompetidor(c);
            }
            competencia.agregarEquipo(eq);
        }

        vista.mostrar("\n== Final del evento: actualización de ranking ==");
        vista.mostrar("1) Actualizar con puntos directos");
        vista.mostrar("2) Actualizar con puntos * multiplicador");
        int modo = vista.pedirOpcion("Elige opción: ",1,2);

        for(Equipo e : competencia.getEquipos()){
            vista.mostrar("\nEquipo: "+e.getNombre()+" ("+e.getPais()+")");
            for(Competidor c : e.getCompetidores()){
                vista.mostrar("Competidor: " + c.obtenerDatos());
                int pts = vista.pedirEnteroNoNegativo("Puntos obtenidos: ");
                if(modo==1) c.actualizarRanking(pts);
                else{
                    double mult = vista.pedirDoublePositivo("Multiplicador (ej. 1.5): ");
                    c.actualizarRanking(pts, mult);
                }
            }
        }

        vista.mostrarReporte(competencia);
        ControladorCompetencia ctrl = new ControladorCompetencia();
        Map<Competidor,Integer> tabla = ctrl.generarTablaPuntos(competencia.getEquipos(), 0);
        vista.mostrarTabla(tabla);
        vista.mostrar("\nFin del programa.");
    }
}
