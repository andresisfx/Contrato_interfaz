/**
 * Clase Animal - Ejemplo básico de POO en Java
 * Demuestra: propiedades, constructor y métodos
 */
public class Animal {

    // ========================
    // PROPIEDADES (atributos)
    // ========================
    private String nombre;
    private String especie;
    private int edad;
    private double peso;
    private double precio;

    // ========================
    //* */ CONSTRUCTOR
    // ========================

    /**
     * Constructor que inicializa todas las propiedades del animal.
     * @param nombre  Nombre del animal
     * @param especie Especie (ej: "Perro", "Gato")
     * @param edad    Edad en años
     * @param peso    Peso en kilogramos
     * @param precio  Precio del animal en la tienda
     */
    public Animal(String nombre, String especie, int edad, double peso, double precio) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.peso = peso;
        this.precio = precio;
    }

    // ========================
    // MÉTODOS (Getters y Setters)
    // ========================

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // ========================
    // MÉTODOS de comportamiento
    // ========================

    /**
     * Simula que el animal emite un sonido.
     */
    public void hacerSonido() {
        System.out.println(nombre + " está haciendo un sonido.");
    }

    /**
     * Simula que el animal come y aumenta de peso.
     * @param cantidad Cantidad de comida en kg
     */
    public void comer(double cantidad) {
        this.peso += cantidad;
        System.out.println(nombre + " comió " + cantidad + " kg. Peso actual: " + peso + " kg.");
    }

    /**
     * Muestra la información completa del animal.
     */
    public void mostrarInfo() {
        System.out.println("=== Información del Animal ===");
        System.out.println("Nombre:  " + nombre);
        System.out.println("Especie: " + especie);
        System.out.println("Edad:    " + edad + " años");
        System.out.println("Peso:    " + peso + " kg");
        System.out.println("Precio:  $" + precio);
        System.out.println("==============================");
    }

    // ========================
    // MÉTODO MAIN (para probar)
    // ========================
    public static void main(String[] args) {
        // Crear un objeto Animal usando el constructor
        Animal miAnimal = new Animal("Max", "Perro", 3, 15.5, 250000);

        // Usar métodos
        miAnimal.mostrarInfo();
        miAnimal.hacerSonido();
        miAnimal.comer(0.5);

        // Usar setter para modificar una propiedad
        miAnimal.setEdad(4);
        System.out.println("\nDespués de actualizar la edad:");
        miAnimal.mostrarInfo();
    }
}
