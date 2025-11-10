package clases;

import enumeraciones.Estado;
import clases.Promocion;
import clases.Cliente;

public class Pedido {

    //atributos
    public int id = 0;
    public Estado estado;
    public double descuento;
    public String motivoCancelado;
    public double total;
    public Items[] items = new Items[3];
    public String fecha;

    //constructor
    public Pedido(Estado estado) {
        this.estado = estado;
        this.id += 1;
    }

    // añadir una observacion
    public boolean añadirObservacion(String observacion) {
        System.out.println("Observacion: " + observacion);
        return true;
    }

    //cambia el estado
    public boolean cambiarEstado(Estado estado) {
        boolean comprobar = false;

        if ((this.estado == Estado.CREADO && estado == Estado.PREPARADO) || (this.estado == Estado.ENTREGADO && estado == Estado.CREADO)) {
            this.estado = estado;
            comprobar = true;
        }

        if (this.estado == Estado.PREPARADO && estado == Estado.LISTO) {
            this.estado = estado;
            comprobar = true;
        }

        if (this.estado == Estado.LISTO && estado == Estado.ENTREGADO) {
            this.estado = estado;
            comprobar = true;
        }
        if (comprobar == true) {
            System.out.println("se cambio a estado: " + this.estado);
        } else {
            System.out.println("No se pueden saltar pasos");
        }
        return true;
    }
    //cancela el pedido

    public boolean cancelarElPedido(String motivo) {
        //borra todos los datos del pedido
        for (int i = 0; i < items.length; i++) {
            items[i] = null;
        }
        //escribe el motivo
        if (this.estado == Estado.CREADO || this.estado == Estado.PREPARADO) {
           
            this.estado = estado.CANCELADO;
            System.out.println("pedido cancelado");
            System.out.println("motivo: " + motivo);
        } else {
             System.out.println("no se puede cancelar el pedido");
        }

        return true;
    }
//calcula el descuento total del cupon

    public double calcularDescuento(double porcentaje) {
        double subtotal = 0;
        //suma los valores de los productos ignorando los vacios
        for (int i = 0; i < items.length; i++) {
            if (items[i] != null) {
                subtotal = subtotal + items[i].precio;
            }
        }
        //calcula cuanto se tiene que restar al valor total
        descuento = subtotal * (porcentaje / 100);
        System.out.println("se aplico un descuento del :" + porcentaje + "%");
        return descuento;
    }
//agrega un item a la lista

    public boolean agregarItem(Items aggitems) {
        //busca un espacio y lo agrega
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null) {
                items[i] = aggitems;
                break;
            }
        }
        return true;
    }

    //elimina el item
    public boolean eliminarItem(Items elimitems) {
        //busca en el vector el producto y lo hace nulo
        if (this.estado == Estado.CREADO) {
            for (int i = 0; i < items.length; i++) {
                if (items[i] != null && items[i] == elimitems) {
                    System.out.println("se elimino :" +items[i].bebida);
                    items[i] = null;
                    break;
                }
            }
            

        } else {

            System.out.println("no se puede eliminar el item");

        }
        return true;
    }
//calcula el valor total que hay que pagar

    public double calcularTotal() {
        double total = 0;
        double subtotal = 0;
        //suma todos los valores excepto los nulos
        for (int i = 0; i < items.length; i++) {
            if (items[i] != null) {
                subtotal = subtotal + items[i].precio;
            }
            //le resta el descuto
            total = subtotal - descuento;
            this.total = total;
        }
        return this.total;

    }
}
