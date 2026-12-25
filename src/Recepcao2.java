import java.util.Scanner;

public class Recepcao2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade = -1;

        while (true) {
            try {
                System.out.print("Qual é a sua idade: ");
                idade = Integer.parseInt(sc.nextLine());

                if (idade < 0) {
                    System.out.println("Erro, idade negativa!");
                    continue;
                }
                break;

            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números");

            }
        }

        String nome = "";

        while (true) {

            System.out.print("Qual é o seu nome: ");
            nome = sc.nextLine();

            if (nome.isBlank()) {
                System.out.println("Você não digitou nada!");
                continue;
            }

            break;
        }

        int idadeFutura = idade + 10;

        System.out.println("Olá, " + nome + "! Daqui a 10 anos você terá: " + idadeFutura + " anos.");

        sc.close();
    }
}
