public class Reserva {
    private String nomeHospede;
    private int numeroQuarto;
    private int numeroNoites;
    private static final double valorDiaria = 150.0;

    // Construtor completo
    public Reserva(String nomeHospede, int numeroQuarto, int numeroNoites) {
        this.nomeHospede = nomeHospede;
        this.numeroQuarto = numeroQuarto;
        this.numeroNoites = numeroNoites;
    }

    // Construtor com número de noites padrão
    public Reserva(String nomeHospede, int numeroQuarto) {
        this(nomeHospede, numeroQuarto, 1);
    }

    // Método sem desconto
    public double calcularTotal() {
        return numeroNoites * valorDiaria;
    }

    // Método com desconto
    public double calcularTotal(boolean comDesconto) {
        double total = calcularTotal();
        if (comDesconto) {
            total *= 0.9;
        }
        return total;
    }

    // Exibir detalhes da reserva
    public void exibirReserva() {
        System.out.println("Hospede: " + nomeHospede);
        System.out.println("Quarto: " + numeroQuarto);
        System.out.println("Noites: " + numeroNoites);
    }
}
