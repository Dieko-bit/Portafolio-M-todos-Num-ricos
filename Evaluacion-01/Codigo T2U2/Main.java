package M_solucion_ecuaciones;

public class Main {

    public static void main(String[] args) {
        double tol = 1e-5;
        int maxIter = 100;

        // 1. Ejecución de Falsa Posición en [1.0, 1.6]
        System.out.println("=== MÉTODO DE FALSA POSICIÓN | f(x) = 4x^2 - 5x | Intervalo [1.0, 1.6] ===");
        double raizFP = MetodoFalsaPosicion.falsaPosicion(1.0, 1.6, tol, maxIter);
        if (!Double.isNaN(raizFP)) {
            System.out.printf("Raíz aproximada (Falsa Posición): %.6f%n%n", raizFP);
        }

        // 2. Ejecución de Newton-Raphson con x0 = 1.0
        System.out.println("=== MÉTODO DE NEWTON-RAPHSON | f(x) = 4x^2 - 5x | x0 = 1.0 ===");
        double raizNR = NewtonRaphson.newtonRaphson(1.0, tol, maxIter);
        if (!Double.isNaN(raizNR)) {
            System.out.printf("Raíz aproximada (Newton-Raphson): %.6f%n", raizNR);
        }
    }
}