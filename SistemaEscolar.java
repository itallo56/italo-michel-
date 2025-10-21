import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Vetor para armazenar as 8 notas
        double[] notas = new double[8];

        // Receber as notas do aluno
        System.out.println("Digite as 8 notas anuais:");
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        // Calcular médias bimestrais
        double[] mediasBimestrais = new double[4];
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        // Calcular médias semestrais
        double media1Semestre = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        double media2Semestre = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        // Calcular média final
        double mediaFinal = (media1Semestre + media2Semestre) / 2;

        // Exibir resultados
        System.out.println("\nPráticas\n");

        System.out.printf("1º Bimestre: %.1f%n", mediasBimestrais[0]);
        System.out.printf("2º Bimestre: %.1f%n", mediasBimestrais[1]);
        System.out.printf("1º Semestre: %.1f%n", media1Semestre);
        System.out.println("----------------------");
        System.out.printf("3º Bimestre: %.1f%n", mediasBimestrais[2]);
        System.out.printf("4º Bimestre: %.1f%n", mediasBimestrais[3]);
        System.out.printf("2º Semestre: %.1f%n", media2Semestre);
        System.out.println("----------------------");
        System.out.printf("Média Final: %.1f%n", mediaFinal);

        scanner.close();
    }
}

