import java.util.Scanner;

public class Atividade07 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String nome = "";
        double distancia = 0;
        double litros = 0;

        System.out.println("Digite o nome do motorista: ");
        nome = sc.nextLine();
        System.out.println("Digite (em KMs) a distância percorrida: ");
        distancia = sc.nextDouble();
        System.out.println("Digite a quantidade de litros de gasolina utilizada: ");
        litros = sc.nextDouble();

        double kmPorL = distancia / litros;

        System.out.println("Consumo médio: " + kmPorL + " KMs/L");

    }
}
