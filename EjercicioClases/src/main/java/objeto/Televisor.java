package objeto;

public class Televisor {

    private String marca;
    private int resolucion;
    private String tipo;

    // Constructor vacío
    public Televisor() {
    }

    // Constructor con parámetros
    public Televisor(String marca, int resolucion, String tipo) {
        this.marca = marca;
        this.resolucion = resolucion;
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Televisor{" +
                "marca='" + marca + '\'' +
                ", resolucion=" + resolucion +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}