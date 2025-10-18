
package modelo;

public class Fondista extends Competidor {
    private int resistencia;

    public Fondista(String nombre, int edad, String pais, int rankingMundial, double estatura, double peso, int resistencia) {
        super(nombre, edad, pais, rankingMundial, estatura, peso);
        this.resistencia = resistencia;
    }

    @Override
    public String toString() {
        return "Fondista -> " + super.toString();
    }
}

