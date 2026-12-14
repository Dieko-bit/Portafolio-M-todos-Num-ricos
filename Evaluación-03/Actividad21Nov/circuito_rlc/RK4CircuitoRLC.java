package circuito_rlc;

public class RK4CircuitoRLC {

    // Vector de derivadas F(t, Y) donde Y[0] = y1 (carga) e Y[1] = y2 (corriente)
    public static double[] evaluarSistema(double t, double[] Y) {
        double y1 = Y[0];
        double y2 = Y[1];

        // TODO 1: Expresiones para dy1/dt y dy2/dt según el sistema equivalente
        double dy1 = y2;
        double dy2 = -y1 - 0.4 * y2;

        return new double[]{dy1, dy2};
    }

    // Suma vectorial escalada: res[i] = A[i] + factor * B[i]
    public static double[] sumaEscalada(double[] A, double factor, double[] B) {
        int n = A.length;
        double[] res = new double[n];
        for (int i = 0; i < n; i++) {
            res[i] = A[i] + factor * B[i];
        }
        return res;
    }

    // Solución analítica exacta para la carga q(t) con wd = sqrt(0.96)
    public static double solucionExacta(double t) {
        double wd = Math.sqrt(0.96);
        return Math.exp(-0.2 * t) * (Math.cos(wd * t) + (0.2 / wd) * Math.sin(wd * t));
    }

    public static void simular(double t0, double h, int nPuntos) {
        double[] Y = {1.0, 0.0}; // Condiciones iniciales: q(0) = 1.0 C, q'(0) = 0.0 A
        double t = t0;

        System.out.println("=======================================================================================");
        System.out.printf("SIMULACIÓN CIRCUITO RLC (RK4 VECTORIAL) | h = %.2f | nPuntos = %d%n", h, nPuntos);
        System.out.println("=======================================================================================");
        System.out.printf("%-4s | %-7s | %-12s | %-12s | %-14s | %-14s%n",
                "n", "t_n", "y1 (Carga)", "y2 (Corr)", "q_exacta(t_n)", "Error Abs.");
        System.out.println("---------------------------------------------------------------------------------------");

        double qEx0 = solucionExacta(t);
        System.out.printf("%-4d | %-7.2f | %-12.6f | %-12.6f | %-14.6f | %-14.4e%n",
                0, t, Y[0], Y[1], qEx0, Math.abs(qEx0 - Y[0]));

        for (int i = 0; i < nPuntos; i++) {
            double[] k1 = evaluarSistema(t, Y);
            double[] k2 = evaluarSistema(t + h / 2.0, sumaEscalada(Y, h / 2.0, k1));
            double[] k3 = evaluarSistema(t + h / 2.0, sumaEscalada(Y, h / 2.0, k2));

            // TODO 2: Calcula el vector pendiente k4
            double[] k4 = evaluarSistema(t + h, sumaEscalada(Y, h, k3));

            // TODO 3: Actualiza cada componente de Y[j] usando la fórmula ponderada de RK4
            for (int j = 0; j < Y.length; j++) {
                Y[j] = Y[j] + (h / 6.0) * (k1[j] + 2.0 * k2[j] + 2.0 * k3[j] + k4[j]);
            }

            t = t0 + (i + 1) * h;
            double qExacta = solucionExacta(t);
            double errorAbs = Math.abs(qExacta - Y[0]);

            System.out.printf("%-4d | %-7.2f | %-12.6f | %-12.6f | %-14.6f | %-14.4e%n",
                    i + 1, t, Y[0], Y[1], qExacta, errorAbs);
        }
        System.out.println("=======================================================================================\n");
    }

    public static void main(String[] args) {
        double t0 = 0.0;
        int nPuntos = 25;

        // Corrida principal h = 0.2 y experimentos de refinamiento (h = 0.1, h = 0.05)
        simular(t0, 0.2, nPuntos);
        simular(t0, 0.1, nPuntos);
        simular(t0, 0.05, nPuntos);
    }
}