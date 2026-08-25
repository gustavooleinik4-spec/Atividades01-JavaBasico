import java.util.Scanner;

public class Atividade02 {
    public static void main(String[] args) {

        int num1 = 0;
        int num2 = 0;
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro valor: ");
        num1 = sc.nextInt();

        System.out.println("Digite o segundo valor: ");
        num2 = sc.nextInt();

        int soma = num1 + num2;
        double divisao = num1 / num2;
        int multiplicacao = num1 * num2;
        int subtracao = num1 - num2;

        System.out.println("Soma: " + soma);
        System.out.println("Divisão: " + divisao);
        System.out.println("Multiplicação: " + multiplicacao);
        System.out.println("Subtração: " + subtracao);
    }
}
