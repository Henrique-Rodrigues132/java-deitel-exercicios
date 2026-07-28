package Champter3;
import java.util.Scanner;


public class AccountTest
{
    public static void main (String[] args)
    {
        Double valorCreditado, valorDebitado;
        char opcao;
        Account conta1 = new Account(100);
        Account conta2 = new Account(0);

        System.out.printf("O saldo atual da conta 1 eh: R$ %.2f", conta1.getBalance());
        System.out.printf("\nO saldo atual da conta 2 eh: R$ %.2f", conta2.getBalance());

        Scanner sc = new Scanner(System.in);

        System.out.print("\n\nDigite o quanto deseja depositar na conta1:");
        valorCreditado = sc.nextDouble();
        conta1.creditar(valorCreditado);
        conta1.imprimeSaldo();
        System.out.print("\n\nAgora vc vai debitar um valor: ");
        valorDebitado = sc.nextDouble();
        conta1.debitar(valorDebitado);
        conta1.imprimeSaldo();
        System.out.println("\n\nDeseja realizar um deposito para a conta2? Caso sim digite \"y\" e \"n\" para finalizar a operação.");
        opcao = sc.next().charAt(0);

        if(opcao == 'y') {
            System.out.print("\nQual a quantia a ser depositada?");
            valorCreditado = sc.nextDouble();
            conta2.creditar(valorCreditado);
            conta2.imprimeSaldo();
        }
        else{
            System.out.print("\nEntendido, finalizando a operação...");
        }



    }

}
