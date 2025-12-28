
package br.com.emerson.dao.Produto;


import br.com.emerson.dao.jdbc.ConnectionFactory;
import br.com.emerson.domain.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class ProdutoDAO implements IProdutoDAO {


	@Override
	public Integer cadastrar(Produto produto) throws Exception {
		Connection connection = null;
		PreparedStatement stm = null;

		try {
			connection = ConnectionFactory.getConnection();


			String sql = "INSERT INTO TB_PRODUTO (ID, CODIGO, NOME) VALUES (nextval('sq_produto'),?,?)";
			stm = connection.prepareStatement(sql);

			stm.setString(1, produto.getCodigo());
			stm.setString(2, produto.getNome());

			return stm.executeUpdate();
		} catch(Exception e) {
			throw e;
		} finally {
			if (stm != null && !stm.isClosed()) {
				stm.close();
			}
			if (connection != null && !connection.isClosed()) {
				connection.close();
			}
		}
	}

	@Override
	public Produto consultar(String codigo) throws Exception {
		Connection connection = null;
		PreparedStatement stm = null;
		ResultSet rs = null;
		Produto produto = null;
		try {
			connection = ConnectionFactory.getConnection();

			String sql = "select * from tb_produto where codigo = ?";
			stm = connection.prepareStatement(sql);

			stm.setString(1, codigo);

			rs = stm.executeQuery();

			if (rs.next()) {
				produto = new Produto();
				produto.setId(rs.getLong("id"));
				produto.setCodigo(rs.getString("codigo"));
				produto.setNome(rs.getString("nome"));
			}
			return produto;

		} catch(Exception e) {
			throw e;

		} finally {
			if (stm != null && !stm.isClosed()) {
				stm.close();
			}
			if (connection != null && !connection.isClosed()) {
				connection.close();
			}
		}
	}

	@Override
	public Integer excluir(Produto produto) throws Exception {
		Connection connection = null;
		PreparedStatement stm = null;

		try {
			connection = ConnectionFactory.getConnection();

			String sql = "DELETE FROM TB_PRODUTO WHERE CODIGO = ?";
			stm = connection.prepareStatement(sql);

			stm.setString(1, produto.getCodigo());

			return stm.executeUpdate();

		} catch(Exception e) {
			throw e;

		} finally {
			if (stm != null && !stm.isClosed()) {
				stm.close();
			}
			if (connection != null && !connection.isClosed()) {
				connection.close();
			}
		}
	}

	@Override
	public Integer atualizar(Produto produto) throws Exception {
		Connection connection = null;
		PreparedStatement stm = null;

		try {
			connection = ConnectionFactory.getConnection();

			String sql = getSqlUpdate();
			stm = connection.prepareStatement(sql);

			adicionarParametrosUpdate(stm, produto);
			return stm.executeUpdate();

		} catch(Exception e) {
			throw e;

		} finally {
			closeConnection(connection, stm, null);
		}
	}


	@Override
	public List<Produto> consultarTodos() throws Exception {
		Connection connection = null;
		PreparedStatement stm = null;
		ResultSet rs = null;
		List<Produto> list = new ArrayList<>();
		Produto produto = null;
		try {
			connection = ConnectionFactory.getConnection();

			String sql = getSqlSelectAll();
			stm = connection.prepareStatement(sql);

			rs = stm.executeQuery();

			while (rs.next()) {
				produto = new Produto();

				Long id = rs.getLong("ID");
				String nome = rs.getString("NOME");
				String cd = rs.getString("CODIGO");

				produto.setId(id);
				produto.setNome(nome);
				produto.setCodigo(cd);

				list.add(produto);
			}
		} catch(Exception e) {
			throw e;

		} finally {
			closeConnection(connection, stm, rs);
		}
		return list;
	}

	private String getSqlUpdate() {
		StringBuilder sb = new StringBuilder();
		sb.append("UPDATE TB_PRODUTO ");
		sb.append("SET NOME = ?, CODIGO = ? ");
		sb.append("WHERE ID = ?");
		return sb.toString();
	}

	private void adicionarParametrosUpdate(PreparedStatement stm, Produto produto) throws SQLException {
		stm.setString(1, produto.getNome());
		stm.setString(2, produto.getCodigo());
		stm.setLong(3, produto.getId());
	}

	private void closeConnection(Connection connection, PreparedStatement stm, ResultSet rs) {
		try {
			if (rs != null && !rs.isClosed()) {
				rs.close();
			}
			if (stm != null && !stm.isClosed()) {
				stm.close();
			}
			if (connection != null && !connection.isClosed()) {
				connection.close();
			}
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
	}

	private String getSqlSelectAll() {
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT * FROM TB_PRODUTO");
		return sb.toString();
	}
}
