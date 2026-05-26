package Prototype;

public class Prato
        implements PratoPrototype {

    private String nome;
    private double preco;

    public Prato(
            String nome,
            double preco
    ) {

        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public PratoPrototype clonar() {

        return new Prato(
                this.nome,
                this.preco
        );
    }
}