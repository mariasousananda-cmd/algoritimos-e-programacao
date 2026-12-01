import java.util.Scanner;
public class Ex03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] temperatura = new double[5];
        double soma = 0;
        double media;
        int acima = 0;

        System.out.println("----- Média das temperaturas da semnana -----");
        for (int i = 0; i < temperatura.length; i++) {
            System.out.println("Informe a temperatura " + (i + 1) + ":");
            temperatura[i] = input.nextDouble();
            soma += temperatura[i];
        }
        media = soma / temperatura.length;
        System.out.printf("A média das temperaturas é: %.2f\n", media);

        System.out.println("\n--- Temperaturas acima da média ---");
        for (int i = 0; i < temperatura.length; i++) {
            if (temperatura[i] > media) {
                System.out.printf("Dia: %d - temperatura: %.2f " ,(i + 1), temperatura[i]);
                acima++;
            }
        }
        if (acima == 0){
            System.out.println("Nenhuma temperatura acima da média!");
        }
    }
}