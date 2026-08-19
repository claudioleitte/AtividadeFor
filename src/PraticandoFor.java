import java.util.Scanner;

public class PraticandoFor {
    public static void  main(String[] args) {

        Scanner Name = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String UserName = Name.nextLine();

        Scanner Number = new Scanner(System.in);
        System.out.println("Digite um número inteiro: ");
        int n1 = Number.nextInt();

        for (int n2 = 0; n2 < n1; n2++) {
            System.out.println(n2);
        }
        for (int n2 = n1; n1 >= 0; n1--) {
            System.out.println(n1);
        }

        if (UserName.length() < 6) {
            for(n1 = 0;  n1 < 6 ; n1++){
                System.out.println(UserName);
            }
        } else {
            System.out.println(UserName);
        }

    }
}


