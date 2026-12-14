package interpolacion;

public class Main {

    public static void main(String[] args) {
        // Conjunto de nodos definido en el reporte
        double[] x = {1.0, 2.0, 4.0, 5.0};
        double[] y = {2.0, 3.0, 1.0, 4.0};
        double xEval = 3.0;

        // 1. Ejecución de Interpolación de Lagrange
        System.out.println("=== MÉTODO DE INTERPOLACIÓN DE LAGRANGE ===");
        double resLagrange = InterpolacionLagrange.interpolacionLagrange(x, y, xEval);
        System.out.printf("Resultado P(%.2f) por Lagrange = %.6f%n%n", xEval, resLagrange);

        // 2. Ejecución de Diferencias Divididas de Newton
        System.out.println("=== MÉTODO DE DIFERENCIAS DIVIDIDAS DE NEWTON ===");
        double resNewton = DiferenciasDivididasNewton.interpolacionNewton(x, y, xEval);
        System.out.printf("Resultado P(%.2f) por Newton   = %.6f%n", xEval, resNewton);
    }
}
