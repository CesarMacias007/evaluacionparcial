# Evaluación Parcial — Ingeniería Inversa y Reingeniería (`SistemaGestionContable`)

Proyecto Java reconstruido a partir de ingeniería inversa con **JD-GUI** y corregido mediante reingeniería para **Apache NetBeans** (proyecto Maven compatible con Java 8+).

## Contenido del Repositorio

- `pom.xml` y `src/main/java/contable/`: Proyecto Java completo listo para abrir, compilar y ejecutar desde **Apache NetBeans** (`File -> Open Project...`).
- `jar/EvaluacionParcial-1.0-SNAPSHOT.jar`: Archivo `.jar` compilado y corregido (`Main-Class: contable.Main`).
- `capturas/`: Las 11 capturas de pantalla obtenidas durante el desarrollo de la evaluación (JD-GUI, resultados erróneos de la aplicación original y resultados validados tras la corrección).

## Errores Identificados y Corregidos

| # | Clase | Método | Causa del Error | Corrección Realizada |
|---|-------|--------|-----------------|----------------------|
| 1 | `contable.Facturacion` | `calcular(double subtotal, double descuento)` | Calculaba el IVA del 15 % sobre `subtotal` en lugar de la base imponible (`subtotal - descuento`). | `double base = subtotal - descuento; return base + base * 0.15D;` |
| 2 | `contable.Descuentos` | `calcular(double precio, double porcentaje)` | Sumaba (`+`) el porcentaje al precio en vez de restarlo (`-`). | `return precio - precio * porcentaje / 100.0D;` |
| 3 | `contable.Nomina` | `calcular(double sueldo, double aporte)` | Sumaba (`+`) el aporte personal al sueldo en vez de restarlo (`-`). | `return sueldo - aporte;` |
| 4 | `contable.Inventario` | `calcular(double stock, double vendidos)` | Sumaba (`+`) las unidades vendidas al stock inicial en vez de restarlas (`-`). | `return stock - vendidos;` |
| 5 | `contable.Utilidades` | `calcular(double ingresos, double gastos)` | Sumaba (`+`) los gastos a los ingresos en vez de restarlos (`-`). | `return ingresos - gastos;` |

## Cómo Abrir y Ejecutar en Apache NetBeans

1. Abrir **Apache NetBeans**.
2. Ir a **File -> Open Project...** y seleccionar la carpeta raíz de este repositorio (`evaluacionparcial`).
3. Ejecutar **Clean and Build (Shift+F11)** para compilar y empaquetar.
4. Ejecutar **Run (F6)** para iniciar `contable.Main`.

## Ejecución Directa del `.jar` Corregido

```bash
java -jar jar/EvaluacionParcial-1.0-SNAPSHOT.jar
```
