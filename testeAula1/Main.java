public class Main {
    public static void main(String[] args) {
        Casa casa1 = new Casa();
        casa1.cor = "azul";
        casa1.numQuartos = 4;

        Casa casa2 = new Casa();
        casa2.cor = "verde";
        casa2.numQuartos = 3;

        casa1.exibir();
        casa2.exibir();
    }
}
