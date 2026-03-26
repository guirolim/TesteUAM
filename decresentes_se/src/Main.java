import java.util.Scanner;

public class Main {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        float num1, num2;

        System.out.println("Primeiro numero:");
        num1 = sc.nextFloat();
        System.out.println("Segundo numero:");
        num2 = sc.nextFloat();

        if (num1 > num2) {
            System.out.println(num1);
            System.out.println(num2);
        }
        else {
            System.out.println(num2);
            System.out.println(num1);
        }

        sc.close();
    }
}