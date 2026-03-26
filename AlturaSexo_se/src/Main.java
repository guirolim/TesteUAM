import java.awt.desktop.SystemSleepEvent;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double alt, peso;
        char sexo;

        System.out.println("Qual a sua altura?");
        alt = sc.nextDouble();

        System.out.println("Qual seu Sexo?");
        sexo = sc.next().charAt(0);

        if (alt >= 1.85) {
            peso = 24.9 * (alt * alt);
        }
        else {
            peso = 18.5 * (alt * alt);
        }

        System.out.printf("Sua altura de %.2f tem como peso ideia de %.2f Kg%n", alt, peso);

            sc.close();
        }
    }