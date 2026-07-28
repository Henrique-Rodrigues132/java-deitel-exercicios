package Champter3;

import java.util.Scanner;

public class CreditLimit {

    public static void main(String[] args) {

        int numeroConta;
        double saldoInicial;
        double comprasMes;
        double creditosMes;
        double limite;
        double saldoAtual;

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Sistema de Limite de Crédito da Henrique Department Store ===\n");
        System.out.println("=== Para sair, digite um número negativo ===");

        while (true) {

            System.out.print("\nQual o número da conta: ");
            numeroConta = sc.nextInt();

            if (numeroConta < 0) {
                break;
            }

            System.out.printf(
                    "Qual era o saldo inicial do cliente número %d: ",
                    numeroConta
            );
            saldoInicial = sc.nextDouble();

            System.out.print("Qual o valor gasto no mês: ");
            comprasMes = sc.nextDouble();

            System.out.print("Quanto o cliente pagou: ");
            creditosMes = sc.nextDouble();

            System.out.printf(
                    "Qual é o limite estabelecido para o cliente %d: ",
                    numeroConta
            );
            limite = sc.nextDouble();

            saldoAtual = saldoInicial + comprasMes - creditosMes;

            System.out.printf(
                    "%nO saldo atual do cliente %d é: R$ %.2f%n",
                    numeroConta,
                    saldoAtual
            );

            if (saldoAtual > limite) {
                System.out.println("Limite de crédito excedido.");
            } else {
                System.out.println("Cliente dentro do limite de crédito.");
            }
        }

        System.out.println("\nFinalizando operação.");

        sc.close();
    }
}