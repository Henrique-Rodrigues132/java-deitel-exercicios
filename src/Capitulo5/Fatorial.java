package Capitulo5;

public class Fatorial {

    public static void main(String[] args) {

        for (int i = 1; i <= 20; i++) {

            System.out.printf("Calculando o fatorial de %d%n", i);

            System.out.printf(
                    "O fatorial de %d vale %d%n%n",
                    i,
                    realizaFatorial(i)
            );
        }
    }

    private static long realizaFatorial(int i) {
        long resultado = 1;
        int n = i;

        while (n > 0) {
            resultado = resultado * n;
            --n;
        }

        return resultado;
    }
}