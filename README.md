# Evaluación Parcial — Ingeniería Inversa y Reingeniería (`SistemaGestionContable`)

En este repositorio subí el proyecto Java que reconstruí tras aplicar ingeniería inversa con **JD-GUI** sobre `SistemaGestionContable.jar` y corregí mediante reingeniería para que pueda abrirse, compilarse y ejecutarse directamente desde **Apache NetBeans** (proyecto Maven compatible con Java 8+).

## Contenido que incluí en el repositorio

- `pom.xml` y `src/main/java/contable/`: Proyecto Java completo listo para abrir, compilar y ejecutar en **Apache NetBeans** (`File -> Open Project...`).
- `EvaluacionParcial.jar`: Archivo `.jar` compilado y corregido (`Main-Class: contable.Main`).
- `capturas/`: Las 11 capturas de pantalla que obtuve durante el desarrollo de la evaluación (JD-GUI, errores de la aplicación original y validación tras la corrección).

## Errores que identifiqué y corregí

- **Error 1 (`contable.Facturacion`, método `calcular(double subtotal, double descuento)`, línea 5):** Identifiqué que calculaba el IVA del 15 % sobre `subtotal` en lugar de la base imponible (`subtotal - descuento`). Para corregirlo, calculé primero `double base = subtotal - descuento;` y retorné `base + base * 0.15D;`.
- **Error 2 (`contable.Descuentos`, método `calcular(double precio, double porcentaje)`, línea 5):** Identifiqué que sumaba (`+`) el porcentaje de descuento al precio en lugar de restarlo (`-`). Lo corregí cambiando la expresión a `return precio - precio * porcentaje / 100.0D;`.
- **Error 3 (`contable.Nomina`, método `calcular(double sueldo, double aporte)`, línea 5):** Identifiqué que sumaba (`+`) el aporte personal al sueldo en vez de deducirlo. Lo corregí cambiando la expresión a `return sueldo - aporte;`.
- **Error 4 (`contable.Inventario`, método `calcular(double stock, double vendidos)`, línea 5):** Identifiqué que sumaba (`+`) las unidades vendidas al stock inicial en lugar de restarlas. Lo corregí cambiando la expresión a `return stock - vendidos;`.
- **Error 5 (`contable.Utilidades`, método `calcular(double ingresos, double gastos)`, línea 5):** Identifiqué que sumaba (`+`) los gastos a los ingresos en lugar de restarlos. Lo corregí cambiando la expresión a `return ingresos - gastos;`.

## Cómo abrir y ejecutar el proyecto en Apache NetBeans

1. Abrir **Apache NetBeans**.
2. Seleccionar **File -> Open Project...** y elegir la carpeta raíz de este repositorio (`evaluacionparcial`).
3. Ejecutar **Clean and Build (Shift+F11)** para compilar y empaquetar el proyecto.
4. Ejecutar **Run (F6)** para iniciar `contable.Main`.

## Ejecución directa del `.jar` corregido

```bash
java -jar EvaluacionParcial.jar
```
