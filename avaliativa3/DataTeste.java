import java.util.Scanner;

public class DataTeste {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Informe o Dia: ");
        int dia = scan.nextInt();

        System.out.print("Informe o Mes: ");
        int mes = scan.nextInt();

        System.out.print("Informe o Ano: ");
        int ano = scan.nextInt();

        Data date = new Data(dia, mes, ano);

        date.mostrarData();

        System.out.println("Dias até o mês informado: " + date.calcularDias(mes));
        date.calcularDias(mes, true);

        scan.close();
    }
}
