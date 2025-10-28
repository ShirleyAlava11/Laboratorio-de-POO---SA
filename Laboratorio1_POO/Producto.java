public class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private static int contadorProductos = 0;
    
    /**
     * Constructor de la clase Producto.
     * 
     * @param codigo El código identificador del producto
     * @param nombre El nombre del producto
     * @param precio El precio del producto
     * @throws IllegalArgumentException Si el código, nombre o precio son inválidos
     */
    public Producto(String codigo, String nombre, double precio) {
        this.codigo=codigo;
        this.nombre=nombre;
        this.precio= precio;
        contadorProductos++;
    }
    
    /**
     * Obtiene el contador estatico de productos creados.
     * 
     * @return El numero total de productos instanciados
     */
    public static int getContadorProductos() {
        return contadorProductos;
    }
    
    // Getters
    /**
     * @return El codigo del producto
     */
    public String getCodigo() {
        return codigo;
    }
    
    /**
     * @return El nombre del producto
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     * @return El precio del producto
     */
    public double getPrecio() {
        return precio;
    }
    
    // Setters
    /**
     * Establece el codigo del producto.
     * 
     * @param codigo El nuevo codigo del producto
     * @throws IllegalArgumentException Si el código es nulo o vacio
     */
    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código es requerido.");
        }
        this.codigo = codigo;
    }
    
    /**
     * Establece el nombre del producto.
     * 
     * @param nombre El nuevo nombre del producto
     * @throws IllegalArgumentException Si el nombre es nulo o vacio
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es requerido.");
        }
        this.nombre = nombre;
    }
    
    /**
     * Establece el precio del producto.
     * 
     * @param precio El nuevo precio del producto
     * @throws IllegalArgumentException Si el precio es negativo
     */
    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.precio = precio;
    }
    
    /**
     * Metodo protegido que devuelve los detalles base del producto.
     * 
     * @return String con la información basica del producto
     */
    protected String getDetailsBase() {
        return "Nombre: "+ nombre+ "Codigo: "+ codigo +"Precio: $"+ precio;
    }
    
    /**
     * @return Representacion en String del producto
     */
    public String mostrarInfo() {
        return getDetailsBase();
    }
}