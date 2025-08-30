public class Data {
    private int dia;
    private int mes;
    private int ano;
    private String[] meses = {
            "janeiro", "fevereiro", "março", "abril", "maio", "junho",
            "julho", "agosto", "setembro", "outubro", "novembro", "dezembro"
    };

    public Data(int dia, int mes, int ano) {
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    public int getDia() {
        return this.dia;
    }

    public int getMes() {
        return this.mes;
    }

    public int getAno() {
        return this.ano;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public void mostrarData() {
        System.out.println(getDia() + "/" + getMes() + "/" + getAno());
    }

    // Exemplo simples: dias até o mês (considerando 30 dias fixos)
    public int calcularDias(int mes) {
        return mes * 30;
    }

    // Versão que também mostra o nome do mês
    public void calcularDias(int mes, boolean mostrar) {
        int dias = mes * 30;
        String nomeMes = meses[mes - 1];
        System.out.println(nomeMes + " → " + dias + " dias");
    }
}
