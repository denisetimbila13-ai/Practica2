package sportcenter;

public class Cancha {
    private int codigo;
    private String tipo;
    private String ubicacion;
    private double costoHora;
    private boolean disponible;
    
    public Cancha(int codigo, String tipo, String ubicacion, double costoHora) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.ubicacion = ubicacion;
        this.costoHora = costoHora;
        this.disponible = true;
    }
    public int getCodigo() {
        return codigo;
    }
    public boolean isDisponible() {
        return disponible;
    }
    public void reservar() {
        disponible = false;
    }
    public void liberar() {
        disponible = true;
    }
    public String toString() {
        return "Código: " + codigo +
                "  Tipo: " + tipo +
                "  Ubicación: " + ubicacion +
                "  Costo: $" + costoHora +
                "  Disponible: " + disponible;
    }
}