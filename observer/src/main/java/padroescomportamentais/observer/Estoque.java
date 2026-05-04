package padroescomportamentais.observer;

import java.util.Observable;

public class Estoque extends Observable {

    private String nomeProduto;
    private int quantidade;

    public Estoque(String nomeProduto, int quantidade) {
        this.nomeProduto = nomeProduto;
        this.quantidade = quantidade;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void atualizarDisponibilidade(int novaQuantidade) {
        this.quantidade = novaQuantidade;
        setChanged();
        notifyObservers();
    }

    @Override
    public String toString() {
        return "Estoque{" +
                "nomeProduto='" + nomeProduto + '\'' +
                ", quantidade=" + quantidade +
                '}';
    }

}
