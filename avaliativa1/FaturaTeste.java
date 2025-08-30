public class FaturaTeste {
    public static void main(String[] args) throws Exception {
        Fatura fatura1 = new Fatura("001", "Mouse", 02, 50.0);
        double fatura = fatura1.getFatura();
        System.out.println("Total da fatura: " + fatura);

        fatura1.setPreco(-1);
        double fatura2 = fatura1.getFatura();
        System.out.println("Total da fatura: " + fatura2);
    }
}
