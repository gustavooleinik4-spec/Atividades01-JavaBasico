import java.util.Scanner;

public class Atividade06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nome = "";
        double comprimento = 0;
        double largura = 0;

        System.out.println("Digite o nome do proprietário: ");
        nome = sc.nextLine();
        System.out.println("Digite (em metros) o comprimento do terreno: ");
        comprimento = sc.nextDouble();
        System.out.println("Digite (em metros) a largura do terreno: ");
        largura = sc.nextDouble();

        double area = comprimento * largura;

        System.out.println("Proprietário: " + nome);
        System.out.println("Área do terreno: " + area + "m²");
    }
}
