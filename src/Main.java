import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("----------------------------------------");
        System.out.println("*** CALCULADORA DE IMC ***");
        System.out.println("----------------------------------------");

        System.out.print("Digite o nome do aluno: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o peso (em kg): ");
        double peso = Double.parseDouble(scanner.nextLine().replace(",", "."));

        System.out.print("Digite a altura (em metros): ");
        double altura = Double.parseDouble(scanner.nextLine().replace(",", "."));


        Aluno aluno = new Aluno(nome, peso, altura);


        System.out.println("--- RESULTADO ---");
        System.out.println("Aluno: " + aluno.getNome());
        System.out.printf("IMC Calculado: %.2f%n", aluno.calcularIMC());
        System.out.println("Status: " + aluno.getStatus());
        System.out.println("----------------------------------------");

        scanner.close();
    }
}
