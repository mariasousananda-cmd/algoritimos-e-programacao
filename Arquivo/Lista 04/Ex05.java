import java.util.Scanner;
public class Ex05 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(" ===== FISCALIZÇÃO DE PESO ===== ");
        double peso [] = new double [6];
        double referencia;
        int vezes = 0;

        for (int i = 0; i < peso.length; i++) {
            System.out.printf("Informe o peso da caixa: " , (i + 1), ":");
            peso[i] = input.nextDouble();
        }
        System.out.printf("\nInforme o peso de referência para a pesquisa: ");
        referencia = input.nextDouble();

        for (int i = 0; i < peso.length; i++) {
            if (peso[i] == referencia){
                vezes++;
            }
        }
        if (vezes == 0){
            System.out.println("Valor não localizado na amostragem");
        } else {
        System.out.println("O peso de referência foi encontrado: " + vezes + " (vez)es");
        }
    }
}