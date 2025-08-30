public class EmpregadoTeste {
    public static void main(String[] args) throws Exception {
        Empregado empregado1 = new Empregado("Symon", "Momeira", 2000);
        Empregado empregado2 = new Empregado("Eduardo", "Oliveira", 50000);

        System.out.println("Salario anual 1: " + empregado1.getSalarioAnual());
        System.out.println("Salario anual 2: " + empregado2.getSalarioAnual());

        System.out.println("Salario Anual 1 10%: " + empregado1.Aumento(empregado1.getSalarioAnual(), 10));
        System.out.println("Salario Anual 2 10%: " + empregado2.Aumento(empregado2.getSalarioAnual(), 10));
    }
}
