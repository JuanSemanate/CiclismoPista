
package modelo;

public class Velocista extends Competidor {
    private int potencia;

    public Velocista(String nombre, int edad, String pais, int rankingMundial, double estatura, double peso, int potencia) {
        super(nombre, edad, pais, rankingMundial, estatura, peso);
        this.potencia = potencia;
    }

    @Override
    public String toString() {
        return "Velocista -> " + super.toString();
    }
}

