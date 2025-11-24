import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class InventarioProductos {

    private ArrayList<Producto> productos;

    public InventarioProductos() {
        productos = new ArrayList<>();

        productos.add(new Producto(3, "Manzana", 0.50));
        productos.add(new Producto(1, "Leche", 1.20));
        productos.add(new Producto(5, "Pan", 0.30));
        productos.add(new Producto(2, "Queso", 2.50));
        productos.add(new Producto(4, "Arroz", 1.00));
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public boolean agregarProducto(Producto nuevo) {
        for (Producto p : productos) {
            if (p.getId() == nuevo.getId()) {
                return false;
            }
        }
        productos.add(nuevo);
        return true;
    }

    //lineal
    public Producto buscarPorNombre(String nombre) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }
    //preciodesendente
    public void ordenarPorPrecioDesc() {
        Collections.sort(productos, new Comparator<Producto>() {
            @Override
            public int compare(Producto p1, Producto p2) {
                return Double.compare(p2.getPrecio(), p1.getPrecio()); // descendente
            }
        });
    }

    //idascendente
    public void ordenarPorId() {
        Collections.sort(productos, new Comparator<Producto>() {
            @Override
            public int compare(Producto p1, Producto p2) {
                return Integer.compare(p1.getId(), p2.getId());
            }
        });
    }

    //idbinario
    public Producto buscarBinariaPorId(int idBuscado) {

        ordenarPorId(); // importante

        int inicio = 0;
        int fin = productos.size() - 1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            Producto p = productos.get(medio);

            if (p.getId() == idBuscado) {
                return p;
            } else if (idBuscado < p.getId()) {
                fin = medio - 1;
            } else {
                inicio = medio + 1;
            }
        }

        return null;
    }
}