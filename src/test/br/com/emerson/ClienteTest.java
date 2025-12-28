
package br.com.emerson;


import br.com.emerson.dao.Cliente.ClienteDAO;
import br.com.emerson.dao.Cliente.IClienteDAO;
import br.com.emerson.domain.Cliente;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;


public class ClienteTest {

	private IClienteDAO clienteDAO;


	@Test
	public void cadastrarTest() throws Exception {
		IClienteDAO dao = new ClienteDAO();
		
		Cliente cliente = new Cliente();
		cliente.setCodigo("1");
		cliente.setNome("Emerson Willain");
		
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
	public void atualizarTest() throws Exception {
		clienteDAO = new ClienteDAO();

		Cliente cliente = new Cliente();
		cliente.setCodigo("1");
		cliente.setNome("Emerson Willian");
		Integer countCad = clienteDAO.cadastrar(cliente);
		assertTrue(countCad == 1);

		Cliente clienteBD = clienteDAO.consultar("1");
		assertNotNull(clienteBD);
		assertEquals(cliente.getCodigo(), clienteBD.getCodigo());
		assertEquals(cliente.getNome(), clienteBD.getNome());

		clienteBD.setCodigo("2");
		clienteBD.setNome("Outro nome");
		Integer countUpdate = clienteDAO.atualizar(clienteBD);
		assertTrue(countUpdate == 1);

		Cliente clienteBD1 = clienteDAO.consultar("1");
		assertNull(clienteBD1);

		Cliente clienteBD2 = clienteDAO.consultar("2");
		assertNotNull(clienteBD2);
		assertEquals(clienteBD.getId(), clienteBD2.getId());
		assertEquals(clienteBD.getCodigo(), clienteBD2.getCodigo());
		assertEquals(clienteBD.getNome(), clienteBD2.getNome());

		List<Cliente> list = clienteDAO.consultarTodos();
		for (Cliente cli : list) {
			clienteDAO.excluir(cli);
		}
	}
}
