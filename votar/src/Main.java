import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int idade;

        System.out.println("Qual a sua idade?");
        idade = sc.nextInt();

        if (idade < 16) {
            System.out.println("Não está apto a votar");
        }
        else if (idade <= 17 && idade > 70) {
            System.out.println("Voto Facultativo");
        }
        else {
            System.out.println("Voto Obrigatório");
        }

        sc.close();
    }
}