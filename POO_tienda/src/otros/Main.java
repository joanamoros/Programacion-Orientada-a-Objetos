package otros;

import java.util.Scanner;
import java.util.ArrayList;

import cliente.GestorUsuarios;
import menu.Login;
import menu.MenuBienvenida;
import menu.SignIn;

public class Main {

	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;
        GestorUsuarios gestorUsuarios = new GestorUsuarios();
        
        Pedido pedido = new Pedido(new ArrayList<>(), null, null, null);
        
        while (!salir) {
            MenuBienvenida.inicio();

            String opcion = scanner.nextLine().toUpperCase();

            switch (opcion) {
                case "R":
                    Login.Entrar(gestorUsuarios, scanner, pedido); 
                    break;

                case "A":
                    SignIn.Alta(gestorUsuarios, scanner);
                    break;
                    
                case "I":
                    Compra.menuCompra(pedido); 
                    break;
                    
                case "S":
                    salir = true; 
                    break; 
                    
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
                    break;
            }
        }
    }
}


