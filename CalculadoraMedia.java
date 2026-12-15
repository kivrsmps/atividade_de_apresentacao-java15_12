import java.util.Scanner;

class CalculadoraMedia{
    public static void mian (String [] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a primeira nota: ");
        Double nota1 = scanner.nextDouble();

        System.out.println("Digite a segunda nota: ");
        Double nota2 = scanner.nextDouble();

        Double media = (nota1 + nota2) /2;
        System.out.printf("Media final: %.2f%n", media);

        if (media >= 7.0) {
            System.out.println("Status: Aprovado");
        }else{
            System.out.println("Status: Em Recuperação");
        }

        scanner.close();
    }

}
