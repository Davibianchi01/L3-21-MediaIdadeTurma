import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n, idade;
        double soma = 0;

        System.out.print("Digite a quantidade de pessoas: ");
        n = scanner.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Digite a idade da " + i + "ª pessoa: ");
            idade = scanner.nextInt();
            soma += idade;
        }

        double media = soma / n;
        System.out.println("Média de idade da turma: " + media);

        if (media >= 0 && media <= 25) {
            System.out.println("A turma é jovem.");
        } else if (media >= 26 && media <= 60) {
            System.out.println("A turma é adulta.");
        } else if (media > 60) {
            System.out.println("A turma é idosa.");
        }
    }
}
