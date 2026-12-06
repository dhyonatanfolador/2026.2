package colege.algoritmos_programacao.trabalho_final.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import colege.algoritmos_programacao.trabalho_final.connection.ConnectionFactory;
import colege.algoritmos_programacao.trabalho_final.model.Filme;

// Aqui ficam os comandos SQL que mexem na tabela filme
// Feito com ajuda de IA, pelo mesmo motivo do MySQL.

// FilmeDAO implementa a interface DAO<Filme>, ou seja, escreve o código
// de cada método que a interface prometeu (por isso os @Override)
public class FilmeDAO implements DAO<Filme> {

	private Connection con = null;

	// Quando cria um FilmeDAO, já abre a conexão
	public FilmeDAO() {
		con = ConnectionFactory.getConnection();
	}

	// Procura um filme pelo ID
	public Optional<Filme> getbyID(long id) {
		Filme filme = null;

		try {
			String sql = "select * from filme where id=" + id;
			PreparedStatement stmt = con.prepareStatement(sql);
			ResultSet rs = stmt.executeQuery();

			// Se achou, passa os dados da linha pra um objeto Filme
			if (rs.next()) {
				filme = new Filme();
				filme.setId(rs.getInt("id"));
				filme.setTitulo(rs.getString("titulo"));
			}

		} catch (SQLException ex) {
			System.err.println("Erro" + ex);
			return Optional.empty();

		} finally {
			ConnectionFactory.closeConnection(con);
		}

		// Se não achou nada, volta vazio
		return Optional.ofNullable(filme);
	}

	// Pega todos os filmes da tabela e devolve numa lista
	@Override
	public List<Filme> getAll() {
		try {

			List<Filme> filmes =  new ArrayList<Filme>();

			PreparedStatement ps = con.prepareStatement("select * from filme");
			ResultSet rs = ps.executeQuery();

			// Cada linha do banco vira um Filme na lista
			while (rs.next()) {
				Filme f = new Filme();
				f.setId(rs.getInt("id"));
				f.setTitulo(rs.getString("titulo"));
				f.setGenero(rs.getString("genero"));
				f.setDuracao(rs.getInt("duracao"));

				filmes.add(f);
			}

			return filmes;

		} catch (SQLException ex) {
			System.err.println("Erro " + ex);
			return null;
		} finally {
			ConnectionFactory.closeConnection(con);
		}
	}

	// Salva um filme novo
	@Override
	public boolean save(Filme t) {
		PreparedStatement stmt = null;

		try {
			// Cada '?'' e adicionado nas linhas de baixo, na ordem que aparecem
			stmt = con.prepareStatement("INSERT INTO filme (titulo,genero,duracao) VALUES (?,?,?)");
			stmt.setString(1, t.getTitulo());
			stmt.setString(2, t.getGenero());
			stmt.setInt(3, t.getDuracao());

			stmt.executeUpdate();

			return true;

		} catch (SQLException ex) {
			System.err.println("Erro " + ex);
			return false;
		} finally {
			ConnectionFactory.closeConnection(con, stmt);
		}
	}

	// Muda os dados do filme que tem o ID
	@Override
	public boolean updatebyID(Filme t) {
		PreparedStatement stmt = null;

		try {
			stmt = con.prepareStatement("UPDATE filme SET titulo = ?,genero = ?, duracao = ? WHERE id = ?");
			stmt.setString(1, t.getTitulo());
			stmt.setString(2, t.getGenero());
			stmt.setInt(3, t.getDuracao());
			stmt.setInt(4, t.getId());

			stmt.executeUpdate();
			return true;

		} catch (SQLException ex) {
			System.err.println("Erro " + ex);
			return false;
		} finally {
			ConnectionFactory.closeConnection(con, stmt);

		}
	}

	// Apaga o filme que tem aquele ID
	@Override
	public boolean deletebyID(Filme t) {
		PreparedStatement stmt = null;

		try {
			stmt = con.prepareStatement("delete from filme where id = ?");
			stmt.setInt(1, t.getId());

			stmt.executeUpdate();

			return true;
		} catch (SQLException ex) {
			System.err.println("Erro excluindo dados no filme " + ex);
			return false;
		} finally {
			ConnectionFactory.closeConnection(con);

		}
	}
}