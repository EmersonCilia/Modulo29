
package br.com.emerson;

import br.com.emerson.dao.Produto.IProdutoDAO;
import br.com.emerson.dao.Produto.ProdutoDAO;
import br.com.emerson.domain.Produto;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;


public class ProdutoTest {

	private IProdutoDAO produtoDAO;


	@Test
	public void cadastrarTest() throws Exception {
		IProdutoDAO dao = new ProdutoDAO();
		
		Produto produto = new Produto();
		produto.setCodigo("1");
		produto.setNome("Banana");
		
		Integer qtd = dao.cadastrar(produto);
		assertTrue(qtd == 1);
		
		Produto produtoBD = dao.consultar(produto.getCodigo());
		assertNotNull(produtoBD);
		assertNotNull(produtoBD.getId());
		assertEquals(produto.getCodigo(), produtoBD.getCodigo());
		assertEquals(produto.getNome(), produtoBD.getNome());


		Integer qtdDel = dao.excluir(produtoBD);
		assertNotNull(qtdDel);

	}

	@Test
	public void atualizarTest() throws Exception {
		produtoDAO = new ProdutoDAO();

		Produto produto = new Produto();
		produto.setCodigo("1");
		produto.setNome("Banana");
		Integer countCad = produtoDAO.cadastrar(produto);
		assertTrue(countCad == 1);

		Produto produtoBD = produtoDAO.consultar("1");
		assertNotNull(produtoBD);
		assertEquals(produto.getCodigo(), produtoBD.getCodigo());
		assertEquals(produto.getNome(), produtoBD.getNome());

		produtoBD.setCodigo("2");
		produtoBD.setNome("Outro produto");
		Integer countUpdate = produtoDAO.atualizar(produtoBD);
		assertTrue(countUpdate == 1);

		Produto produtoBD1 = produtoDAO.consultar("1");
		assertNull(produtoBD1);

		Produto produtoBD2 = produtoDAO.consultar("2");
		assertNotNull(produtoBD2);
		assertEquals(produtoBD.getId(), produtoBD2.getId());
		assertEquals(produtoBD.getCodigo(), produtoBD2.getCodigo());
		assertEquals(produtoBD.getNome(), produtoBD2.getNome());

		List<Produto> list = produtoDAO.consultarTodos();
		for (Produto cli : list) {
			produtoDAO.excluir(cli);
		}
	}
}
