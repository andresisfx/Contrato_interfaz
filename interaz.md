# 🧠 Interfaces en Java como Contrato

En Java, una **interfaz** es un mecanismo que permite definir un **contrato** que otras clases deben cumplir.

> 📌 Una interfaz define **qué se debe hacer**, pero no **cómo se hace**.

---

# 🎯 Idea clave

Una interfaz establece un conjunto de métodos que cualquier clase que la implemente está obligada a definir.

👉 Es como un acuerdo:
- "Si implementas esta interfaz, debes cumplir estas reglas"

---

# 🔧 Ejemplo básico

## 1. Definición de la interfaz

```java
public interface PaymentService {
    void pay(double amount);
    String getProviderName();
}