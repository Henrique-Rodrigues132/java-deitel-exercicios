package Champter3;

import java.util.Scanner;

public class SalesCommission {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double salario = 200;
        double headset = 239.99;
        double teclado = 129.75;
        double mouse = 99.95;
        double monitor = 350.89;

        int opcao = 0;
        int quantidade;

        System.out.println("=== Sistema de Comissão de Vendas da Henrique Tech Store ===\n");

        System.out.println(
                "Este programa registra os produtos vendidos durante a semana,\n" +
                        "calcula o valor total das vendas e determina o pagamento do vendedor.\n" +
                        "O pagamento semanal é composto por R$ 200,00 fixos mais 9% do total vendido.\n" +
                        "Para finalizar o registro das vendas, digite 5.\n"
        );

        while (opcao != 5) {

            System.out.println(
                    "\nPara adicionar um Headset Gamer, digite 1.\n" +
                            "Para adicionar um Teclado Mecânico, digite 2.\n" +
                            "Para adicionar um Mouse Gamer, digite 3.\n" +
                            "Para adicionar um Monitor, digite 4.\n" +
                            "Para finalizar, digite 5.\n"
            );

            System.out.print("Qual opção deseja: ");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.print(
                        "Digite quantos Headsets Gamers de R$ 239,99 o vendedor vendeu: "
                );

                quantidade = sc.nextInt();
                salario += quantidade * headset * 0.09;

            } else if (opcao == 2) {
                System.out.print(
                        "Digite quantos Teclados Mecânicos de R$ 129,75 o vendedor vendeu: "
                );

                quantidade = sc.nextInt();
                salario += quantidade * teclado * 0.09;

            } else if (opcao == 3) {
                System.out.print(
                        "Digite quantos Mouses Gamers de R$ 99,95 o vendedor vendeu: "
                );

                quantidade = sc.nextInt();
                salario += quantidade * mouse * 0.09;

            } else if (opcao == 4) {
                System.out.print(
                        "Digite quantos Monitores de R$ 350,89 o vendedor vendeu: "
                );

                quantidade = sc.nextInt();
                salario += quantidade * monitor * 0.09;

            } else if (opcao != 5) {
                System.out.println("Opção inválida. Digite um número entre 1 e 5.");
            }
        }

        System.out.printf(
                "%nO salário semanal do vendedor é de: R$ %.2f.%n",
                salario
        );

        System.out.println("Finalizando operação.");

        sc.close();
    }
}