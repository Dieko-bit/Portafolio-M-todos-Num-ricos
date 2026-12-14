package M_solucion_ecuaciones;

public class MetodoFalsaPosicion {

    public static double falsaPosicion(double a, double b, double tol, int maxIter) {
        // Validación inicial del cambio de signo (Teorema de Bolzano)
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
            double fa = FuncionMatematica.f(a);
            double fb = FuncionMatematica.f(b);

            // TODO 1: Fórmula de xr para Falsa Posicion
            xr = b - (fb * (a - b)) / (fa - fb);
            double fxr = FuncionMatematica.f(xr);

            double error = (i == 1) ? Math.abs(xr - a) : Math.abs(xr - xrAnterior);

            System.out.printf("%-5d | %-11.6f | %-11.6f | %-11.6f | %-13.6f | %-13.6f%n",
                    i, a, b, xr, fxr, error);

            // TODO 2: Condicion de paro por tolerancia en |f(xr)| o error aproximado
            if (Math.abs(fxr) < tol || (i > 1 && error < tol)) {
                System.out.println("---------------------------------------------------------------------------------");
                System.out.println("Convergencia alcanzada (Falsa Posición) en la iteración: " + i);
                return xr;
            }

            // Actualización de los extremos del intervalo
            if (fa * fxr < 0) {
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
