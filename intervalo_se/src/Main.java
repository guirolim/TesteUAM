import java.util.Scanner;

public class Main {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        int number;

        System.out.println("Qual é o numero?");
        number = sc.nextInt();

        if (number <= 100 && number >= 50) {
            System.out.println("Pertence ao Intervalo");
        }
        else {
            System.out.println("Nâo pertence ao Intervalo");
        }

        sc.close();
    }
}

