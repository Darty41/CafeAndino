package clases;

import enumeraciones.TipoPago;

public class Factura {

    //atributos
    public int id = 0;
    public TipoPago tipoPago;
    public double monto;
    public String RUC;
    public int idPedido;

    //contructor
    public Factura( TipoPago tipoPago) {
        this.id += 1;
        this.tipoPago = tipoPago;
    }

    public boolean generarFactura(Pedido pedido, Cliente cliente) {

        System.out.println("Nombre: " + cliente.identificacion);
        System.out.println("id: " + id);
        System.out.println("tipo de pago: " + tipoPago);
        System.out.println("monto: " + pedido.total );
        System.out.println("ruc: " + cliente.RUC);
        System.out.println("id Pedido: " + pedido.id);
        System.out.println("direccion: "+ cliente.direccion);
        //muestra el pedido
        for (int i = 0; i < pedido.items.length; i++) {
            if (pedido.items[i] != null) {
                System.out.println("bebida: " + pedido.items[i].bebida);
                System.out.println("talla:" + pedido.items[i].talla);
                for (int j = 0; j < pedido.items[i].extra.length; j++) {
                    if (pedido.items[i].extra[j] != null) {
                        System.out.println("extra: " + pedido.items[i].extra[j]);
                    }
                }
                System.out.println("precio: " + pedido.items[i].precio);
            }
        }
        if (tipoPago == TipoPago.Tarjeta) {
            double puntos = pedido.total/100;
            System.out.println("puntos de fidelidad"+puntos);
        }

        return true;
    }
}
