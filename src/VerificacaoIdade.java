import java.util.Scanner;

public class VerificacaoIdade {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a sua idade:");
        int idadeInput = sc.nextInt();

        if (idadeInput >= 18) {
            System.out.println("Maior de idade");
        } else {
            System.out.println("Menor de idade");
        }

        sc.close();
    }
}
