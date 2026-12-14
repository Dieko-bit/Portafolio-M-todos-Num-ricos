package M_solucion_ecuaciones;

public class FuncionMatematica {

    // Módulo de la Función Matemática: recibe únicamente x y regresa f(x)
    public static double f(double x) {
        // --- PRUEBA 1: f(x) = 4x^2 - 5x ---
       // return (4 * Math.pow(x, 2)) - (5 * x);

        // --- PRUEBA 2: f(x) = x^3 - x - 2 ---
        // (Comenta la línea de arriba y descomenta esta para la segunda captura)
         return Math.pow(x, 3) - x - 2;
    }
}