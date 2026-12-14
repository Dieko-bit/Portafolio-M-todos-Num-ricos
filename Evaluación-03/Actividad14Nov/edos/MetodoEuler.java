package edos;

public class MetodoEuler {

    // EDO Actividad 1: y' = f(x, y) = x - y
    public static double evaluarFuncion(double x, double y) {
        return x - y;
    }

    // Solución analítica exacta: y(x) = x - 1 + 2e^(-x)
    public static double solucionExacta(double x) {
        return x - 1.0 + 2.0 * Math.exp(-x);
    }

    public static void resolver(double x0, double y0, double h, double xFinal) {
        int nPasos = (int) Math.round((xFinal - x0) / h);
        double x = x0;
        double y = y0;

        System.out.println("=========================================================================");
        System.out.printf("MÉTODO DE EULER | EDO: y' = x - y | h = %.2f | N = %d pasos%n", h, nPasos);
        System.out.println("=========================================================================");
        System.out.printf("%-5s | %-10s | %-14s | %-14s | %-14s%n",
                "n", "x_n", "y_n (Euler)", "y_exacta(x_n)", "Error Abs.");
        System.out.println("-------------------------------------------------------------------------");

        double yEx0 = solucionExacta(x);
        System.out.printf("%-5d | %-10.4f | %-14.6f | %-14.6f | %-14.6f%n",
                0, x, y, yEx0, Math.abs(yEx0 - y));

        for (int i = 1; i <= nPasos; i++) {
            double pendiente = evaluarFuncion(x, y);
            y = y + h * pendiente;
            x = x0 + i * h;

            double yExacta = solucionExacta(x);
            double errorAbs = Math.abs(yExacta - y);

            System.out.printf("%-5d | %-10.4f | %-14.6f | %-14.6f | %-14.6f%n",
                    i, x, y, yExacta, errorAbs);
        }
        System.out.println("=========================================================================\n");
    }
}