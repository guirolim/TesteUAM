import java.util.Scanner;

public class Main {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        double cash;
        int year;

        System.out.println("Qual é o seu Salário?");
        cash = sc.nextDouble();

        System.out.println("Quantos anos de empresa?");
        year = sc.nextInt();

        if (year >= 5) {
            cash = cash * 1.20;
        }
        else {
            cash = cash * 1.10;
        }

        System.out.printf("O valor do bonus com o salário seria: R$ %.2f%n", cash);


        sc.close();
    }
}