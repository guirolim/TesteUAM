import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Informe a sua idade:");
        int idade = sc.nextInt();

        if (idade <= 7) {
            System.out.println("infantilA");
        }
        else if (idade <= 10) {
            System.out.println("infantilB");
        }
        else if (idade <= 13) {
            System.out.println("juvenilA");
        }
        else if (idade <= 17) {
            System.out.println("juvenilB");
        }
        else {
            System.out.println("Sênior");
        }

        sc.close();
    }
}