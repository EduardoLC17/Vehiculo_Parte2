public class main {
    /**
     * Clase principal que demuestra el uso de la clase Vehiculo.
     *
     * @author Eduardo
     * @version 1.0
     * @since 1.0
     * @see Vehiculo
     */
    public static void main(String[] args) {
        Vehiculo coche1 = new Vehiculo("1234ABC", "Toyota", "Corolla", 2020, 18500.0, true);
        Vehiculo coche2 = new Vehiculo("5678DEF", "Ford", 12000.0);

        System.out.println("=== Vehículo 1 ===");
        System.out.println("Matrícula: " + coche1.getMatricula());
        System.out.println("Marca: " + coche1.getMarca());
        System.out.println("Modelo: " + coche1.getModelo());
        System.out.println("Año: " + coche1.getAnio());
        System.out.println("Precio: " + coche1.getPrecio() + " €");
        System.out.println("Disponible: " + coche1.isDisponible());

        System.out.println("\n=== Vehículo 2 ===");
        System.out.println("Matrícula: " + coche2.getMatricula());
        System.out.println("Marca: " + coche2.getMarca());
        System.out.println("Precio: " + coche2.getPrecio() + " €");
        System.out.println("Disponible: " + coche2.isDisponible());

        System.out.println("\n=== Aplicando descuento del 15% al Vehículo 1 ===");
        coche1.aplicarDescuento(15);
        System.out.println("Nuevo precio: " + coche1.getPrecio() + " €");

        System.out.println("\n=== Calculando antigüedad del Vehículo 1 ===");
        System.out.println("Antigüedad: " + coche1.calcularAntiguedad(2026) + " años");
    }
}
