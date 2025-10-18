
package vista;

import modelo.*;
import java.util.*;


public class VistaConsola {
    private final Scanner sc = new Scanner(System.in);

    public String pedirTexto(String msg){
        System.out.print(msg);
        return sc.nextLine().trim();
    }
    public int pedirEnteroPositivo(String msg){
        while(true){
            try{
                System.out.print(msg);
                int v = Integer.parseInt(sc.nextLine().trim());
                if(v>0) return v;
            }catch(Exception ignored){}
            System.out.println("Valor inválido. Intenta nuevamente (entero > 0).");
        }
    }
    public int pedirEnteroNoNegativo(String msg){
        while(true){
            try{
                System.out.print(msg);
                int v = Integer.parseInt(sc.nextLine().trim());
                if(v>=0) return v;
            }catch(Exception ignored){}
            System.out.println("Valor inválido. Intenta nuevamente (entero >= 0).");
        }
    }
    public double pedirDoublePositivo(String msg){
        while(true){
            try{
                System.out.print(msg);
                double v = Double.parseDouble(sc.nextLine().trim());
                if(v>0) return v;
            }catch(Exception ignored){}
            System.out.println("Valor inválido. Intenta nuevamente (número > 0).");
        }
    }
    public int pedirOpcion(String msg, int min, int max){
        while(true){
            try{
                System.out.print(msg);
                int v = Integer.parseInt(sc.nextLine().trim());
                if(v>=min && v<=max) return v;
            }catch(Exception ignored){}
            System.out.println("Opción inválida. Intenta nuevamente.");
        }
    }

    public void mostrar(String texto){ System.out.println(texto); }

    public void mostrarReporte(Competencia c){
        System.out.println(c.generarReporte());
    }
    public void mostrarTabla(Map<Competidor,Integer> tabla){
        System.out.println("=== TABLA FINAL DE PUNTOS ===");
        int pos=1; for(var e : tabla.entrySet()){
            System.out.println((pos++) + ". " + e.getKey().obtenerDatos() + " -> " + e.getValue() + " pts");
        }
    }
}
