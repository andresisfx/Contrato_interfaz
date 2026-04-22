import java.util.ArrayList;

/**
 * Clase Veterinario - Lógica para calcular el costo de atención veterinaria
 * Depende de TiendaMascotas: usa cuantasMascotas() y venderMascotas() para
 * calcular el precio total de las mascotas y el costo de atención (10%)
 */
public class Veterinario {

    // ========================
    // PROPIEDADES
    // ========================

    private String nombre;
    private String especialidad;

    // ========================
    // CONSTRUCTOR
    // ========================

    public Veterinario(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    // ========================
    // GETTERS Y SETTERS
    // ========================

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    // ========================
    // MÉTODOS
    // ========================

    /**
     * Calcula el precio total vendiendo mascotas de la tienda al dueño.
     * Usa cuantasMascotas() para verificar disponibilidad en la tienda
     * y venderMascotas() para realizar la venta y obtener el total.
     *
     * @param tienda   La tienda de mascotas de donde se compran
     * @param dueno    El dueño que compra las mascotas
     * @param nombres  Los nombres de las mascotas que quiere comprar
     * @return El precio total de las mascotas vendidas
     */
    public double calcularPrecioTotalMascotas(TiendaMascotas tienda, Dueno dueno, ArrayList<String> nombres) {
        // Usar cuantasMascotas() para verificar que la tienda tiene mascotas disponibles
        int disponibles = tienda.cuantasMascotas();
        if (disponibles == 0) {
            System.out.println("⚠ No hay mascotas disponibles en la tienda.");
            return 0;
        }
        System.out.println("🏪 Mascotas disponibles en la tienda: " + disponibles);

        // Usar venderMascotas() para realizar la venta y obtener el precio total
        double totalCompra = tienda.venderMascotas(dueno, nombres);

        System.out.println("🏪 Mascotas restantes en la tienda: " + tienda.cuantasMascotas());
        return totalCompra;
    }

    /**
     * Calcula el costo de atención veterinaria para un dueño.
     * El costo es el 10% del precio total de la compra en la tienda.
     * Depende de calcularPrecioTotalMascotas que usa los métodos de TiendaMascotas.
     *
     * @param tienda   La tienda de mascotas
     * @param dueno    El dueño que compra las mascotas
     * @param nombres  Los nombres de las mascotas a comprar
     * @return El costo de atención veterinaria (10% del total)
     */
    public double calcularCostoAtencion(TiendaMascotas tienda, Dueno dueno, ArrayList<String> nombres) {
        double precioTotal = calcularPrecioTotalMascotas(tienda, dueno, nombres);
        double costoAtencion = precioTotal * 0.10; // 10% del precio total de la compra
        return costoAtencion;
    }

    /**
     * Muestra el resumen completo de la atención para un dueño.
     * Usa los métodos de TiendaMascotas para realizar la venta y calcular costos.
     *
     * @param tienda   La tienda de mascotas
     * @param dueno    El dueño que compra las mascotas
     * @param nombres  Los nombres de las mascotas a comprar
     */
    public void mostrarResumen(TiendaMascotas tienda, Dueno dueno, ArrayList<String> nombres) {
        System.out.println("\n🏥 === RESUMEN DE ATENCIÓN VETERINARIA ===");
        System.out.println("Veterinario:    " + nombre);
        System.out.println("Especialidad:   " + especialidad);
        System.out.println("Dueño:          " + dueno.getNombre());

        // Calcular el precio total usando los métodos de la tienda (cuantasMascotas + venderMascotas)
        double precioTotal = calcularPrecioTotalMascotas(tienda, dueno, nombres);
        double costoAtencion = precioTotal * 0.10; // 10%

        // Mostrar las mascotas que ahora tiene el dueño después de la compra
        System.out.println("Mascotas a atender: " + dueno.cuantasMascotasTengo());
        System.out.println("\nDetalle de mascotas:");
        for (Animal mascota : dueno.getMisMascotas()) {
            System.out.println("  → " + mascota.getNombre()
                + " (" + mascota.getEspecie() + ")"
                + " - Precio: $" + mascota.getPrecio());
        }

        System.out.println("\n💲 Precio total de mascotas: $" + precioTotal);
        System.out.println("📋 Costo de atención (10%):  $" + costoAtencion);
        System.out.println("==========================================");
    }

    // ========================
    // MÉTODO MAIN (para probar)
    // ========================
    public static void main(String[] args) {

        // =============================
        // PASO 1: Crear la tienda y agregar mascotas
        // =============================
        TiendaMascotas tienda = new TiendaMascotas();

        Animal perro  = new Animal("Max",   "Perro",  2, 10.0, 250000);
        Animal gato   = new Animal("Michi", "Gato",   1,  4.5, 150000);
        Animal conejo = new Animal("Bugs",  "Conejo", 1,  2.0,  80000);

        tienda.agregarMascota(perro);
        tienda.agregarMascota(gato);
        tienda.agregarMascota(conejo);

        // =============================
        // PASO 2: Crear el dueño y definir lo que quiere comprar
        // =============================
        Dueno carlos = new Dueno("Carlos Pérez", "3001234567");

        ArrayList<String> carrito = new ArrayList<>();
        carrito.add("Max");
        carrito.add("Bugs");

        // =============================
        // PASO 3: El veterinario orquesta la compra y calcula el costo
        // Usa cuantasMascotas() y venderMascotas() de la tienda
        // =============================
        Veterinario vet = new Veterinario("Dr. Rodríguez", "Medicina General");

        // El veterinario usa los métodos de la tienda para calcular todo
        vet.mostrarResumen(tienda, carlos, carrito);

        // Resultado esperado:
        // Mascotas disponibles: 3
        // Venta: Max ($250000) + Bugs ($80000) = $330000
        // Mascotas restantes: 1
        // Costo atención (10%): $33000
    }
}
