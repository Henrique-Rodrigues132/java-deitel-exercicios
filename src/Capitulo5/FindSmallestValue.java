package Capitulo5;
import java.util.Scanner;

public class FindSmallestValue {
    public static void main (String[] args)
    {
        int menor = 0;
        int qtdRecebida;
        int numeroAtual;
        Scanner sc = new Scanner(System.in);

        System.out.println("Calcula o menor número inteiro.");
        System.out.println("Quantos números deseja comparar para encontrar o menor?");
        qtdRecebida = sc.nextInt();
        if(qtdRecebida <= 0){
            System.out.println("A quantidade de números a ser comparadas deve ser um número inteiro maior que 0.");
        }
        else if(qtdRecebida > 0) {
            for (int count = 1; count <= qtdRecebida; count++) {

                System.out.printf("\nDigite o %d número: ", count);
                numeroAtual = sc.nextInt();
                if (count == 1) {
                    menor = numeroAtual;
                    System.out.printf("Número inicial a ser comparado: %d", numeroAtual);
                } else if (numeroAtual < menor) {
                    menor = numeroAtual;
                    System.out.printf("Novo menor número encontrado: %d\n", menor);
                } else if (numeroAtual > menor)
                    System.out.printf("O menor número atual segue sendo: %d\n", menor);
                else
                    System.out.printf("O menor número atual segue sendo: %d%n", menor);
            }
        }
        System.out.printf("\n\n%55s\n","=================================================================");
        System.out.printf("O menor número encontrado foi: %d", menor);
    }
}
