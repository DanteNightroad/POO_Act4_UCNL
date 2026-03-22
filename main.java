import java.util.ArrayList;
import java.util.Scanner;

// =======================
// CLASE ABSTRACTA
// =======================
abstract class Producto {
    protected String nombre;
    protected double precio;
    protected int stock;

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public abstract double calcularPrecioFinal();

    public void mostrarInfo() {
        System.out.println("Producto: " + nombre);
        System.out.printf("Precio base: $%.2f%n", precio);
        System.out.println("Stock: " + stock);
    }
}

// =======================
// INTERFAZ
// =======================
interface Descontable {
    double aplicarDescuento();
    double getPorcentajeDescuento(); // NUEVO
}

// =======================
// CLASE ELECTRONICO
// =======================
class Electronico extends Producto implements Descontable {
    private int garantiaMeses;

    public Electronico(String nombre, double precio, int stock, int garantiaMeses) {
        super(nombre, precio, stock);
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public double calcularPrecioFinal() {
        return precio * 1.16;
    }

    @Override
    public double aplicarDescuento() {
        return calcularPrecioFinal() * 0.9;
    }

    @Override
    public double getPorcentajeDescuento() {
        return 10;
    }
}

// =======================
// CLASE ALIMENTO
// =======================
class Alimento extends Producto {
    private String fechaCaducidad;

    public Alimento(String nombre, double precio, int stock, String fechaCaducidad) {
        super(nombre, precio, stock);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public double calcularPrecioFinal() {
        return precio;
    }
}

// =======================
// CLASE ROPA
// =======================
class Ropa extends Producto implements Descontable {
    private String talla;

    public Ropa(String nombre, double precio, int stock, String talla) {
        super(nombre, precio, stock);
        this.talla = talla;
    }

    @Override
    public double calcularPrecioFinal() {
        return precio * 1.08;
    }

    @Override
    public double aplicarDescuento() {
        return calcularPrecioFinal() * 0.85;
    }

    @Override
    public double getPorcentajeDescuento() {
        return 15;
    }
}

// =======================
// MAIN
// =======================
public class Main {
    public static void main(String[] args) {

        ArrayList<Producto> inventario = new ArrayList<>();

        // ELECTRONICOS (más reales)
        inventario.add(new Electronico("Laptop Gamer RTX", 25000, 100, 24));
        inventario.add(new Electronico("iPhone 13", 18000, 100, 12));
        inventario.add(new Electronico("Smart TV 55\"", 12000, 100, 12));
        inventario.add(new Electronico("Consola PS5", 14000, 100, 12));
        inventario.add(new Electronico("Bocina JBL", 2500, 100, 6));

        // ALIMENTOS
        inventario.add(new Alimento("Carne 1kg", 180, 200, "2026-04-10"));
        inventario.add(new Alimento("Arroz 1kg", 25, 200, "2027-01-01"));
        inventario.add(new Alimento("Frijol 1kg", 30, 200, "2027-01-01"));
        inventario.add(new Alimento("Leche 1L", 25, 200, "2026-04-01"));
        inventario.add(new Alimento("Huevos (30)", 90, 200, "2026-04-05"));

        // ROPA
        inventario.add(new Ropa("Playera Nike", 450, 500, "M"));
        inventario.add(new Ropa("Jeans Levis", 900, 300, "32"));
        inventario.add(new Ropa("Sudadera Adidas", 1200, 500, "L"));
        inventario.add(new Ropa("Chaqueta Puma", 1500, 500, "XL"));
        inventario.add(new Ropa("Tenis Deportivos", 2000, 500, "26"));

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== SISTEMA POS =====");
            System.out.println("1. Electrónicos");
            System.out.println("2. Alimentos");
            System.out.println("3. Ropa");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opción: ");

            if (!sc.hasNextInt()) {
                System.out.println("Entrada inválida.");
                sc.next();
                continue;
            }

            int opcion = sc.nextInt();

            if (opcion == 4) break;

            ArrayList<Producto> filtrados = new ArrayList<>();

            for (Producto p : inventario) {
                if (opcion == 1 && p instanceof Electronico) filtrados.add(p);
                if (opcion == 2 && p instanceof Alimento) filtrados.add(p);
                if (opcion == 3 && p instanceof Ropa) filtrados.add(p);
            }

            // 🔥 LISTADO MEJORADO
            System.out.println("\nProductos disponibles:");
            for (int i = 0; i < filtrados.size(); i++) {
                Producto p = filtrados.get(i);

                System.out.print((i + 1) + ". " + p.nombre +
                        " | Precio final: $" + String.format("%.2f", p.calcularPrecioFinal()) +
                        " | Stock: " + p.stock);

                if (p instanceof Descontable) {
                    Descontable d = (Descontable) p;
                    System.out.print(" | Desc: " + d.getPorcentajeDescuento() + "%");
                }

                System.out.println();
            }

            System.out.print("\nSelecciona producto: ");
            if (!sc.hasNextInt()) {
                System.out.println("Entrada inválida.");
                sc.next();
                continue;
            }

            int seleccion = sc.nextInt() - 1;

            if (seleccion < 0 || seleccion >= filtrados.size()) {
                System.out.println("Selección inválida.");
                continue;
            }

            Producto seleccionado = filtrados.get(seleccion);

            System.out.print("Cantidad: ");
            if (!sc.hasNextInt()) {
                System.out.println("Entrada inválida.");
                sc.next();
                continue;
            }

            int cantidad = sc.nextInt();

            if (cantidad <= 0) {
                System.out.println("Cantidad inválida.");
                continue;
            }

            if (cantidad > seleccionado.stock) {
                System.out.println("No hay suficiente stock.");
                continue;
            }

            double subtotal = seleccionado.calcularPrecioFinal() * cantidad;
            System.out.printf("\nSubtotal: $%.2f%n", subtotal);

            if (seleccionado instanceof Descontable) {
                Descontable d = (Descontable) seleccionado;
                double totalDesc = d.aplicarDescuento() * cantidad;
                System.out.printf("Total con descuento (%s%%): $%.2f%n",
                        d.getPorcentajeDescuento(), totalDesc);
            }

            seleccionado.stock -= cantidad;

            System.out.println("Compra realizada con éxito.");
        }

        sc.close();
        System.out.println("Sistema finalizado.");
    }
}
