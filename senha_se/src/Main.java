import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String senha = "R10p5";

        System.out.println("Qual a Senha?");
        senha = sc.nextLine();

        if (senha.equals("R10p5")) {
            System.out.println("Acesso Concedido");
        }
        else {
            System.out.println("Acesso Negado");
        }


        sc.close();;
    }
}