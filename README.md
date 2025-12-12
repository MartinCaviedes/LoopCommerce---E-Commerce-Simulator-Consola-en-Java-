# LoopCommerce - E-Commerce Simulator (Consola en Java)

## Descripción breve del desafío
**LoopCommerce** es una aplicación de consola en **Java** que simula operaciones básicas de un mini e-commerce.
El programa permite **ingresar productos**, agregarlos al carrito, ver el subtotal y simular un checkout en pasos.

El objetivo es practicar:
- Entrada por consola con **Scanner**
- Control de flujo con variables, operadores y `if/else`
- Uso de loops (`do-while`, `while`, `for`, `foreach`)

---

## Tecnologías usadas
- Java 21
- Scanner
- Loops (for, foreach, while, do-while)

---

## Cómo ejecutar el proyecto

### Compilar y ejecutar por terminal
```bash
javac LoopCommerce.java
java LoopCommerce
```

### Ejecutar desde IntelliJ IDEA

1. Abrir el proyecto en IntelliJ IDEA.

1. Abrir `LoopCommerce.java.`

1. Ejecutar con Run (▶️).

---

## Funcionalidades del programa (menú)
### 1) Ver productos disponibles

Muestra los productos ingresados hasta el momento junto a su precio.

Se recorre el listado para imprimir cada producto con su valor

### 2) Agregar productos al carrito

Permite ingresar productos y precios desde consola.

Usa un `while` para seguir agregando hasta que el usuario ingrese 0.

Cada producto suma su precio al subtotal acumulado.

### 3) Ver subtotal actual

Muestra el total acumulado del carrito.

### 4) Realizar checkout

Simula el proceso de compra en 4 pasos fijos usando un `for`:

1. Validación de stock
1. Confirmación de datos
1. Procesamiento de pago
1. Generación de envío

Al final se muestra el total a pagar y un mensaje de confirmación.

Si no hay productos en el carrito, se informa que no se puede completar la compra.

### 5) Salir del sistema

Termina la ejecución del programa.

El menú principal se repite con un `do-while` hasta que el usuario elige salir.

---

## Requerimientos técnicos aplicados

`do-while`: menú principal

`while`: ingreso/agregado de productos hasta ingresar 0

`for`: pasos del checkout recorridos para mostrar productos

`Scanner`: lectura de opciones del menú y datos del usuario

`Variables y operadores`: subtotal acumulado, aritmética y control de flujo con `if/else`

---
## Versiones del código y commits

Este repositorio contiene dos etapas del desarrollo:

1. Versión básica (actividad principal)

   - Implementación directa dentro de main, enfocada en practicar loops, Scanner y control de flujo.

1. Versión refactorizada (solicitada posteriormente)

   - El código se reorganiza en métodos para mejorar la legibilidad y el orden del programa,
   manteniendo la misma lógica y objetivos de aprendizaje.

---
## Aprendizajes del equipo

En esta actividad reforzamos el uso de loops en un contexto realista (menú, carrito y checkout),
el manejo de entrada por consola con `Scanner` y el uso de acumuladores para calcular el subtotal.
Además, practicamos trabajo con Git/GitHub documentando el proyecto con README, `.gitignore`
y subiendo mejoras por commits.