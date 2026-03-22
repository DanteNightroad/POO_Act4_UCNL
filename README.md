SISTEMA DE GESTIÓN DE INVENTARIO (POO - POLIMORFISMO)

Descripción:
Este proyecto implementa un sistema de gestión de inventario utilizando Programación Orientada a Objetos en Java. El sistema permite administrar diferentes tipos de productos (Electrónicos, Alimentos y Ropa) aplicando conceptos clave como abstracción, herencia, polimorfismo e interfaces.

El sistema funciona como un mini punto de venta (POS) en consola, donde el usuario puede seleccionar productos, consultar información relevante y realizar compras con cálculo automático de precios y descuentos.

---

Conceptos aplicados:

1. Abstracción:
   Se utiliza una clase abstracta llamada "Producto" que define atributos y métodos comunes para todos los productos.

2. Herencia:
   Las clases "Electronico", "Alimento" y "Ropa" heredan de la clase base "Producto".

3. Polimorfismo:
   Se utiliza un ArrayList<Producto> para manejar diferentes tipos de productos de forma uniforme, ejecutando distintos comportamientos según el tipo real del objeto.

4. Interfaces:
   Se implementa la interfaz "Descontable" para los productos que pueden aplicar descuento, definiendo métodos como:

* aplicarDescuento()
* getPorcentajeDescuento()

---

Funcionalidades del sistema:

* Menú interactivo en consola
* Selección por tipo de producto
* Visualización de:

  * Precio final
  * Stock disponible
  * Porcentaje de descuento (si aplica)
* Selección de producto
* Ingreso de cantidad
* Validación de stock
* Cálculo de subtotal
* Cálculo de total con descuento
* Actualización de inventario después de la compra

---

Estructura del sistema:

Clases:

* Producto (abstracta)
* Electronico (hereda de Producto, implementa Descontable)
* Alimento (hereda de Producto)
* Ropa (hereda de Producto, implementa Descontable)

Interfaz:

* Descontable

Clase principal:

* Main (contiene la lógica del sistema y ejecución)

---

Ejemplo de ejecución:

===== SISTEMA POS =====

1. Electrónicos
2. Alimentos
3. Ropa
4. Salir

Selecciona una opción: 1

Productos disponibles:

1. Laptop Gamer RTX | Precio final: $29000.00 | Stock: 5 | Desc: 10%
2. iPhone 13 | Precio final: $20880.00 | Stock: 8 | Desc: 10%

Selecciona producto: 1
Cantidad: 2

Subtotal: $58000.00
Total con descuento (10%): $52200.00
Compra realizada con éxito.

---

Requisitos:

* Java JDK 8 o superior
* Consola o terminal (PowerShell, CMD, etc.)

---

Compilación y ejecución:

Compilar:
javac Main.java

Ejecutar:
java Main

Nota: En caso de incompatibilidad de versiones de Java, usar:
javac --release 8 Main.java

---

Conclusión:

Este proyecto demuestra la aplicación práctica de los principios de la Programación Orientada a Objetos en un sistema funcional. Se logra un diseño escalable, modular y reutilizable, donde el polimorfismo permite manejar múltiples tipos de productos de manera eficiente.

---
