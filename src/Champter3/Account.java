package Champter3;

public class Account
{
    private double balance;

    public Account(double initialBalance) {
        if (initialBalance > 0)
            balance = initialBalance;
    }

    public void creditar(double valorCreditado)
    {
        if(valorCreditado > 0)
        balance += valorCreditado;
    }

    public void debitar(double valorDebitado)
    {
        if(valorDebitado < balance)
            balance -= valorDebitado;
        else{
            System.out.print("\nNão foi possivel concluir a operacao, certifique que o valor esta correto");
        }
    }

    public Double getBalance() {
        return balance;
    }

    public void imprimeSaldo ()
    {
        System.out.printf("O saldo atual eh: R$ %.2f", balance);
    }

}