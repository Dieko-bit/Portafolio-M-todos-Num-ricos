package edos;

public class Main {

    public static void main(String[] args) {
        double x0 = 0.0;
        double y0 = 1.0;
        double xFinal = 0.3;

        // Actividad 1: Método de Euler variando h (0.1, 0.05 y 0.01)
        MetodoEuler.resolver(x0, y0, 0.1, xFinal);
        MetodoEuler.resolver(x0, y0, 0.05, xFinal);
        MetodoEuler.resolver(x0, y0, 0.01, xFinal);

        // Actividad 2: Método de Runge-Kutta de 4to Orden (RK4) con h = 0.1
        MetodoRungeKutta.resolver(x0, y0, 0.1, xFinal);
    }
}