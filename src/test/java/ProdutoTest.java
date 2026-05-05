import dao.ProdutoDAO;
import dao.IProdutoDAO;
import domain.Produto;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.AssertJUnit.*;

public class ProdutoTest {

    @Test
    public void cadastrarTest() throws Exception {
        IProdutoDAO dao = new ProdutoDAO();

        Produto produto = new Produto();
        produto.setCodigo("01");
        produto.setNome("Notebook");
        produto.setPreco(3500.00);

        Integer qtd = dao.cadastrar(produto);
        assertTrue(qtd == 1);

        Produto produtoBD = dao.consultar(produto.getCodigo());
        assertNotNull(produtoBD);
        assertNotNull(produtoBD.getId());
        assertEquals(produto.getCodigo(), produtoBD.getCodigo());
        assertEquals(produto.getNome(), produtoBD.getNome());
        assertEquals(produto.getPreco(), produtoBD.getPreco());

        Integer qtdDel = dao.excluir(produtoBD);
        assertNotNull(qtdDel);
    }

    @Test
    public void buscarTodosTest() throws Exception {
        IProdutoDAO dao = new ProdutoDAO();

        Produto p1 = new Produto();
        p1.setCodigo("02");
        p1.setNome("Mouse");
        p1.setPreco(80.00);
        dao.cadastrar(p1);

        Produto p2 = new Produto();
        p2.setCodigo("03");
        p2.setNome("Teclado");
        p2.setPreco(150.00);
        dao.cadastrar(p2);

        List<Produto> lista = dao.buscarTodos();

        assertNotNull(lista);
        assertTrue(lista.size() >= 2);

        Produto produtoBD1 = dao.consultar(p1.getCodigo());
        Produto produtoBD2 = dao.consultar(p2.getCodigo());

        dao.excluir(produtoBD1);
        dao.excluir(produtoBD2);
    }

    @Test
    public void atualizarTest() throws Exception {
        IProdutoDAO dao = new ProdutoDAO();

        Produto produto = new Produto();
        produto.setCodigo("04");
        produto.setNome("Produto Antigo");
        produto.setPreco(100.00);
        dao.cadastrar(produto);

        Produto produtoBD = dao.consultar(produto.getCodigo());
        assertNotNull(produtoBD);

        produtoBD.setNome("Produto Atualizado");
        produtoBD.setPreco(200.00);

        Integer qtd = dao.atualizar(produtoBD);
        assertTrue(qtd == 1);

        Produto produtoAtualizado = dao.consultar(produto.getCodigo());
        assertEquals("Produto Atualizado", produtoAtualizado.getNome());
        assertEquals(Double.valueOf(200.00), produtoAtualizado.getPreco());

        dao.excluir(produtoAtualizado);
    }
}