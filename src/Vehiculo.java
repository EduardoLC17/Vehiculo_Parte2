

/**
 * Clase que representa un vehículo del concesionario.
 * Almacena la información técnica y comercial de cada vehículo.
 *
 * @author Eduardo
 * @version 1.0
 * @since 1.0
 */
public class Vehiculo {
    private String matricula;
    private String marca;
    private String modelo;
    private int anio;
    private double precio;
    private boolean disponible;

    /**
     * Constructor completo que crea un vehículo con todos sus datos.
     *
     * @param matricula Matrícula del vehículo.
     * @param marca Marca del vehículo.
     * @param modelo Modelo del vehículo.
     * @param anio Año de fabricación.
     * @param precio Precio de venta del vehículo.
     * @param disponible Indica si el vehículo está disponible para la venta.
     */
    public Vehiculo(String matricula, String marca, String modelo, int anio, double precio, boolean disponible) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
        this.disponible = disponible;
    }

    /**
     * Constructor reducido que crea un vehículo con los datos básicos.
     * Por defecto el vehículo se marca como disponible.
     *
     * @param matricula Matrícula del vehículo.
     * @param marca Marca del vehículo.
     * @param precio Precio de venta del vehículo.
     */
    public Vehiculo(String matricula, String marca, double precio) {
        this.matricula = matricula;
        this.marca = marca;
        this.precio = precio;
        this.disponible = true;
    }

    /**
     * Obtiene la matrícula del vehículo.
     *
     * @return La matrícula del vehículo.
     */
    public String getMatricula() {
        return matricula;
    }

    /**
     * Establece la matrícula del vehículo.
     *
     * @param matricula La nueva matrícula del vehículo.
     */
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    /**
     * Obtiene la marca del vehículo.
     *
     * @return La marca del vehículo.
     */
    public String getMarca() {
        return marca;
    }

    /**
     * Establece la marca del vehículo.
     *
     * @param marca La nueva marca del vehículo.
     */
    public void setMarca(String marca) {
        this.marca = marca;
    }

    /**
     * Obtiene el modelo del vehículo.
     *
     * @return El modelo del vehículo.
     */
    public String getModelo() {
        return modelo;
    }

    /**
     * Establece el modelo del vehículo.
     *
     * @param modelo El nuevo modelo del vehículo.
     */
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    /**
     * Obtiene el año de fabricación del vehículo.
     *
     * @return El año de fabricación.
     */
    public int getAnio() {
        return anio;
    }

    /**
     * Establece el año de fabricación del vehículo.
     *
     * @param anio El nuevo año de fabricación.
     */
    public void setAnio(int anio) {
        this.anio = anio;
    }

    /**
     * Obtiene el precio del vehículo.
     *
     * @return El precio de venta del vehículo.
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Establece el precio del vehículo.
     *
     * @param precio El nuevo precio de venta.
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     * Indica si el vehículo está disponible para la venta.
     *
     * @return true si está disponible, false en caso contrario.
     */
    public boolean isDisponible() {
        return disponible;
    }

    /**
     * Establece la disponibilidad del vehículo.
     *
     * @param disponible La nueva disponibilidad del vehículo.
     */
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    /**
     * Aplica un descuento al precio actual del vehículo.
     * El descuento se indica en porcentaje (por ejemplo, 10 para un 10%).
     *
     * @param porcentaje El porcentaje de descuento a aplicar.
     * @throws IllegalArgumentException Si el porcentaje es negativo o mayor que 100.
     */
    public void aplicarDescuento(double porcentaje) throws IllegalArgumentException {
        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("El porcentaje debe estar entre 0 y 100");
        }
        precio = precio - (precio * porcentaje / 100);
    }

    /**
     * Calcula la antigüedad del vehículo en años.
     *
     * @param anioActual El año actual para calcular la diferencia.
     * @return La antigüedad del vehículo en años.
     * @deprecated Este método será reemplazado en futuras versiones
     * por uno que obtenga el año actual automáticamente.
     * @see #getAnio()
     */
    @Deprecated
    public int calcularAntiguedad(int anioActual) {
        return anioActual - anio;
    }
}