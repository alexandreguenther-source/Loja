package produto;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;
    public Produto(String nome, double preco, int quantidade) {

        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }
    
    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void addProduto(int quantidade){
        this.quantidade += quantidade;
    }
    public double totalEstoque(){
        return preco * quantidade;
    }
    public void removerProduto(int quantidade){
        if (quantidade <= this.quantidade){
            this.quantidade -= quantidade;
        }
    }
    public String toString(){
        return String.format("Nome: %s%nPreço: %.2f%nQuantidade: %d%nTotal: R$ %.2f ",nome,preco,quantidade,totalEstoque());
    }
    

    
    
}
