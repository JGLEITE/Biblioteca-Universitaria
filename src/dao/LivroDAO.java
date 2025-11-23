package dao;

import model.Livro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivroDAO {

    public void adicionar(Livro livro) {
        String sql = "INSERT INTO Livro (titulo, autor, ano_publicacao, categoria) VALUES (?, ?, ?, ?)"; // Tabela "Livro"
        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, livro.getTitulo());
            ps.setString(2, livro.getAutor());
            ps.setInt(3, livro.getAnoPublicacao());
            ps.setString(4, livro.getCategoria());
            ps.executeUpdate();

            // Preencher id gerado (opcional)
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    livro.setId(rs.getInt(1)); // O índice 1 se refere à primeira coluna gerada (id_livro)
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List<Livro> listar() {
        List<Livro> lista = new ArrayList<>();
        String sql = "SELECT id_livro, titulo, autor, ano_publicacao, categoria FROM Livro ORDER BY id_livro"; // Seleciona colunas corretas e ordena
        try (Connection conn = Conexao.getConexao();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Livro l = new Livro();
                l.setId(rs.getInt("id_livro")); // Coluna correta: id_livro
                l.setTitulo(rs.getString("titulo"));
                l.setAutor(rs.getString("autor"));
                l.setAnoPublicacao(rs.getInt("ano_publicacao"));
                l.setCategoria(rs.getString("categoria"));
                lista.add(l);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public Livro buscarPorId(int id) {
        String sql = "SELECT id_livro, titulo, autor, ano_publicacao, categoria FROM Livro WHERE id_livro = ?"; // Coluna correta: id_livro
        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Livro l = new Livro();
                    l.setId(rs.getInt("id_livro")); // Coluna correta: id_livro
                    l.setTitulo(rs.getString("titulo"));
                    l.setAutor(rs.getString("autor"));
                    l.setAnoPublicacao(rs.getInt("ano_publicacao"));
                    l.setCategoria(rs.getString("categoria"));
                    return l;
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public void atualizar(Livro livro) {
        String sql = "UPDATE Livro SET titulo = ?, autor = ?, ano_publicacao = ?, categoria = ? WHERE id_livro = ?"; // Coluna correta: id_livro
        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, livro.getTitulo());
            ps.setString(2, livro.getAutor());
            ps.setInt(3, livro.getAnoPublicacao());
            ps.setString(4, livro.getCategoria());
            ps.setInt(5, livro.getId());
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void excluir(int id) {
        String sql = "DELETE FROM Livro WHERE id_livro = ?"; // Coluna correta: id_livro
        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
