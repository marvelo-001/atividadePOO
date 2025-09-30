package aula.poo.aula1;

public class ItemPedido { // o ItemPedido esta associado a Pedido

    private int quantidade;
    private Produto produto;

    public ItemPedido(Produto produto, int quantidade) {
        this.quantidade = quantidade;
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Produto getProduto() {
        return produto;
    }
    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    double getSubtotal() {
        return produto.getPreco() * quantidade;
    }

    public void adicionarItem(Produto produto, int quantidade){
        this.produto = produto;
        this.quantidade = quantidade;
    }
}
