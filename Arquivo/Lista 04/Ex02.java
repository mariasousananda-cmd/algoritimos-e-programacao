import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int filhos;
        int pessoasParticipando;
        int somaFilhos = 0;
        double pessoas = 0;
        double salario;
        double ate1salario = 0;
        double maiorSalario = Integer.MIN_VALUE;
        int quantidadeFilhos = 0;
        double somaSalario = 0;
        double porcentual = 1;
        int mediaFilhos = 0;
        double mediaSalario = 0;
        int opcao;

        System.out.println("..: Pesquisa entre habitatntes :..");
        do {
            System.out.println("Quantas pessoas vão participar da pesquisa: ");
            pessoasParticipando = input.nextInt();

            for (int i = 1; i <= pessoasParticipando; i++) {
                System.out.println("Quantidade de filhos: ");
                filhos = input.nextInt();
                somaFilhos += filhos;
                quantidadeFilhos++;

                System.out.println("Salário R$: ");
                salario = input.nextDouble();
                pessoas++;
                somaSalario += salario;

                if (salario <= 1621) {
                    ate1salario++;
                }
                porcentual = ate1salario / pessoas * 100;
                if (salario > maiorSalario) {
                    maiorSalario = salario;
                }
            }
            mediaFilhos = somaFilhos / quantidadeFilhos;
            mediaSalario = somaSalario / pessoas;

            System.out.println("Média de filhos: " + mediaFilhos);
            System.out.println("Média de salário R$: " + mediaSalario);
            System.out.println("Maior salário R$: " + maiorSalario);
            System.out.println("Porcentual de pessoas de até 1 salário minímo: "
                    + porcentual);

            System.out.println("Para continuar a inserir outros dados digite:\n" +
                    "(1) para sim!\n" +
                    "(2) para não!\n");
            opcao = input.nextInt();

        } while (opcao != 2);
        System.out.println("Encerrando...\n" +
                "FIM!");

    }
}