
import java.util.Locale;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        conta conta;
        System.out.print("entre com o numero da conta  ");
        int numero = sc.nextInt();
        System.out.print("entre com o nome do proprietario ");
        sc.nextLine();
        String proprietario = sc.nextLine();
        System.out.print("vai ter deposito inicial?");
        char resposta = sc.next().charAt(0);
        if (resposta == 'y') {
            System.out.print("qual deposito inicial?");
            double depositoinicial = sc.nextDouble();
            conta = new conta(numero, proprietario, depositoinicial);
        } else {
            conta = new conta(numero, proprietario);
        }
        System.out.println(conta);

        System.out.println();
        System.out.println("informe o deposito a ser efetuado  ");
        double valordeposito = sc.nextDouble();
        conta.deposito(valordeposito);
        System.out.println(conta);

        System.out.println();
        System.out.println("informe o saque a ser efetuado  ");
        double saque = sc.nextDouble();
        conta.saque(saque);
        System.out.println(conta);
        sc.close();
    }
}
