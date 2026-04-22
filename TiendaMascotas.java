import java.util.ArrayList;

/**
 * Clase TiendaMascotas - Lógica de una tienda de mascotas
 * Capacidades:
 *   1. Decir cuántas mascotas hay en la tienda
 *   2. Vender mascotas a un Dueño y calcular el precio total
 */
public class TiendaMascotas {

    // ========================
    // PROPIEDADES
    // ========================

    // Lista que almacena todas las mascotas disponibles en la tienda
    private ArrayList<Animal> mascotas;

    // ========================
    // CONSTRUCTOR
    // ========================

    public TiendaMascotas() {
        this.mascotas = new ArrayList<>();
    }

    // ========================
    // MÉTODOS
    // ========================

    /**
     * Agrega una mascota a la tienda.
     */
    public void agregarMascota(Animal animal) {
        mascotas.add(animal);
        System.out.println("✔ Se agregó a la tienda: " + animal.getNombre() + " (" + animal.getEspecie() + ")");
    }

    /**
     * CAPACIDAD 1: Dice cuántas mascotas hay disponibles en la tienda.
     */
    public int cuantasMascotas() {
        return mascotas.size();
    }

    /**
     * Retorna la lista de mascotas disponibles (útil para el Veterinario).
     */
    public ArrayList<Animal> getMascotas() {
        return mascotas;
    }

    /**
     * Muestra todas las mascotas disponibles en la tienda.
     */
    public void mostrarMascotas() {
        System.out.println("\n🐾 === MASCOTAS DISPONIBLES === 🐾");
        for (Animal mascota : mascotas) {
            mascota.mostrarInfo();
        }
        System.out.println("Total de mascotas: " + cuantasMascotas());
    }

    /**
     * CAPACIDAD 2: Vende mascotas a un Dueño.
     * Recibe el Dueño y los NOMBRES de las mascotas que quiere comprar.
     * Las mascotas vendidas se asignan al Dueño y se quitan de la tienda.
     * Retorna el precio total de la compra.
     */
    public double venderMascotas(Dueno dueno, ArrayList<String> nombresSeleccionados) {
        double total = 0;

        // Lista temporal para las mascotas que se van a vender
        ArrayList<Animal> vendidas = new ArrayList<>();

        // Buscar y asignar cada mascota seleccionada al dueño
        for (String nombre : nombresSeleccionados) {
            for (Animal mascota : mascotas) {
                if (mascota.getNombre().equalsIgnoreCase(nombre)) {
                    // Asignar la mascota al dueño
                    dueno.agregarMascota(mascota);
                    vendidas.add(mascota);
                    total += mascota.getPrecio();
                    System.out.println("  🛒 " + mascota.getNombre() + " → vendida a " + dueno.getNombre() + " - $" + mascota.getPrecio());
                }
            }
        }

        // Quitar las mascotas vendidas de la tienda
        mascotas.removeAll(vendidas);

        return total;
    }

    // ========================
    // MÉTODO MAIN (para probar)
    // ========================
    public static void main(String[] args) {

        // 1. Crear la tienda
        TiendaMascotas tienda = new TiendaMascotas();

        // 2. Crear mascotas (nombre, especie, edad, peso, precio)
        Animal perro  = new Animal("Max",     "Perro",   2, 10.0, 250000);
        Animal gato   = new Animal("Michi",   "Gato",    1,  4.5, 150000);
        Animal conejo = new Animal("Bugs",    "Conejo",  1,  2.0,  80000);
        Animal loro   = new Animal("Polly",   "Loro",    3,  0.5, 200000);

        // 3. Agregar mascotas a la tienda
        tienda.agregarMascota(perro);
        tienda.agregarMascota(gato);
        tienda.agregarMascota(conejo);
        tienda.agregarMascota(loro);

        // 4. Ver mascotas disponibles
        tienda.mostrarMascotas();

        // 5. Crear un dueño
        Dueno carlos = new Dueno("Carlos Pérez", "3001234567");

        // 6. El dueño compra "Max" y "Bugs"
        System.out.println("\n🛒 " + carlos.getNombre() + " quiere comprar: Max y Bugs");
        ArrayList<String> carrito = new ArrayList<>();
        carrito.add("Max");
        carrito.add("Bugs");

        double precioTotal = tienda.venderMascotas(carlos, carrito);
        System.out.println("\n💰 PRECIO TOTAL: $" + precioTotal);

        // 7. Ver las mascotas del dueño
        carlos.mostrarInfo();

        // 8. Ver las mascotas que quedan en la tienda
        System.out.println("\n📊 Mascotas restantes en la tienda: " + tienda.cuantasMascotas());
        tienda.mostrarMascotas();
    }
}
