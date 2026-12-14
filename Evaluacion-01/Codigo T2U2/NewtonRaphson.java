package M_solucion_ecuaciones;

public class NewtonRaphson {

    public static double newtonRaphson(double x0, double tol, int maxIter) {
        double x = x0;

        System.out.println("---------------------------------------------------------------------------------");
        System.out.printf("%-5s | %-12s | %-13s | %-13s | %-12s | %-13s%n",
                "Iter", "xi", "f(xi)", "f'(xi)", "xi+1", "Error Abs.");
        System.out.println("---------------------------------------------------------------------------------");

        for (int i = 1; i <= maxIter; i++) {
            double fx = FuncionMatematica.f(x);
            double dfx = FuncionMatematica.df(x);

            // Protección contra división por cero o pendiente horizontal
            if (Math.abs(dfx) < 1e-12) {
                System.out.println("Derivada cercana a cero. El método falla.");
                return Double.NaN;
            }

            // TODO 1: Fórmula para calcular la nueva aproximación (xNuevo)
            double xNuevo = x - (fx / dfx);
            double error = Math.abs(xNuevo - x);

            System.out.printf("%-5d | %-12.6f | %-13.6f | %-13.6f | %-12.6f | %-13.6f%n",
                    i, x, fx, dfx, xNuevo, error);

            // TODO 2: Condición de paro por diferencia entre iteraciones o |f(xNuevo)|
            if (error < tol || Math.abs(FuncionMatematica.f(xNuevo)) < tol) {
                System.out.println("---------------------------------------------------------------------------------");
                System.out.println("Convergencia alcanzada (Newton-Raphson) en la iteración: " + i);
                return xNuevo;
            }

            x = xNuevo;
        }

        System.out.println("---------------------------------------------------------------------------------");
        return x;
    }
}
