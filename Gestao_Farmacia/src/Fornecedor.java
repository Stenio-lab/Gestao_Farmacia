class Fornecedor extends funcao {
    private String telefone;
    private String produto;
    private String localizacao;

    public Fornecedor(String nome, String telefone, String produto, String localizacao) {
        super(nome);
        this.telefone = telefone;
        this.produto = produto;
        this.localizacao = localizacao;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getProduto() {
        return produto;
    }

    public void setProduto(String produto) {
        this.produto = produto;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }
}