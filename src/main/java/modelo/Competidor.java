
package modelo;


public abstract class Competidor {
    private String nombre;
    private int edad;
    private String pais;
    private int rankingMundial;
    private double estatura;
    private double peso;

    public Competidor(String nombre, int edad, String pais, int rankingMundial, double estatura, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
        this.rankingMundial = rankingMundial;
        this.estatura = estatura;
        this.peso = peso;
    }

    // Sobrecargas para actualizar ranking
    public void actualizarRanking(int puntos) {
        int mejora = Math.max(0, puntos) / 10;
        this.rankingMundial = Math.max(1, this.rankingMundial - mejora);
    }
    public void actualizarRanking(int puntos, double multiplicador) {
        int total = (int) Math.round(Math.max(0, puntos) * Math.max(0.0, multiplicador));
        actualizarRanking(total);
    }

    public String obtenerDatos() {
        return String.format("%s (%s) - Edad: %d, Ranking: %d, Est: %.2f m, Peso: %.1f kg",
                nombre, pais, edad, rankingMundial, estatura, peso);
    }

    @Override
    public String toString() {
        return "Competidor{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", pais='" + pais + '\'' +
                ", rankingMundial=" + rankingMundial +
                ", estatura=" + estatura +
                ", peso=" + peso +
                '}';
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getPais() { return pais; }
    public int getRankingMundial() { return rankingMundial; }
    public double getEstatura() { return estatura; }
    public double getPeso() { return peso; }

    public void setRankingMundial(int rankingMundial) { this.rankingMundial = rankingMundial; }
}
