import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = null;
        
        try {
            scanner = new Scanner(System.in);
            
            System.out.println("=== SISTEMA DE GESTIÓN DE INVENTARIO ===");
            System.out.println("Registro de Producto Alimenticio");
            System.out.println("----------------------------------------");
            
            // Solicitar datos al usuario
            System.out.print("Ingrese el código del producto: ");
            String codigo = scanner.nextLine();
            
            System.out.print("Ingrese el nombre del producto: ");
            String nombre = scanner.nextLine();
            
            System.out.print("Ingrese el precio del producto: ");
            double precio = scanner.nextDouble();
            scanner.nextLine(); // Limpiar buffer
            
            System.out.print("Ingrese la fecha de caducidad (YYYY-MM-DD): ");
            String fechaCaducidad = scanner.nextLine();
            
            // Crear el producto alimenticio
            ProductoAlimenticio producto = new ProductoAlimenticio(codigo, nombre, precio, fechaCaducidad);
            
            // Mostrar detalles del producto creado
            System.out.println("\n=== PRODUCTO REGISTRADO EXITOSAMENTE ===");
            System.out.println("Detalles del producto:");
            System.out.println("Código: " + producto.getCodigo());
            System.out.println("Nombre: " + producto.getNombre());
            System.out.println("Precio: $" + producto.getPrecio());
            System.out.println("Fecha de Caducidad: " + producto.getFechaCaducidad());
            System.out.println("Representación completa: " + producto.toString());
            
        } catch (InventarioException e) {
            System.err.println("Error de negocio: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Error de validación: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
        } finally {
            // Cerrar el scanner en el bloque finally para garantizar que siempre se cierre
            if (scanner != null) {
                scanner.close();
            }
        }
        
        // Mostrar contador total de productos
        System.out.println("\nTotal de productos creados: " + Producto.getContadorProductos());
        System.out.println("=== PROGRAMA FINALIZADO ===");
    }
}