package M_solucion_ecuaciones;

public class MetodoBiseccion {

    // Modulo del Metodo de Bisección: recibe [a, b], tolerancia y límite de iteraciones
    public static double biseccion(double a, double b, double tol, int maxIter) {
        // Validación del cambio de signo inicial (Teorema de Bolzano)
        if (FuncionMatematica.f(a) * FuncionMatematica.f(b) >= 0) {
            System.out.println("El método no se puede aplicar en el intervalo dado.");
            return Double.NaN;
        }

        System.out.println("---------------------------------------------------------------------------------");
        System.out.printf("%-5s | %-11s | %-11s | %-11s | %-13s | %-13s%n",
                "Iter", "a", "b", "xr", "f(xr)", "Error Abs.");
        System.out.println("---------------------------------------------------------------------------------");

        double xr = a;
        double xrAnterior = a;

        for (int i = 1; i <= maxIter; i++) {
            xr = (a + b) / 2.0;
            double fxr = FuncionMatematica.f(xr);
            double error = (i == 1) ? Math.abs(b - a) / 2.0 : Math.abs(xr - xrAnterior);

            System.out.printf("%-5d | %-11.6f | %-11.6f | %-11.6f | %-13.6f | %-13.6f%n",
                    i, a, b, xr, fxr, error);

            if (Math.abs(fxr) < tol || (b - a) / 2.0 < tol) {
                System.out.println("---------------------------------------------------------------------------------");
                return xr;
            }

            if (FuncionMatematica.f(a) * fxr < 0) {
                b = xr;
            } else {
                a = xr;
            }
            xrAnterior = xr;
        }

        System.out.println("---------------------------------------------------------------------------------");
        return xr;
    }
}