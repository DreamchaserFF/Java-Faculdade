package ex01;

public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.marca = "Volkswagen";
        carro1.modelo = "Fusca";
        carro1.ano = 1938;

        Carro carro2 = new Carro();
        carro2.marca = "Chevrolet";
        carro2.modelo = "Impala";
        carro2.ano = 1958;

        carro1.exibir();
        carro2.exibir();
    }
}