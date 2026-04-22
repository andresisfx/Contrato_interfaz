import java.util.ArrayList;

/**
 * Clase Dueno - Representa al dueño de mascotas
 * Un dueño tiene un nombre y una lista de mascotas que ha comprado
 */
public class Dueno {

    // ========================
    // PROPIEDADES
    // ========================

    private String nombre;
    private String telefono;

    // Lista de mascotas que el dueño ha comprado
    private ArrayList<Animal> misMascotas;

    // ========================
    // CONSTRUCTOR
    // ========================

    public Dueno(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.misMascotas = new ArrayList<>();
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

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public ArrayList<Animal> getMisMascotas() {
        return misMascotas;
    }

    // ========================
    // MÉTODOS
    // ========================

    /**
     * Agrega una mascota a la lista del dueño (se llama al comprar).
     */
    public void agregarMascota(Animal mascota) {
        misMascotas.add(mascota);
    }

    /**
     * Retorna cuántas mascotas tiene el dueño.
     */
    public int cuantasMascotasTengo() {
        return misMascotas.size();
    }

    /**
     * Muestra la información del dueño y sus mascotas.
     */
    public void mostrarInfo() {
        System.out.println("\n👤 === INFORMACIÓN DEL DUEÑO ===");
        System.out.println("Nombre:   " + nombre);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Mascotas: " + cuantasMascotasTengo());

        for (Animal mascota : misMascotas) {
            System.out.println("  → " + mascota.getNombre() + " (" + mascota.getEspecie() + ") - $" + mascota.getPrecio());
        }
        System.out.println("================================");
    }
}
