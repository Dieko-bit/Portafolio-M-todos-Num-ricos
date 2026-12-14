package M_solucion_ecuaciones;

public class FuncionMatematica {

    // Función original: f(x) = 4x^2 - 5x
    public static double f(double x) {
        return (4 * Math.pow(x, 2)) - (5 * x);
    }

    // Derivada analítica: f'(x) = 8x - 5
    public static double df(double x) {
        return (8 * x) - 5;
    }
}