package clases;

import enumeraciones.Talla;

public class Promocion {

    //atributos
    public int id;
    public String descripcion;
    public String nombreBebida;
    public Talla talla;
    public boolean soloUnCliente;
    public double descuento;
    public String fecha;
    //contructor

    public Promocion(int id, String descripcion, String nombreBebida, Talla talla, double descuento, String fecha) {
        this.id = id;
        this.descripcion = descripcion;
        this.nombreBebida = nombreBebida;
        this.talla = talla;
        this.soloUnCliente = false;
        this.descuento = descuento;
        this.fecha = fecha;
    }

    public Talla getTalla() {
        return talla;
    }

    public void setNombreBebida(String nombreBebida) {
        this.nombreBebida = nombreBebida;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    public String getNombreBebida() {
        return nombreBebida;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setSoloUnCliente(boolean soloUnCliente) {
        this.soloUnCliente = soloUnCliente;
    }
    
    
}
