/**
 * Interfaz que define el contrato para cualquier sistema de pago.
 * 
 * 📌 IMPORTANTE:
 * - No contiene implementación (solo firmas de métodos)
 * - Define lo que TODAS las implementaciones deben cumplir
 */
public interface AdvancedPaymentService {

    /**
     * Procesa un pago.
     * 
     * @param amount Monto a pagar (debe ser positivo)
     * @param currency Moneda del pago (ej: USD, EUR)
     * @throws IllegalArgumentException si el monto es inválido
     */
    void pay(double amount, String currency);

    /**
     * Reembolsa un pago previamente realizado.
     * 
     * @param transactionId ID de la transacción original
     * @return true si el reembolso fue exitoso
     */
    boolean refund(String transactionId);

    /**
     * Valida si el método de pago está disponible.
     * 
     * @return true si se puede usar el proveedor
     */
    boolean isAvailable();

    /**
     * Devuelve el nombre del proveedor de pago.
     * 
     * @return nombre del proveedor
     */
    String getProviderName();

    /**
     * Método por defecto (Java 8+)
     * 
     * 📌 Las interfaces pueden tener implementación en métodos "default"
     */
    default void printReceipt(double amount) {
        System.out.println("Recibo generado por " + getProviderName() + " por $" + amount);
    }

    /**
     * Método estático dentro de la interfaz
     * 
     * 📌 No depende de instancias
     */
    static boolean validateAmount(double amount) {
        return amount > 0;
    }
}