import java.util.Scanner;

public class Recepcao3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int idade = lerIdade(sc);
        String nome = lerNome(sc);
        int numeroDeAnos = lerAnos(sc);
        int idadeFutura = calcularIdadeFutura(idade, numeroDeAnos);
        System.out.println("Olá, " + nome + "! Daqui a " + numeroDeAnos + " anos você terá: " + idadeFutura + " anos.");

        sc.close();
    }

    static int lerIdade(Scanner sc) {

        while (true) {
            try {
                System.out.print("Qual é a sua idade: ");
                int idade = Integer.parseInt(sc.nextLine());

                if (idade < 0) {
                    System.out.println("Erro, idade negativa!");
                    continue;
                }
                return idade;
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números");
            }
        }
    }

    static String lerNome(Scanner sc) {

        while (true) {
            System.out.print("Qual é o seu nome: ");
            String nome = sc.nextLine();

            if (nome.isBlank()) {
                System.out.println("Você não digitou nada!");
                continue;
            }
            return nome;

        }
    }

    static int lerAnos(Scanner sc) {

        while (true) {
            try {
                System.out.print("Daqui a quantos anos você quer saber sua idade: ");
                int anos = Integer.parseInt(sc.nextLine());

                if (anos < 0) {
                    System.out.println("Erro, número negativo!");
                    continue;
                }
                return anos;
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números");
            }

        }
    }

    static int calcularIdadeFutura(int idade, int numeroDeAnos) {
        return idade + numeroDeAnos;
    }
}
