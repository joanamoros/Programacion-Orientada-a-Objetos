package otros;

import interfaz.IMostrable;
import java.util.ArrayList;


public class FormaEnvio implements IMostrable {
	private String descripcion;
    private double costoEnvio;
    private int plazoEntrega;
    private String descripcionDetallada;

    public FormaEnvio(String descripcion, double costoEnvio, int plazoEntrega, String descripcionDetallada) {
        this.descripcion = descripcion;
        this.costoEnvio = costoEnvio;
        this.plazoEntrega = plazoEntrega;
        this.descripcionDetallada = descripcionDetallada;
    }
    
    public static ArrayList<FormaEnvio> obtenerElementos() {
        ArrayList<FormaEnvio> formasEnvio = new ArrayList<FormaEnvio>();
        
        formasEnvio.add(new FormaEnvio("Entrega hoy", 9.99, 0, "Entrega en el mismo día"));
        formasEnvio.add(new FormaEnvio("Envío 1 día", 5.00, 1, "Entrega al día siguiente"));
        formasEnvio.add(new FormaEnvio("Envío exprés", 3.45, 3, "Entrega en 3 días laborales"));
        formasEnvio.add(new FormaEnvio("Envío estándar", 0.00, 5, "Entrega en 5 días laborales"));
        
        return formasEnvio;
    }
    
    public String dameCadena() {
        return descripcion + " (" + costoEnvio + "€, " + plazoEntrega + " días)";
    }

    // Getters y setters
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getCostoEnvio() {
        return costoEnvio;
    }

    public void setCostoEnvio(double costoEnvio) {
        this.costoEnvio = costoEnvio;
    }

    public int getPlazoEntrega() {
        return plazoEntrega;
    }

    public void setPlazoEntrega(int plazoEntrega) {
        this.plazoEntrega = plazoEntrega;
    }

    public String getDescripcionDetallada() {
        return descripcionDetallada;
    }

    public void setDescripcionDetallada(String descripcionDetallada) {
        this.descripcionDetallada = descripcionDetallada;
    }
}
