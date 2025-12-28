
package br.com.emerson.dao.Produto;

import br.com.emerson.domain.Produto;

import java.util.List;


public interface IProdutoDAO {

	
	public Integer cadastrar(Produto cliente) throws Exception;

	public Produto consultar(String codigo) throws Exception;

	public Integer excluir(Produto clienteBD) throws Exception;

	public Integer atualizar(Produto cliente) throws Exception;

	public List<Produto> consultarTodos() throws Exception;


}
