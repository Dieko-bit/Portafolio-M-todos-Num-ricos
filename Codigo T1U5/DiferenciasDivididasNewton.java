package interpolacion;

public class DiferenciasDivididasNewton {

    private static void validarDatos(double[] x, double[] y) {
        if (x == null || y == null || x.length == 0 || y.length == 0) {
            throw new IllegalArgumentException("Los arreglos no pueden ser nulos ni estar vacios.");
        }
        if (x.length != y.length) {
            throw new IllegalArgumentException("Los arreglos x y y deben tener el mismo tamano.");
        }
        for (int i = 0; i < x.length; i++) {
            for (int j = i + 1; j < x.length; j++) {
                if (x[i] == x[j]) {
                    throw new IllegalArgumentException("Nodos de x repetidos: " + x[i]);
                }
            }
        }
    }

    public static double interpolacionNewton(double[] x, double[] y, double xEval) {
        validarDatos(x, y);
        int n = x.length;
        double[][] tabla = new double[n][n];

        // Columna 0: valores iniciales de y
        for (int i = 0; i < n; i++) {
            tabla[i][0] = y[i];
        }

        // Cálculo de las diferencias divididas por orden
        for (int j = 1; j < n; j++) {
            for (int i = 0; i < n - j; i++) {
                tabla[i][j] = (tabla[i + 1][j - 1] - tabla[i][j - 1]) / (x[i + j] - x[i]);
            }
        }

        // Impresión de la matriz de diferencias divididas
        imprimirMatriz(x, tabla);

        // Evaluación del polinomio P(xEval) usando los coeficientes tabla[0][j]
        double resultado = tabla[0][0];
        double producto = 1.0;

        for (int j = 1; j < n; j++) {
            producto *= (xEval - x[j - 1]);
            resultado += tabla[0][j] * producto;
        }

        return resultado;
    }

    private static void imprimirMatriz(double[] x, double[][] tabla) {
        int n = x.length;
        System.out.println("---------------------------------------------------------------------------------");
        System.out.printf("%-10s | %-12s", "x_i", "f[x_i]");
        for (int j = 1; j < n; j++) {
            System.out.printf(" | Orden %-6d", j);
        }
        System.out.println("\n---------------------------------------------------------------------------------");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-10.4f", x[i]);
            for (int j = 0; j < n - i; j++) {
                System.out.printf(" | %-12.6f", tabla[i][j]);
            }
            System.out.println();
        }
        System.out.println("---------------------------------------------------------------------------------");
    }
}