package Ajuste_de_Funciones;

public class Main {

    public static void main(String[] args) {
        // Conjunto de datos de prueba (ejemplo: horas de estudio vs calificación / tiempo vs distancia)
        double[] x = {1.0, 2.0, 3.0, 4.0, 5.0, 6.0};
        double[] y = {2.1, 3.9, 6.2, 8.1, 9.8, 12.1};

        double[] resultados = RegresionLineal.calcularMinimosCuadrados(x, y);

        double beta0 = resultados[0];
        double beta1 = resultados[1];

        // Prueba de predicción para X = 7.0
        double xPrueba = 7.0;
        double yEstimado = RegresionLineal.predecir(beta0, beta1, xPrueba);
        System.out.printf("%nPrediccion para X = %.1f -> Y estimado = %.4f%n", xPrueba, yEstimado);
    }
}