package menu;

import java.util.Scanner;

import cliente.ClienteRegistrado;
import cliente.GestorUsuarios;
import excepciones.CredencialesInvalidasException;
import otros.Compra;
import otros.Pedido;

public class Login {
	public static void Entrar(GestorUsuarios gestorUsuarios, Scanner scanner, Pedido pedido) {
	    System.out.println("Seleccionaste Usuario registrado");
	    
	    System.out.print("Introduce tu correo: ");
	    String correoR = scanner.next();
	    
	    System.out.print("Contrasena: ");
	    String contrasenaR = scanner.next();
	    
	    // Lanzamos una excepción si el correo o la contraseña son incorrectos
	    try {
	        // Usamos el nuevo método para obtener el usuario
	        ClienteRegistrado usuario = gestorUsuarios.obtenerUsuarioPorCredenciales(correoR, contrasenaR);

	        if (usuario != null) {
	            // Mostramos el mensaje de bienvenida con el nombre
	            System.out.println("Bienvenido " + usuario.getNombre() + "!");
	            Compra.menuCompra(pedido);
	        } else {
	            throw new CredencialesInvalidasException("Correo o contrasena incorrectos. Inténtalo de nuevo.");
	        }
	    } catch (CredencialesInvalidasException e) {
	        System.out.println(e.getMessage());
	    }
	}
}
