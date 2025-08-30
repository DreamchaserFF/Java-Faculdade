public class Fatura {
    private String numero;
    private String descricao;
    private int quantidade;
    private double precoPorItem;

    public Fatura(String numero, String descricao, int quantidade, double precoPorItem) {
        this.numero = numero;
        this.descricao = descricao;
        this.quantidade = quantidade;
        this.precoPorItem = precoPorItem;
    }

    // getters
    public String getNumero() {
        return this.numero;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public int getQuantidade() {
        return this.quantidade;
    }

    public double getPreco() {
        return this.precoPorItem;
    }

    // setters
    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public void setPreco(double precoPorItem) {
        this.precoPorItem = precoPorItem;
    }

    // Metodo para calcular fatura
    public double getFatura() {
        double total = getQuantidade() * getPreco();
        if (total < 0) {
            return 0.0;
        } else {
            return total;
        }
    }
}
