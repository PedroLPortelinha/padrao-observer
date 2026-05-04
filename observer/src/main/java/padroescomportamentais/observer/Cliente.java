package padroescomportamentais.observer;

import java.util.Observable;
import java.util.Observer;

public class Cliente implements Observer {

    private String nome;
    private String ultimaNotificacao;

    public Cliente(String nome) {
        this.nome = nome;
    }

    public String getUltimaNotificacao() {
        return this.ultimaNotificacao;
    }

    public void monitorarEstoque(Estoque estoque) {
        estoque.addObserver(this);
    }

    public void update(Observable estoque, Object arg) {
        Estoque e = (Estoque) estoque;
        this.ultimaNotificacao = this.nome + ", o estoque de " + e.getNomeProduto()
                + " foi atualizado para " + e.getQuantidade() + " unidade(s)";
    }

}
