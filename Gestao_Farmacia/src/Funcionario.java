class Funcionario extends funcao {
    private String BI;
    private int salario;
    private String funcao;

    public Funcionario(String nome, String BI, int salario, String funcao) {
        super(nome);
        this.BI = BI;
        this.salario = salario;
        this.funcao = funcao;
    }

    public String getBI() {
        return BI;
    }

    public void setBI(String bI) {
        BI = bI;
    }

    public int getSalario() {
        return salario;
    }

    public void setSalario(int salario) {
        this.salario = salario;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }
}