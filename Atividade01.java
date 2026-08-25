import java.util.Scanner;

public class Atividade01 {
    public static void main(String[] args) {

       //Inicialização de variaveis
       String nome = "";
       String curso = "";
       int periodo = 0;
       int idade = 0;
        //Scanner é um objeto
        //sc é o nome do objeto
        // new instancia (cria) um objeto
        // new Scanner indica o tipo do objeto criado
        // (System.in) é um parâmetro
       Scanner sc = new Scanner(System.in);

       System.out.println("Qual é o seu nome? ");
       nome = sc.nextLine();

       System.out.println("Qual seu curso? ");
       curso = sc.nextLine();

       System.out.println("Você esta em qual período? ");
       periodo = sc.nextInt();

        System.out.println("Quantos anos você tem? ");
        idade = sc.nextInt();

        //Mostrar saída
        System.out.println("Nome: " + nome);
        System.out.println("Curso: " + curso);
        System.out.println("Período: " + periodo + "° Período");
        System.out.println("Idade: " + idade + " anos");

    }

}

