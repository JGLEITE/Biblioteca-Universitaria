package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import model.Emprestimo;
// Assumindo a existência de uma classe utilitária para conexão, chamada Conexao
// import util.Conexao; 

public class EmprestimoDAO {

    private static final double MULTA_POR_DIA = 1.0;

    public double calcularMulta(LocalDate dataPrevistaDevolucao) {
        if (dataPrevistaDevolucao == null || !LocalDate.now().isAfter(dataPrevistaDevolucao)) {
            return 0.0;
        }
        long diasAtraso = ChronoUnit.DAYS.between(dataPrevistaDevolucao, LocalDate.now());
        if (diasAtraso > 0) {
            return diasAtraso * MULTA_POR_DIA;
        }
        return 0.0;
    }

    public void adicionar(Emprestimo emp) {
        String sql = "INSERT INTO Emprestimo (id_usuario, id_livro, data_retirada, data_devolucao_prevista) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, emp.getIdUsuario());
            ps.setInt(2, emp.getIdLivro());
            ps.setDate(3, Date.valueOf(emp.getDataRetirada()));
            ps.setDate(4, Date.valueOf(emp.getDataDevolucaoPrevista()));
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List<Emprestimo> listar() {
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = "SELECT * FROM Emprestimo";
        try (Connection conn = Conexao.getConexao();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Emprestimo emp = new Emprestimo();
                emp.setId(rs.getInt("id"));
                emp.setIdUsuario(rs.getInt("id_usuario"));
                emp.setIdLivro(rs.getInt("id_livro"));
                emp.setDataRetirada(rs.getDate("data_retirada").toLocalDate());

                Date dataDevolucaoPrevistaDB = rs.getDate("data_devolucao_prevista");
                if (dataDevolucaoPrevistaDB != null) {
                    emp.setDataDevolucaoPrevista(dataDevolucaoPrevistaDB.toLocalDate());
                }

                Date dataDevolucaoRealDB = rs.getDate("data_devolucao_real");
                if (dataDevolucaoRealDB != null) {
                    emp.setDataDevolucaoReal(dataDevolucaoRealDB.toLocalDate());
                }

                emp.setMulta(rs.getDouble("multa"));
                emprestimos.add(emp);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return emprestimos;
    }

    public Emprestimo buscarPorId(int idEmprestimo) {
        Emprestimo emprestimo = null;
        String sql = "SELECT * FROM Emprestimo WHERE id = ?";
        try (Connection conn = Conexao.getConexao();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEmprestimo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    emprestimo = new Emprestimo();
                    emprestimo.setId(rs.getInt("id.emprestimo"));
                    emprestimo.setIdUsuario(rs.getInt("id_usuario"));
                    emprestimo.setIdLivro(rs.getInt("id_livro"));
                    emprestimo.setDataRetirada(rs.getDate("data_retirada").toLocalDate());

                    Date dataPrevistaDB = rs.getDate("data_devolucao_prevista");
                    if (dataPrevistaDB != null) {
                        emprestimo.setDataDevolucaoPrevista(dataPrevistaDB.toLocalDate());
                    }

                    Date dataRealDB = rs.getDate("data_devolucao_real");
                    if (dataRealDB != null) {
                        emprestimo.setDataDevolucaoReal(dataRealDB.toLocalDate());
                    }
                    emprestimo.setMulta(rs.getDouble("multa"));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return emprestimo;
    }

    public void excluir(int idEmprestimo) {
        String sql = "DELETE FROM Emprestimo WHERE id = ?";
        try (Connection conn = Conexao.getConexao();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEmprestimo);
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // EmprestimoDAO.java
    public void registrarDevolucao(int idEmprestimo, LocalDate dataDevolucaoReal) {
        // 1. Buscar o empréstimo para obter a data de devolução prevista
        Emprestimo emprestimo = buscarPorId(idEmprestimo);

        if (emprestimo != null) {
            // Calcula a multa com base na data prevista
            double multaFinal = calcularMulta(emprestimo.getDataDevolucaoPrevista());

            // 2. Atualizar o empréstimo no DB com a data de devolução real e a multa final
            String sql = "UPDATE Emprestimo SET data_devolucao_real = ?, multa = ? WHERE id = ?";
            try (Connection conn = Conexao.getConexao();
                    PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setDate(1, Date.valueOf(dataDevolucaoReal));
                ps.setDouble(2, multaFinal);
                ps.setInt(3, idEmprestimo);
                ps.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}