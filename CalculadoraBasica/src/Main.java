import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Primeiro numero:");
        int num1 = sc.nextInt();

        System.out.println("Operação Básica:");
        char operacao = sc.next().charAt(0);

        System.out.println("Segundo numero:");
        int num2 = sc.nextInt();

        switch (operacao) {
            case '+' :
                int total = num1 + num2;
                System.out.println(total);
                break;

            case '-':
                total = num1 - num2;
                System.out.println(total);
                break;

            case '*':
                total = num1 * num2;
                System.out.println(total);
                break;

            case '/':
                if (num2 != 0) {
                    total = num1 / num2;
                    System.out.println(total);
                }
                else {
                    System.out.println("Impossivel dividir");
                }
                break;

            default:
                System.out.println("Sinal Invalido");
        }

        sc.close();

    }
}