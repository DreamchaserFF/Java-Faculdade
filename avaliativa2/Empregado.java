public class Empregado {
    public String nome;
    public String sobrenome;
    public double salarioMes;

    public Empregado(String nome, String sobrenome, double salarioMes) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.salarioMes = salarioMes;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return this.sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public double getSalario() {
       return this.salarioMes;
    }
    public void setSalario(double salario) {
        this.salarioMes = salario;
    }

    public double getSalarioAnual() {
        return this.salarioMes * 12;
    }

    public double Aumento(double valor, int porcentagem) {
        double v = valor * (porcentagem / 100.0);
        return valor + v;
    }
}
