# Regresión Lineal Simple y Correlación de Pearson en Java

Implementación en Java del método de **Mínimos Cuadrados** para ajuste de regresión lineal simple, incluyendo el cálculo del **coeficiente de correlación de Pearson ($r$)** y el **coeficiente de determinación ($r^2$)**.  
Práctica correspondiente a la **Unidad 5** de la asignatura **SCC-1017 Métodos Numéricos** (Instituto Tecnológico Superior de Xalapa).

## Requisitos
* **Java:** JDK 17 o superior
* **IDE:** IntelliJ IDEA (o compilación directa por terminal con `javac`)

## Estructura del paquete
* `Ajuste_de_Funciones/RegresionLineal.java` — Cálculo de sumatorias, $\beta_0$, $\beta_1$, $r$, $r^2$ y función `predecir()`.
* `Ajuste_de_Funciones/Main.java` — Datos de prueba y ejecución en consola.

## Cómo clonar, compilar y ejecutar

### Opción 1: Desde IntelliJ IDEA
1. Clona el repositorio (`git clone <URL-de-tu-repositorio>`).
2. Abre la carpeta en **IntelliJ IDEA**.
3. Ejecuta `Ajuste_de_Funciones.Main` (`Shift + F10`).

### Opción 2: Desde terminal
```bash
git clone <URL-de-tu-repositorio>
cd <nombre-del-repositorio>
javac Ajuste_de_Funciones/*.java
java Ajuste_de_Funciones.Main
