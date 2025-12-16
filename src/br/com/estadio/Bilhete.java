package br.com.estadio;

public class Bilhete {
    private String setor;
    private int assento;
    private double preco;

    public Bilhete(String setor, int assento, double preco) {
        this.setor = setor;
        this.assento = assento;
        this.preco = preco;
    }

    @Override
    public String toString() {
        return "Bilhete{" +
                "setor='" + setor + '\'' +
                ", assento=" + assento +
                ", preco=" + preco +
                '}';
    }
}
