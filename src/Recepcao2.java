import java.util.Scanner;

public class Recepcao2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Qual é a sua idade: ");
                int idade = Integer.parseInt(sc.nextLine());

                if (idade < 0){
                    System.out.println("Erro, idade negativa!");
                    continue;
                }
                System.out.print("Qual é o seu nome: ");
                String nome = sc.nextLine();

                if (nome.isBlank()) {
                    System.out.println("Você não digitou nada!");
                    continue;
                }

                int idadeFutura = idade + 10;

                System.out.println("Olá, " + nome + "! Daqui a 10 anos você terá: " + idadeFutura + " anos.");
                break;

            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números");

            }
        }
        sc.close();


    }
}
