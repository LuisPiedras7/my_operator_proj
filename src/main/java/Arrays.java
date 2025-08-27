public class Arrays {
    public static void main(String[] args) {
        int[] numeros = {10, 5, 20, 8, 4, 4, 100, 10, 25, 6};

        int suma = numeros[0] + numeros[1];
        int resta = numeros[2] - numeros[3];
        int multiplicacion = numeros[4] * numeros[5];
        int division = numeros[6] / numeros[7];
        int modulo = numeros[8] % numeros[9];

        System.out.println("Suma (índices 0 y 1): " + suma);
        System.out.println("Resta (índices 2 y 3): " + resta);
        System.out.println("Multiplicación (índices 4 y 5): " + multiplicacion);
        System.out.println("División (índices 6 y 7): " + division);
        System.out.println("Módulo (índices 8 y 9): " + modulo);

        System.out.println("\nComparaciones entre números consecutivos:");
        for (int i = 0; i < numeros.length - 1; i++) {
            String resultado = numeros[i] > numeros[i + 1] ? "mayor que" :
                    (numeros[i] < numeros[i + 1] ? "menor que" : "igual a");

            System.out.println(numeros[i] + " es " + resultado + " " + numeros[i + 1]);
        }
    }
}
