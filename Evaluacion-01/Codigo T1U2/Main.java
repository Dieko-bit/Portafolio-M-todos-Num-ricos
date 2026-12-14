package M_solucion_ecuaciones;

public class Main {

    // Método Principal: define valores iniciales y manda llamar al algoritmo
    public static void main(String[] args) {
        // Valores iniciales para Prueba 1 (Para Prueba 2 cambia b = 2.0)
        double a = 1.0;
        double b = 1.6;
        double tol = 1e-5;
        int maxIter = 100;

        double raiz = MetodoBiseccion.biseccion(a, b, tol, maxIter);

        if (!Double.isNaN(raiz)) {
            System.out.printf("Raíz aproximada: %.6f%n", raiz);
        }
    }
}
