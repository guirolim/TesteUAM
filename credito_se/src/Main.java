import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double salario;
        int prestacao, total;

        System.out.println("Informe seu Salário:");
        salario = sc.nextDouble();

        System.out.println("Valor da Prestação?");
        prestacao = sc.nextInt();

        total = (int) (0.30 * salario);

        System.out.printf("Salário Bruto: R$ %.2f%n", salario);
        System.out.printf("Valor da prestação: R$ %d%n ", prestacao);

        if (prestacao > total) {
            System.out.println("Empréstimo não pode ser concebido");
        }
        else {
            System.out.println("Empréstimo aceito");
        }
            sc.close();
        }
    }