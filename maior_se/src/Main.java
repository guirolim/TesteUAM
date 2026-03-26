import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num1, num2, num3;

        System.out.println("Primeiro numero:");
        num1 = sc.nextInt();

        System.out.println("Segundo numero:");
        num2 = sc.nextInt();

        System.out.println("Terceiro numero:");
        num3 = sc.nextInt();

        if (num1 == num2 && num2 == num3) {
            System.out.println("os números são iguais");
        }
        else if (num1 > num2 && num1 > num3) {
            System.out.printf("O maior numero é: %d", num1);
        }
        else if (num2 > num1 && num2 > num3) {
            System.out.printf("O maior numero é: %d", num2);
        }
        else {
            System.out.printf("O maior numero é: %d", num3);
        }

        sc.close();
        }
    }
