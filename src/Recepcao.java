import java.util.Scanner;

public class Recepcao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Qual é o seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Qual é a sua idade: ");
        int idade = sc.nextInt();

        System.out.println("Olá, " + nome + "!, sua idade é: " + idade);

        sc.close();
    }
}
