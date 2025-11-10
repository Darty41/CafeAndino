package ec.edu.espoch.cafeandino;

import clases.Cliente;
import clases.Factura;
import clases.Items;
import clases.Pedido;
import clases.Promocion;
import enumeraciones.Estado;
import java.util.Scanner;
import enumeraciones.Talla;
import enumeraciones.TipoPago;

public class CafeAndino {

    public static void main(String[] args) {
        Promocion lattemediano = new Promocion(1, "hasta agotar stock", "Latte", Talla.MEDIANO, 10, "hoy");
        Pedido pedido1 = new Pedido(Estado.CREADO);
        System.out.println("Estado:" + pedido1.estado);
        //recibe el pedido de ana
        Cliente cliente1 = new Cliente(0, "ANA", "", "");
        //agrega un latte y un expreso
        Items item1 = new Items("Latte", Talla.MEDIANO, 10);
        item1.agregarExtra("avena");
        item1.aplicarPromocion(lattemediano, cliente1);
        pedido1.agregarItem(item1);
        //aplica promocion
        item1.aplicarPromocion(lattemediano, cliente1);
        Items item2 = new Items("Expreso", Talla.PEQUEÑO, 10);
        pedido1.agregarItem(item2);
        //muestra el pedido
        System.out.println("id del pedido: " + pedido1.id);
        System.out.println("Nombre:" + cliente1.nombre);
        for (int i = 0; i < pedido1.items.length; i++) {

            if (pedido1.items[i] != null) {
                System.out.println("bebida: " + pedido1.items[i].bebida);
                System.out.println("talla:" + pedido1.items[i].talla);
                for (int j = 0; j < pedido1.items[i].extra.length; j++) {
                    if (pedido1.items[i].extra[j] != null) {
                        System.out.println("extra: " + pedido1.items[i].extra[j]);
                    }
                }
                System.out.println("precio: " + pedido1.items[i].precio);
            }
        }
        System.out.println("su total es de: " + pedido1.calcularTotal());
        //cambia de estado a preparado
        pedido1.cambiarEstado(Estado.PREPARADO);
        //cambia de estado a listo
        pedido1.cambiarEstado(Estado.LISTO);
        //agrego una observacion
        pedido1.añadirObservacion("\nlatte con avena y expreso corto");
        //cambia de estado a entregado
        pedido1.cambiarEstado(Estado.ENTREGADO);
        //se crea otro pedido
        Pedido pedido2 = new Pedido(Estado.CREADO);
        System.out.println("Estado:" + pedido2.estado);
        Cliente cliente2 = new Cliente(2, "Andres", "", "");
        item1 = new Items("chocolate", Talla.GRANDE, 13);
        item1.agregarExtra("galleta");
        item1.agregarExtra("galleta");
        pedido2.agregarItem(item1);
        //comprueba la promocion
         item1.aplicarPromocion(lattemediano, cliente2);
        //muestra el pedido
        System.out.println("\n\nid del pedido: " + pedido1.id);
        System.out.println("Nombre:" + cliente2.nombre);
        for (int i = 0; i < pedido2.items.length; i++) {
            if (pedido2.items[i] != null) {
                System.out.println("bebida: " + pedido2.items[i].bebida);
                System.out.println("talla:" + pedido2.items[i].talla);
                for (int j = 0; j < pedido1.items[i].extra.length; j++) {
                    if (pedido2.items[i].extra[j] != null) {
                        System.out.println("extra: " + pedido2.items[i].extra[j]);
                    }
                }
                System.out.println("precio: " + pedido2.items[i].precio);
            }
        }
        //cambia de estado
        pedido2.cambiarEstado(Estado.PREPARADO);
        pedido2.eliminarItem(item1);
        //ccancela el pedido
        pedido2.cancelarElPedido("cliente cambio de opinion");
        //crea otro pedido
        Pedido pedido3 = new Pedido(Estado.CREADO);
        Cliente cliente3 = new Cliente(12312, "Danny", "12323131", "calle siempre viva");
        //crea el item del pedido 3
        item1 = new Items("Latte", Talla.GRANDE, 10);
        item1.agregarExtra("cereal");
        pedido3.agregarItem(item1);
        //comprueba la promocion
         item1.aplicarPromocion(lattemediano, cliente2);
         //calcula el total
        pedido3.calcularTotal();
        item1.aplicarPromocion(lattemediano, cliente1);
        pedido3.agregarItem(item1);
        //manda una advertencia
        pedido3.añadirObservacion("sin trazas de nueces");
        pedido3.añadirObservacion("cambio de jarra y limpieza extra");
        //cambia estado
        pedido3.cambiarEstado(Estado.PREPARADO);
        pedido3.cambiarEstado(Estado.LISTO);
        Factura factura = new Factura(TipoPago.Efectivo);
        //muestra la facrtura
        factura.generarFactura(pedido3, cliente3);
        //crea otra factura
        Pedido pedido4 = new Pedido(Estado.CREADO);
        pedido4.cambiarEstado(Estado.ENTREGADO);
        Cliente cliente4 = new Cliente(12312, "franchute", "123312311", "calle siempre viva");
        //crea el item del pedido 3
        item1 = new Items("Chailate", Talla.GRANDE, 20);
        item1.agregarExtra("avena");
        pedido4.agregarItem(item1);
        //comprueba la promocion
         item1.aplicarPromocion(lattemediano, cliente2);
         //calcula el total
        pedido4.calcularTotal();
        item1.aplicarPromocion(lattemediano, cliente1);
        pedido4.agregarItem(item1);
        //manda una advertencia
        pedido4.añadirObservacion("sin trazas de nueces");
        pedido4.añadirObservacion("cambio de jarra y limpieza extra");
        //cambia estado
        pedido4.cambiarEstado(Estado.PREPARADO);
        pedido4.cambiarEstado(Estado.LISTO);
        factura = new Factura(TipoPago.Tarjeta);
        //muestra la facrtura
        factura.generarFactura(pedido4, cliente4);
        pedido4.cambiarEstado(Estado.ENTREGADO);

    }
}
