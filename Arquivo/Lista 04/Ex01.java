import java.util.Scanner;
public class Ex01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numero;
        long fatorial = 1;
        int opcao;

        do {
            System.out.println("Digite um número inteiro: ");
            numero = input.nextInt();

            for (int i = 1; i <= numero; i++) {
                fatorial *= (i);
            }
            System.out.println("Fatorial de" + " " + numero + " " + "é" + " " + fatorial + "\n");

            System.out.println("Deseja continuar?\n" +
                    "1 - SIM\n" +
                    "2 - NÃO");
            opcao = input.nextInt();

        } while (opcao != 2);
        System.out.println("Encerrando...");
    }
}
