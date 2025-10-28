package tienda;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final List<Producto> productos = new ArrayList<>();
    private static final List<Pedido> pedidos = new ArrayList<>();

    public static void main(String[] args) {
        int opcion = 99;
        while(opcion != 0) {
            mostrarMenu();
            opcion = leerEntero("Elegí una opción: ");
            switch (opcion) {
                case 1 -> agregarProducto();
                case 2 -> listarProductos();
                case 3 -> buscarActualizarProducto();
                case 4 -> eliminarProducto();
                case 5 -> crearPedido();
                case 6 -> listarPedidos();
                case 0 -> System.out.println("Saliendo");
                default -> System.out.println("Error");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("SISTEMA DE GESTIÓN - TECHLAB");
        System.out.println("1. Agregar producto");
        System.out.println("2. Listar productos");
        System.out.println("3. Buscar/Actualizar producto");
        System.out.println("4. Eliminar producto");
        System.out.println("5. Crear pedido");
        System.out.println("6. Listar pedidos");
        System.out.println("0. Salir");
    }

    private static void agregarProducto() {
        System.out.print("Nombre del producto: ");
        String nombre = sc.nextLine();
        double precio = leerDouble("Precio: ");
        int stock = leerEntero("Stock inicial: ");

        Producto p = new Producto(nombre, precio, stock);
        productos.add(p);
        System.out.println("Producto agregado: " + p);
    }

    private static void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }
        System.out.println("\n--- Lista de productos ---");
        for (Producto p : productos) {
            System.out.println(p);
        }
    }


    private static void buscarActualizarProducto() {
        int id = leerEntero("Ingrese ID del producto: ");
        Producto encontrado = buscarPorId(id);
        if (encontrado == null) {
            System.out.println("Producto no encontrado.");
            return;
        }
        System.out.println("Encontrado: " + encontrado);

        System.out.print("¿Desea actualizar precio o stock? (s/n): ");
        if (sc.nextLine().equalsIgnoreCase("s")) {
            double nuevoPrecio = leerDouble("Nuevo precio (actual " + encontrado.getPrecio() + "): ");
            int nuevoStock = leerEntero("Nuevo stock (actual " + encontrado.getStock() + "): ");
            try {
                encontrado.setPrecio(nuevoPrecio);
                encontrado.setStock(nuevoStock);
                System.out.println("Producto actualizado: " + encontrado);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }


    private static void eliminarProducto() {
        int id = leerEntero("Ingrese ID del producto a eliminar: ");
        Producto p = buscarPorId(id);
        if (p == null) {
            System.out.println("Producto no encontrado.");
            return;
        }
        System.out.print("¿Confirma eliminacion? (s/n): ");
        if (sc.nextLine().equalsIgnoreCase("s")) {
            productos.remove(p);
            System.out.println("Producto eliminado.");
        }
    }


    private static void crearPedido() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos");
            return;
        }

        Pedido pedido = new Pedido();
        while (true) {
            listarProductos();
            int id = leerEntero("Ingrese ID del producto (0 para salir): ");
            if (id == 0) break;
            Producto p = buscarPorId(id);
            if (p == null) {
                System.out.println("ID inválido.");
                continue;
            }
            int cantidad = leerEntero("Cantidad: ");
            try {
                p.reducirStock(cantidad);
                pedido.agregarLinea(new LineaPedido(p, cantidad));
                System.out.println("Producto agregado al pedido.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        if (pedido.getLineas().isEmpty()) {
            System.out.println("Pedido vacio");
        } else {
            pedidos.add(pedido);
            System.out.println("Pedido creado:\n" + pedido);
        }
    }


    private static void listarPedidos() {
        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
            return;
        }
        for (Pedido p : pedidos) {
            System.out.println("\n" + p);
        }
    }


    private static Producto buscarPorId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    private static int leerEntero(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                int n = Integer.parseInt(sc.nextLine());
                return n;
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }
    }

    private static double leerDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                double d = Double.parseDouble(sc.nextLine());
                return d;
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido");
            }
        }
    }
}
