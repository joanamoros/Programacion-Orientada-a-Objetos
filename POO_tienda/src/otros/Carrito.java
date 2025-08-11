package otros;

import java.util.ArrayList;
import producto.Producto;

public class Carrito {
    private ArrayList<Producto> productos;
    
    public Carrito() {
        this.productos = new ArrayList<>();
    }
    
    public void agregarProducto(Producto producto, int cantidad) {
        // Verificar si el producto ya existe en el carrito
        for (Producto p : productos) {
            if (p.getCodigo().equals(producto.getCodigo())) {
                p.setCantidad(p.getCantidad() + cantidad);
                return;
            }
        }
        // Si no existe, agregarlo como nuevo
        producto.setCantidad(cantidad);
        productos.add(producto);
    }
    
    public void vaciarCarrito() {
        productos.clear();
    }
    
    public ArrayList<Producto> getProductos() {
        return productos;
    }
    
    public boolean estaVacio() {
        return productos.isEmpty();
    }
}