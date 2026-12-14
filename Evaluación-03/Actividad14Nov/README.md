# Resolución Numérica de EDOs en Java (Euler y Runge-Kutta 4)

Implementación modular en Java de los métodos de **Euler ($O(h)$)** y **Runge-Kutta de 4to Orden ($O(h^4)$)** para problemas de valor inicial de Ecuaciones Diferenciales Ordinarias (EDOs), incluyendo comparación contra soluciones analíticas exactas y cálculo de error absoluto.  
Práctica correspondiente a la asignatura **SCC-1017 Métodos Numéricos** (Instituto Tecnológico Superior de Xalapa).

## Requisitos
* **Java:** JDK 17 o superior
* **IDE:** IntelliJ IDEA (o compilación directa por terminal con `javac`)

## Estructura del paquete
* `edos/MetodoEuler.java` — Resuelve $y' = x - y, y(0) = 1$ variando el tamaño de paso $h \in \{0.1, 0.05, 0.01\}$.
* `edos/MetodoRungeKutta.java` — Resuelve $y' = x + y, y(0) = 1$ mediante RK4 con $h = 0.1$.
* `edos/Main.java` — Orquestador de las pruebas numéricas y despliegue de tablas en consola.

## Clonación, compilación y ejecución desde terminal

```bash
git clone <URL-de-tu-repositorio>
cd <nombre-del-repositorio>
javac edos/*.java
java edos.Main
