import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double inss;

        System.out.println("Informe seu salário:");
        double salario = sc.nextDouble();

        if (salario <= 600) {
            System.out.println("Isento");
        }
        else if (salario <= 1200) {
            inss = salario * 0.20;
            System.out.printf("O desconto é de R$ %.2f%n", inss);
        }
        else if (salario <= 2000) {
            inss = salario * 0.25;
            System.out.printf("O desconto é de R$ %.2f%n", inss);
        }
        else {
            inss = salario * 0.30;
            System.out.printf("O desconto é de R$ %.2f%n", inss);
        }

        sc.close();
    }
}