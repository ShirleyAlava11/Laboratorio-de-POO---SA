/**
 * Clase que representa un producto alimenticio en el inventario.
 * Hereda de Producto y aniade atributos especificos de productos alimenticios.
 * 
 * @author [Tu nombre]
 * @version 1.0
 */
public class ProductoAlimenticio extends Producto{
    private String fechaCaducidad;
    /**
     * Constructor de la clase ProductoAlimenticio.
     * 
     * @param codigo El código identificador del producto
     * @param nombre El nombre del producto
     * @param precio El precio del producto
     * @param fechaCaducidad La fecha de caducidad del producto alimenticio
     * @throws InventarioException Si la fecha de caducidad es una fecha pasada
     * @throws IllegalArgumentException Si los datos base son inválidos
     */
    public ProductoAlimenticio(String codigo, String nombre, double precio, String fechaCaducidad) 
            throws InventarioException {
        super(codigo, nombre, precio);
        setFechaCaducidad(fechaCaducidad);
    }
    /**
     * @return La fecha de caducidad del producto alimenticio
     */
    public String getFechaCaducidad(){
        return fechaCaducidad;
    }
    /**
     * Establece la fecha de caducidad del producto alimenticio.
     * 
     * @param fechaCaducidad La nueva fecha de caducidad
     * @throws InventarioException Si la fecha de caducidad es una fecha pasada
     */
    public void setFechaCaducidad(String fechaCaducidad) throws InventarioException {
        if (fechaCaducidad != null && fechaCaducidad.compareTo("2024-06-01") < 0) {
            throw new InventarioException("El producto está caducado.");
        }
        this.fechaCaducidad = fechaCaducidad;
    }
    /**
     * @return Representación en String del producto alimenticio
     */
    public String toString() {
        return getDetailsBase() +" Fecha de Caducidad: "+fechaCaducidad;
    }

    
}