import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(" ===== Faturamento da semana ===== ");

        double[] faturamento = new double[5];
        double soma = 0;
        double media = 1;

        for (int i = 0; i < faturamento.length; i++) {
            System.out.printf("Informe o total de vendas do " + (i + 1) + "º dia: R$ ");
            faturamento[i] = input.nextDouble();
            soma += faturamento[i];
        }
        System.out.println("=== Dias abaixo da média === ");
        media = soma / 5;
        for (int i = 0; i < faturamento.length; i++) {
            if (faturamento[i] < media) {
                System.out.println("Dia " + (i + 1) + " ficou abaixo do " +
                        "faturamento com R$ " + faturamento[i]);
            }
        }
        System.out.printf("\nSoma do faturamento da semana: R$ %.2f\n", soma);
        System.out.printf("Média do faturamento semanal: R$ %.2f\n", media);
    }
}