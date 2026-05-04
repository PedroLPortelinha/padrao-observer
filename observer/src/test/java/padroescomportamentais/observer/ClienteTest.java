package padroescomportamentais.observer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void deveNotificarUmCliente() {
        Estoque estoque = new Estoque("Smartphone", 10);
        Cliente cliente = new Cliente("João");
        cliente.monitorarEstoque(estoque);
        estoque.atualizarDisponibilidade(5);

        assertEquals("João, o estoque de Smartphone foi atualizado para 5 unidade(s)",
                cliente.getUltimaNotificacao());
    }

    @Test
    void deveNotificarVariosClientes() {
        Estoque estoque = new Estoque("Smartphone", 10);
        Cliente cliente1 = new Cliente("João");
        Cliente cliente2 = new Cliente("Maria");
        cliente1.monitorarEstoque(estoque);
        cliente2.monitorarEstoque(estoque);
        estoque.atualizarDisponibilidade(3);

        assertEquals("João, o estoque de Smartphone foi atualizado para 3 unidade(s)",
                cliente1.getUltimaNotificacao());
        assertEquals("Maria, o estoque de Smartphone foi atualizado para 3 unidade(s)",
                cliente2.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarClienteNaoRegistrado() {
        Estoque estoque = new Estoque("Smartphone", 10);
        Cliente cliente = new Cliente("João");
        estoque.atualizarDisponibilidade(5);

        assertNull(cliente.getUltimaNotificacao());
    }

    @Test
    void deveNotificarApenasClienteDoEstoqueCorreto() {
        Estoque estoqueSmartphone = new Estoque("Smartphone", 10);
        Estoque estoqueTablet = new Estoque("Tablet", 20);
        Cliente cliente1 = new Cliente("João");
        Cliente cliente2 = new Cliente("Maria");
        cliente1.monitorarEstoque(estoqueSmartphone);
        cliente2.monitorarEstoque(estoqueTablet);
        estoqueSmartphone.atualizarDisponibilidade(2);

        assertEquals("João, o estoque de Smartphone foi atualizado para 2 unidade(s)",
                cliente1.getUltimaNotificacao());
        assertNull(cliente2.getUltimaNotificacao());
    }

    @Test
    void deveNotificarClienteMultiplasVezes() {
        Estoque estoque = new Estoque("Smartphone", 10);
        Cliente cliente = new Cliente("João");
        cliente.monitorarEstoque(estoque);
        estoque.atualizarDisponibilidade(5);
        estoque.atualizarDisponibilidade(0);

        assertEquals("João, o estoque de Smartphone foi atualizado para 0 unidade(s)",
                cliente.getUltimaNotificacao());
    }

}
