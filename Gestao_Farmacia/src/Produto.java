class Produto extends funcao {
    private int preco;
    private int quantidade;
    private String tipo;

    public Produto(String nome, int preco, int quantidade, String tipo) {
        super(nome);
        this.preco = preco;
        this.quantidade = quantidade;
        this.tipo = tipo;
    }

    public int getPreco() {
        return preco;
    }

    public void setPreco(int preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}