# Simulación de Circuito RLC Serie mediante RK4 Vectorial en Java

Implementación en Java del método de **Runge-Kutta de 4to Orden (RK4) Vectorial** para resolver el sistema de EDOs de primer orden equivalente a la respuesta libre de un circuito RLC serie ($L = 1\text{ H}$, $R = 0.4\,\Omega$, $C = 1\text{ F}$), contrastando la carga numérica contra la solución analítica exacta.  
Práctica correspondiente a la asignatura **SCC-1017 Métodos Numéricos** (Instituto Tecnológico Superior de Xalapa).

## Requisitos
* **Java:** JDK 17 o superior
* **IDE:** IntelliJ IDEA (o compilación directa por terminal con `javac`)

## Estructura del proyecto
* `circuito_rlc/RK4CircuitoRLC.java` — Definición del sistema de estado $\vec{Y}' = \vec{F}(t, \vec{Y})$, integrador RK4 vectorial, cálculo de $q_{\text{exacta}}(t)$ y experimentos con $h \in \{0.2, 0.1, 0.05\}$.

## Clonación, compilación y ejecución desde terminal

```bash
git clone <URL-de-tu-repositorio>
cd <nombre-del-repositorio>
javac circuito_rlc/RK4CircuitoRLC.java
java circuito_rlc.RK4CircuitoRLC
