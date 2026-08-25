import java.util.Scanner;

public class Atividade04 {
    public static void main(String[] args) {
        String nome = "";
        int anoNasc = 0;
        int anoAtual = 0;

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        nome = sc.nextLine();
        System.out.println("Digite seu ano de nascimento: ");
        anoNasc = sc.nextInt();
        System.out.println("Digite o ano atual: ");
        anoAtual = sc.nextInt();

        int idade = (anoAtual - anoNasc);

        System.out.println(nome + " possui aproximadamente " + idade + " anos!" );
    }
}
