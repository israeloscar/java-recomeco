public class Metodos {
    public static void main(String[] args) {
        mensagem();
        cumprimentacao("Israel");
        System.out.println(somar(3,5) * 2);
    }

    static void mensagem() {
        System.out.println("Estou começando a aprender métodos");
    }

    static void cumprimentacao(String nome) {
        System.out.println("Olá, " + nome + "!");
    }

    static int somar(int a, int b) {
        return a + b;
    }

}
