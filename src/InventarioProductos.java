import java.util.ArrayList;
public class InventarioProductos {
    private ArrayList<Producto> productos;
    public InventarioProductos() {
        productos = new ArrayList<>();
        // 5 productos iniciales
        productos.add(new Producto(1, "Laptop", 850.00));
        productos.add(new Producto(2, "Mouse", 15.00));
        productos.add(new Producto(3, "Teclado", 25.00));
        productos.add(new Producto(4, "Monitor", 180.00));
        productos.add(new Producto(5, "USB 32GB", 8.00));
    }
    public boolean existeId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) return true;
        }
        return false;
    }
    public boolean agregarProducto(Producto nuevo) {
        if (existeId(nuevo.getId())) {
            return false;
        }
        productos.add(nuevo);
        return true;
    }
    public ArrayList<Producto> listar() {
        return productos;
    }
    public void ordenarPorPrecioDesc() {
        for (int i = 0; i < productos.size() - 1; i++) {
            for (int j = 0; j < productos.size() - 1 - i; j++) {
                if (productos.get(j).getPrecio() < productos.get(j + 1).getPrecio()) {
                    Producto tmp = productos.get(j);
                    productos.set(j, productos.get(j + 1));
                    productos.set(j + 1, tmp);
                }
            }
        }
    }
    public void ordenarPorId() {
        for (int i = 0; i < productos.size() - 1; i++) {
            for (int j = 0; j < productos.size() - 1 - i; j++) {
                if (productos.get(j).getId() > productos.get(j + 1).getId()) {
                    Producto tmp = productos.get(j);
                    productos.set(j, productos.get(j + 1));
                    productos.set(j + 1, tmp);
                }
            }
        }
    }
    public Producto buscarPorId(int idBuscado) {
        ordenarPorId();
        int inicio = 0;
        int fin = productos.size() - 1;
        while (inicio <= fin) {
            int mid = (inicio + fin) / 2;
            Producto p = productos.get(mid);
            if (p.getId() == idBuscado) {
                return p;
            } else if (idBuscado < p.getId()) {
                fin = mid - 1;
            } else {
                inicio = mid + 1;
            }
        }
        return null;
    }
    public Producto buscarPorNombre(String nombre) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }
}