import java.util.Scanner;

public class Recepcao3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int idade = lerNumero(sc, "Qual é a sua idade: ", "Erro, idade negativa!");
        String nome = lerNome(sc);
        int numeroDeAnos = lerNumero(sc, "Daqui a quantos anos você quer saber sua idade: ", "Erro, número negativo!");
        int idadeFutura = calcularIdadeFutura(idade, numeroDeAnos);
        System.out.println("Olá, " + nome + "! Daqui a " + numeroDeAnos + " anos você terá: " + idadeFutura + " anos.");

        sc.close();
    }

    static int lerNumero(Scanner sc, String pergunta, String avisoDeNegativo) {
        while (true) {
            try {
                System.out.print(pergunta);
                int numero = Integer.parseInt(sc.nextLine());

                if (numero < 0) {
                    System.out.println(avisoDeNegativo);
                    continue;
                }
                return numero;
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

    static int calcularIdadeFutura(int idade, int numeroDeAnos) {
        return idade + numeroDeAnos;
    }
}
