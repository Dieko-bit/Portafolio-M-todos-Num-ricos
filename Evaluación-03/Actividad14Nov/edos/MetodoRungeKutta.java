package edos;

public class MetodoRungeKutta {

    // EDO Actividad 2: y' = f(x, y) = x + y
    public static double evaluarFuncion(double x, double y) {
        return x + y;
    }

    // Solución analítica exacta: y(x) = 2e^x - x - 1
    public static double solucionExacta(double x) {
        return 2.0 * Math.exp(x) - x - 1.0;
    }

    public static void resolver(double x0, double y0, double h, double xFinal) {
        int nPasos = (int) Math.round((xFinal - x0) / h);
        double x = x0;
        double y = y0;

        System.out.println("=========================================================================");
        System.out.printf("MÉTODO RUNGE-KUTTA 4 (RK4) | EDO: y' = x + y | h = %.2f | N = %d pasos%n", h, nPasos);
        System.out.println("=========================================================================");
        System.out.printf("%-5s | %-10s | %-14s | %-14s | %-14s%n",
                "n", "x_n", "y_n (RK4)", "y_exacta(x_n)", "Error Abs.");
        System.out.println("-------------------------------------------------------------------------");

        double yEx0 = solucionExacta(x);
        System.out.printf("%-5d | %-10.4f | %-14.8f | %-14.8f | %-14.8e%n",
                0, x, y, yEx0, Math.abs(yEx0 - y));

        for (int i = 1; i <= nPasos; i++) {
            double k1 = evaluarFuncion(x, y);
            double k2 = evaluarFuncion(x + (h / 2.0), y + (h / 2.0) * k1);
            double k3 = evaluarFuncion(x + (h / 2.0), y + (h / 2.0) * k2);
            double k4 = evaluarFuncion(x + h, y + h * k3);

            y = y + (h / 6.0) * (k1 + 2.0 * k2 + 2.0 * k3 + k4);
            x = x0 + i * h;

            double yExacta = solucionExacta(x);
            double errorAbs = Math.abs(yExacta - y);

            System.out.printf("%-5d | %-10.4f | %-14.8f | %-14.8f | %-14.8e%n",
                    i, x, y, yExacta, errorAbs);
        }
        System.out.println("=========================================================================\n");
    }
}