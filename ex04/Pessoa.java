public class Pessoa {
    private int idade;

    public Pessoa() {
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public int getIdade() {
        return this.idade;
    }

    public boolean maioridade() {
        return this.idade >= 18;
    }
}
