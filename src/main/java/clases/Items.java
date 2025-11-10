package clases;

import enumeraciones.Talla;
import java.util.Scanner;

public class Items {

    //atributos
    public String bebida;
    public Talla talla;
    public String[] extra = new String[4];
    public double precio;
    public int identificador = 0;
    //constructores

    public Items(String bebida, Talla talla, double precio) {
        this.bebida = bebida;
        this.talla = talla;
        this.precio = precio;
        this.identificador += 1;
    }

    public boolean agregarExtra(String nombre) {
        for (int i = 0; i < extra.length; i++) {
            if (extra[i] == null) {
                extra[i] = nombre;
                break;
            }

        }
        return true;
    }

    public boolean cambiarTalla(Talla talla) {
        this.talla = talla;
        return true;
    }

    public boolean eliminarExtra() {
        for (int i = 0; i < extra.length; i++) {
            if (extra[i] == null) {
                extra[i] = null;
                break;
            }
        }
        return true;
    }

    public double aplicarPromocion(Promocion promocion, Cliente cliente) {
        double descuento = 0;
        if (promocion != null && promocion.getNombreBebida() == this.bebida && this.talla == promocion.getTalla()) {
            descuento = precio * (promocion.descuento / 100);
            promocion.setSoloUnCliente(true);
        }
        this.precio-=descuento;

        return this.precio;

    }

}
