import dao.ClienteDAO;
import dao.IClienteDAO;
import domain.Cliente;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.AssertJUnit.*;

public class ClienteTest {

    @Test
    public void cadastrarTest() throws Exception {
        IClienteDAO dao = new ClienteDAO();

        Cliente cliente = new Cliente();
        cliente.setCodigo("01");
        cliente.setNome("Julia Oliveira");

        Integer qtd = dao.cadastrar(cliente);
        assertTrue(qtd == 1);

        Cliente clienteBD = dao.consultar(cliente.getCodigo());
        assertNotNull(clienteBD);
        assertNotNull(clienteBD.getId());
        assertEquals(cliente.getCodigo(), clienteBD.getCodigo());
        assertEquals(cliente.getNome(), clienteBD.getNome());

        Integer qtdDel = dao.excluir(clienteBD);
        assertNotNull(qtdDel);
    }

    @Test
    public void buscarTodosTest() throws Exception {
        IClienteDAO dao = new ClienteDAO();

        Cliente c1 = new Cliente();
        c1.setCodigo("02");
        c1.setNome("Cliente 1");
        dao.cadastrar(c1);

        Cliente c2 = new Cliente();
        c2.setCodigo("03");
        c2.setNome("Cliente 2");
        dao.cadastrar(c2);

        List<Cliente> lista = dao.buscarTodos();

        assertNotNull(lista);
        assertTrue(lista.size() >= 2);

        Cliente clienteBD1 = dao.consultar(c1.getCodigo());
        Cliente clienteBD2 = dao.consultar(c2.getCodigo());

        dao.excluir(clienteBD1);
        dao.excluir(clienteBD2);
    }

    @Test
    public void atualizarTest() throws Exception {
        IClienteDAO dao = new ClienteDAO();

        Cliente cliente = new Cliente();
        cliente.setCodigo("04");
        cliente.setNome("Nome Antigo");
        dao.cadastrar(cliente);

        Cliente clienteBD = dao.consultar(cliente.getCodigo());
        assertNotNull(clienteBD);

        clienteBD.setNome("Nome Atualizado");

        Integer qtd = dao.atualizar(clienteBD);
        assertTrue(qtd == 1);

        Cliente clienteAtualizado = dao.consultar(cliente.getCodigo());
        assertEquals("Nome Atualizado", clienteAtualizado.getNome());

        dao.excluir(clienteAtualizado);
    }
}