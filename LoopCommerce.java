import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LoopCommerce {

    //   ----------- Variables globales ------------------
    static Scanner sc = new Scanner(System.in);
    static int opcion;
    static double precio;
    static double total;
    static String producto;
    static List<String> productos = new ArrayList<>();
    static List<Double> precios = new ArrayList<>();


    //   -------------------------  Funciones -----------------------------
    static void menu(){
        System.out.println("===== Menú =====");
        System.out.println("1. Ver productos disponibles");
        System.out.println("2. Agregar productos al carrito");
        System.out.println("3. Ver subtotal actual");
        System.out.println("4. Realizar checkout");
        System.out.println("5. Salir");
        System.out.print("Ingrese una opción: ");
    }

    static void mostrar() {
        if (productos != null && !productos.isEmpty()) {
            for (int i=0; i < productos.size(); i++) {
                System.out.println("Producto: " + productos.get(i) + " - Precio: " + precios.get(i));
            }
        }else{
            System.out.println("El stock de productos esta vacio, porfavor agregue productos para continuar");
        }
    }

    static void opcionAgregar(){
        int opcion_agregar;
        System.out.print("Para agregar productos ingrese cualquier número distinto de 0: ");
        opcion_agregar = sc.nextInt();
        while (opcion_agregar != 0) {
            System.out.print("Ingrese un producto: ");
            producto = sc.next();
            System.out.print("Ingrese el precio: ");
            precio = sc.nextDouble();
            productos.add(producto);
            precios.add(precio);
            total = total + precio;
            System.out.print("Agregue empezar a agregar productos aprete enter, de lo contrario ingrese 0: ");
            opcion_agregar = sc.nextInt();
        }
    }

    static double verTotal() {
        return total;
    }

    static void checkout() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos en el carrito. No se puede realizar la compra.");
        } else {

            String[] pasosCheckout = {
                    "Validación de stock",
                    "Confirmación de datos",
                    "Procesamiento de pago",
                    "Generación de envío"
            };

            System.out.println("Iniciando proceso de compra...");

            for (int i = 0; i < pasosCheckout.length; i++) {
                System.out.println("Paso " + (i + 1) + ": " + pasosCheckout[i]);
            }

            System.out.println("Total a pagar: " + total);
            System.out.println("Checkout completado. ¡Gracias por su compra!");
        }
    }

    static void opciones(int op) {
        switch (op) {
            case 1 -> mostrar();
            case 2 -> opcionAgregar();
            case 3 -> verTotal();
            case 4 -> checkout();
            default -> System.out.println("Opción inválida...");
        };

    }


    public static void main(String[] args) {
        do {
            menu();
            opcion = sc.nextInt();
            opciones(opcion);
        } while (opcion != 5);


        sc.close();
    }
}