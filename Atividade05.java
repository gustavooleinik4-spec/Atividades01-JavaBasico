import java.util.Scanner;

public class Atividade05 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String nome = "";
        double horasTrabalhadas = 0;
        double valorHora = 0;

        System.out.println("Digite o nome do funcionário: ");
        nome = sc.nextLine();
        System.out.println("Digite a quantidade de horas trabalhadas: ");
        horasTrabalhadas = sc.nextDouble();
        System.out.println("Digite o salário por hora trabalhadas: ");
        valorHora = sc.nextDouble();

        double salario = horasTrabalhadas * valorHora;

        System.out.println("Funcionário: " + nome);
        System.out.println("Salário: R$"+ salario);
    }
}
