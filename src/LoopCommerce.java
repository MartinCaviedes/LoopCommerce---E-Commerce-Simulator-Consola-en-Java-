import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LoopCommerce {
    public static void main(String[] args) {
        List<String> productos = new ArrayList<>();
        List<Integer> precios = new ArrayList<>();
        int opcion;
        String producto;
        int precio;
        int total = 0;

        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("===== Menú =====");
            System.out.println("1. Ver productos disponibles");
            System.out.println("2. Agregar productos al carrito");
            System.out.println("3. Ver subtotal actual");
            System.out.println("4. Realizar checkout");
            System.out.println("5. Salir");
            System.out.print("Ingrese una opción: ");
            opcion = sc.nextInt();

            if (opcion==1) {
                for (int i=0; i < productos.size(); i++) {
                    System.out.println("Producto: " + productos.get(i) + " - Precio: " + precios.get(i));
                }
            } else if (opcion==2) {
                int opcion_agregar;
                System.out.print("Para agregar productos ingrese cualquier número distinto de 0: ");
                opcion_agregar = sc.nextInt();
                while (opcion_agregar != 0) {
                    System.out.print("Ingrese un producto: ");
                    producto = sc.next();
                    System.out.print("Ingrese el precio: ");
                    precio = sc.nextInt();
                    productos.add(producto);
                    precios.add(precio);
                    total = total + precio;
                    System.out.print("Agregue empezar a agregar productos aprete enter, de lo contrario ingrese 0: ");
                    opcion_agregar = sc.nextInt();
                }
            } else if (opcion==3) {
                System.out.println("Total: " + total);
            } else if (opcion == 4) {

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

            } else {
                System.out.printf("Ingrese una opción valida");
            }


        }while (opcion != 5);
    }
}