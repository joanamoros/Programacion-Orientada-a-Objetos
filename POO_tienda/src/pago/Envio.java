package pago;

import java.util.ArrayList;
import java.util.Scanner;
import menu.MenuEnvio;
import otros.FormaEnvio;
import otros.Pedido;
import pago.MetodoPago;
import pago.PayPal;
import pago.TarjetaCredito;

public class Envio {
    
    public static void procesoDeEnvio(Pedido pedido) { // Recibir el pedido como parámetro
        Scanner scanner = new Scanner(System.in);
        
        // Paso 1: Seleccionar forma de envío
        ArrayList<FormaEnvio> formasEnvio = FormaEnvio.obtenerElementos();
        MenuEnvio.paso1();
        
        String opcionEnvio = scanner.nextLine().toUpperCase();
        FormaEnvio formaEnvioSeleccionada = null;
        
        switch (opcionEnvio) {
            case "1": formaEnvioSeleccionada = formasEnvio.get(0); break;
            case "2": formaEnvioSeleccionada = formasEnvio.get(1); break;
            case "3": formaEnvioSeleccionada = formasEnvio.get(2); break;
            case "4": formaEnvioSeleccionada = formasEnvio.get(3); break;
            case "V": return;
            default:
                System.out.println("Opción no válida.");
                return;
        }
        
        // Paso 2: Dirección de envío
        MenuEnvio.paso2();
        String direccionEnvio = scanner.nextLine();
        
        // Paso 3: Forma de pago
        MenuEnvio.paso3();
        String opcionPago = scanner.nextLine().toUpperCase();
        MetodoPago metodoPago = null;
        
        switch (opcionPago) {
            case "P":
                System.out.print("Usuario PayPal: ");
                String usuarioPaypal = scanner.nextLine();
                System.out.print("Fecha de alta de la cuenta PayPal: ");
                String fechaAltaPaypal = scanner.nextLine();
                metodoPago = new PayPal("Pago mediante PayPal", usuarioPaypal, fechaAltaPaypal);
                break;
                
            case "T":
                System.out.print("Tipo de tarjeta de crédito: ");
                String tipoTarjeta = scanner.nextLine();
                System.out.print("Número de tarjeta: ");
                String numeroTarjeta = scanner.nextLine();
                System.out.print("Fecha de caducidad de la tarjeta: ");
                String fechaCaducidad = scanner.nextLine();
                System.out.print("CVC: ");
                String cvc = scanner.nextLine();
                System.out.print("Titular que aparece en la tarjeta de crédito: ");
                String titular = scanner.nextLine();
                metodoPago = new TarjetaCredito("Pago mediante tarjeta", tipoTarjeta, numeroTarjeta, fechaCaducidad, cvc, titular);
                break;
                
            case "V":
                return;
                
            default:
                System.out.println("Opción no válida.");
                return;
        }
        
        // Actualizar el pedido con los datos recogidos
        pedido.setFormaEnvio(formaEnvioSeleccionada);
        pedido.setDireccionEnvio(direccionEnvio);
        pedido.setMetodoPago(metodoPago);
        
        // Paso 4: Resumen y confirmación
        mostrarResumenPedido(pedido);
        MenuEnvio.paso4();
        
        String opcionConfirmacion = scanner.nextLine().toUpperCase();
        
        switch (opcionConfirmacion) {
            case "R":
                System.out.println("PEDIDO REALIZADO CORRECTAMENTE, ESPERAMOS VERLE PRONTO EN NUESTRA TIENDA");
                // Limpiar el carrito después de realizar el pedido
                pedido.vaciarPedido();
                break;
            case "D":
                System.out.println("PEDIDO DESCARTADO");
                break;
            case "V":
                // Volver al menú anterior
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
    }
    
    private static void mostrarResumenPedido(Pedido pedido) {
        System.out.println("-----------------------------------");
        System.out.println("NUMERO DE PEDIDO: " + pedido.getNumeroPedido());
        // Mostrar los datos del cliente
        System.out.println("-----------------------------------");
        System.out.println("Opción de envío: " + pedido.getFormaEnvio().dameCadena());
        System.out.println("Dirección de entrega: " + pedido.getDireccionEnvio());
        System.out.println("-----------------------------------");
        pedido.mostrarProductosEnPedido(); // Este método ya existe y muestra los productos
        System.out.println("Importe Neto total: " + String.format("%.2f", pedido.calcularTotalNeto()) + "€");
        System.out.println("Impuestos: " + String.format("%.2f", pedido.calcularTotalImpuestos()) + "€");
        System.out.println("Gastos de envío: " + String.format("%.2f", pedido.calcularCostoEnvio()) + "€");
        System.out.println("IMPORTE TOTAL: " + String.format("%.2f", pedido.calcularTotalPedidoMasEnvio()) + "€");
        System.out.println("-----------------------------------");
    }
}
