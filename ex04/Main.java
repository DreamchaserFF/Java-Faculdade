import java.util.Scanner;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Pessoa pessoa = new Pessoa();
        int idadePassada = scan.nextInt();

        pessoa.setIdade(idadePassada);

        System.out.println("Idade registrada");

        if (pessoa.maioridade()) {
            System.out.println("Maior de idade");
        } else {
            System.out.println("Menor de idade");
        }
    }

}