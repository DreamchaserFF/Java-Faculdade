public class Main {
    public static void main(String[] args) {
        // Reserva com número de noites
        Reserva reserva1 = new Reserva("Ana Silva", 101, 3);
        reserva1.exibirReserva();
        System.out.println("Total sem desconto: " + reserva1.calcularTotal());
        System.out.println("Total com desconto: " + reserva1.calcularTotal(true));

        System.out.println();

        // Reserva com número de noites padrão
        Reserva reserva2 = new Reserva("Carlos Souza", 202);
        reserva2.exibirReserva();
        System.out.println("Total sem desconto: " + reserva2.calcularTotal());
        System.out.println("Total com desconto: " + reserva2.calcularTotal(true));
    }
}
