import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileReader;
import javax.swing.JOptionPane;

class funcao{
    private String Nome;
    private final ArrayList<Funcionario> funcionarios = new ArrayList<>();
    private final ArrayList<Produto> produtos = new ArrayList<>();
    private final ArrayList<Fornecedor> fornecedores = new ArrayList<>();

    public funcao(String Nome){
        this.Nome = Nome;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String Nome) {
        this.Nome = Nome;
    }

    public ArrayList<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public ArrayList<Fornecedor> getFornecedores() {
        return fornecedores;
    }
    

    public void adicionar(Funcionario funcionario){
        funcionarios.add(funcionario);
    }

    public void adicionar(Produto produto){
        produtos.add(produto);
    }

    public void adicionar(Fornecedor fornecedor){
        fornecedores.add(fornecedor);
    }
    

    public void editar(Funcionario funcionario, String escolha, String valor){
        switch(escolha){
            case "Nome":
                funcionario.setNome(valor);
                break;

            case "BI":
                funcionario.setBI(valor);
                break;

            case "Salario":
                funcionario.setSalario(Integer.parseInt(valor));
                break;

            case "Funcao":
                funcionario.setFuncao(valor);
                break;
        }
    }

    public void editar(Produto produto, String escolha, String valor){
        switch(escolha){
            case "Nome":
                produto.setNome(valor);
                break;

            case "Preco":
                produto.setPreco(Integer.parseInt(valor));
                break;

            case "Quantidade":
                produto.setQuantidade(Integer.parseInt(valor));
                break;

            case "Tipo":
                produto.setTipo(valor);
                break;
        }
    }

    public void editar(Fornecedor fornecedor, String escolha, String valor){
        switch(escolha){
            case "Nome":
                fornecedor.setNome(valor);
                break;

            case "Produto":
                fornecedor.setProduto(valor);
                break;

            case "Telefone":
                fornecedor.setTelefone(valor);
                break;

            case "Localizacao":
                fornecedor.setLocalizacao(valor);
                break;
        }
    }
    
    
    public void deletar(Funcionario funcionario){
        funcionarios.remove(funcionario);
    }

    public void deletar(Produto produto){
        produtos.remove(produto);
    }

    public void deletar(Fornecedor fornecedor){
        fornecedores.remove(fornecedor);
    }
    
    
    public void salvarTudo(){
        lerTudo();
        salvarFuncionario();
        salvarProduto();
        salvarFornecedor();
    }
    
    public void salvarFuncionario(){
        try(BufferedWriter escrever = new BufferedWriter(new FileWriter("src/Funcionarios.txt"))) {

            for (Funcionario f : funcionarios){
                escrever.write(String.format("%s;%s;%d;%s\n",f.getNome(),f.getBI(),f.getSalario(),f.getFuncao()));
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Opha algo esta errado\nFalha ao salvar Funcionarios.","ERRO",JOptionPane.ERROR_MESSAGE);
            System.out.println(e.getMessage());
        }
    }
    
    public void salvarProduto(){
        try(BufferedWriter escrever = new BufferedWriter(new FileWriter("src/Produtos.txt"))) {

            for (Produto p : produtos){
                escrever.write(String.format("%s;%d;%d;%s\n",p.getNome(),p.getPreco(),p.getQuantidade(),p.getTipo()));
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Opha algo esta errado\nFalha ao salvar Produtos.","ERRO",JOptionPane.ERROR_MESSAGE);
            System.out.println(e.getMessage());
        }
    }
    
    public void salvarFornecedor(){
        try(BufferedWriter escrever = new BufferedWriter(new FileWriter("src/Fornecedores.txt"))) {

            for (Fornecedor f : fornecedores){
                escrever.write(String.format("%s;%s;%s;%s\n",f.getNome(),f.getTelefone(),f.getProduto(),f.getLocalizacao()));
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Opha algo esta errado\nFalha ao salvar Fronecedores.","ERRO",JOptionPane.ERROR_MESSAGE);
            System.out.println(e.getMessage());
        }
    }
    

    public  void lerTudo(){
        lerFuncionario();
        lerProduto();
        lerFornecedor();
    }
    
    public void lerFuncionario(){
        try (BufferedReader ler = new BufferedReader(new FileReader("src/Funcionarios.txt"))) {
            String lido = ler.readLine();

            while (lido != null){
                String[] separado = lido.trim().split(";");
                String nome = separado[0];
                String BI = separado[1];
                int salario = Integer.parseInt(separado[2]);
                String funcao = separado[3];

                funcionarios.add( new Funcionario(nome,BI,salario,funcao));

                lido = ler.readLine();
            }

        }catch (Exception e){
            JOptionPane.showMessageDialog(null,"Opha algo deu errado em salvar Funcionario.","ERRO",JOptionPane.ERROR_MESSAGE);
            System.out.println(e.getMessage());
        }
    }
    
    public void lerProduto(){
        try (BufferedReader ler = new BufferedReader(new FileReader("src/Produtos.txt"))) {
            String lido = ler.readLine();

            while (lido != null){
                String[] separado = lido.trim().split(";");
                String nome = separado[0];
                int preco = Integer.parseInt(separado[1]);
                int quantidade = Integer.parseInt(separado[2]);
                String tipo = separado[3];

                produtos.add( new Produto(nome,preco,quantidade,tipo));

                lido = ler.readLine();
            }

        }catch (Exception e){
            JOptionPane.showMessageDialog(null,"Opha algo deu errado em salvar Produto.","ERRO",JOptionPane.ERROR_MESSAGE);
            System.out.println(e.getMessage());
        }
    }
    
    public void lerFornecedor(){
        try (BufferedReader ler = new BufferedReader(new FileReader("src/Fornecedores.txt"))) {
            String lido = ler.readLine();

            while (lido != null){
                String[] separado = lido.trim().split(";");
                String nome = separado[0];
                String telefone = separado[1];
                String produto = separado[2];
                String localizacao = separado[3];

                fornecedores.add( new Fornecedor(nome,telefone,produto,localizacao));

                lido = ler.readLine();
            }

        }catch (Exception e){
            JOptionPane.showMessageDialog(null,"Opha algo deu errado em salvar Fornecedor.","ERRO",JOptionPane.ERROR_MESSAGE);
            System.out.println(e.getMessage());
        }
    }
    
}