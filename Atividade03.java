import java.util.Scanner;

public class Atividade03 {
    public static void main(String[] args) {
        String nome = "";
        double nota01 = 0;
        double nota02 =0;
        double nota03 = 0;

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        nome = sc.nextLine();
        System.out.println("Digite a primeira nota: ");
        nota01 = sc.nextDouble();
        System.out.println("Digite a segunda nota: ");
        nota02 = sc.nextDouble();
        System.out.println("Digite a terceira nota: ");
        nota03 = sc.nextDouble();

        double media = (nota01 + nota02 + nota03) / 3;

        System.out.println("Aluno: " + nome);
        System.out.println("Média: " + media);

    }
}
