package Champter3;

import java.util.Scanner;

public class FuelUsage {

    public static void main(String[] args) {

        int kmLocal;
        int gasolinaAtual;
        int kmTotal = 0;
        int gasolinaTotal = 0;
        int contador = 1;

        double mediaLocal;
        double mediaTotal;

        Scanner sc = new Scanner(System.in);

        System.out.println("\tCalculador de consumo de combustível");
        System.out.println("===================================================\n");

        System.out.println(
                "Digite um valor negativo para encerrar a aplicação.\n"
        );

        while (true) {

            System.out.printf(
                    "Informe a distância percorrida pelo tanque %d em km: ",
                    contador
            );

            kmLocal = sc.nextInt();

            if (kmLocal < 0) {
                break;
            }

            System.out.print(
                    "Informe a quantidade de litros consumidos: "
            );

            gasolinaAtual = sc.nextInt();

            if (gasolinaAtual < 0) {
                break;
            }

            if (gasolinaAtual == 0) {
                System.out.println(
                        "A quantidade de litros deve ser maior que zero.\n"
                );
                continue;
            }

            mediaLocal = (double) kmLocal / gasolinaAtual;

            kmTotal += kmLocal;
            gasolinaTotal += gasolinaAtual;

            mediaTotal = (double) kmTotal / gasolinaTotal;

            System.out.printf(
                    "%nO consumo deste tanque foi de: %.2f km/L.%n",
                    mediaLocal
            );

            System.out.printf(
                    "Distância total acumulada: %d km.%n",
                    kmTotal
            );

            System.out.printf(
                    "Combustível total consumido: %d litros.%n",
                    gasolinaTotal
            );

            System.out.printf(
                    "O consumo médio acumulado é de: %.2f km/L.%n%n",
                    mediaTotal
            );

            contador++;
        }

        System.out.println("Processo finalizado.");

        sc.close();
    }
}