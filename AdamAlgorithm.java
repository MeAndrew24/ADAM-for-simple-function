public class AdamAlgorithm {

    public static void main(String[] args) {

        // Parametros del algoritmo Adam
        double tasaDeAprendizaje = 0.1;
        double betaUno = 0.9;
        double betaDos = 0.999;
        double epsilon = 1e-8;

        // Momentos
        double primerMomento = 0.0;
        double segundoMomento = 0.0;

        // Valor inicial
        double x = -10;

        int iteraciones = 5000;

        for (int i = 1; i <= iteraciones; i++) {

            
            double xAnterior = x;

            double gradiente = calcularGradiente(x);
            
            primerMomento = betaUno *primerMomento+ (1 - betaUno) * gradiente;
            segundoMomento = betaDos * segundoMomento + (1 - betaDos) * gradiente * gradiente;

            double primerMomentoCorregido = primerMomento / (1 - Math.pow(betaUno, i));
            double segundoMomentoCorregido = segundoMomento / (1 - Math.pow(betaDos, i));

            // Actualización de x
            x = x - tasaDeAprendizaje *primerMomentoCorregido/(Math.sqrt(segundoMomentoCorregido) + epsilon);

            // Mostrar progreso
            if (i % 5 == 0) {
                System.out.println("Iteración " + i +  " , x = " + x + " , f(x) = " + calculoFuncion(x) + " , f´(x) = " + gradiente);
            }

            double cambio = Math.abs(x - xAnterior);

            if (cambio < 1e-6) {
                System.out.println("\nConvergió en la iteración " + i);
                break;
            }
        }

        System.out.println("\nResultado final:");
        System.out.println("x = " + x);
        System.out.println("f(x) = " + calculoFuncion(x));
        
    }

    // Función objetivo
    public static double calculoFuncion(double x) {
        return x * x + 10 * Math.sin(x);
    }

    // Gradiente
    public static double calcularGradiente(double x) {
        return 2 * x + 10 * Math.cos(x);
    }
}