package dao;

import java.sql.Connection;
import java.sql.DriverManager; // Importação adicionada
import java.sql.SQLException;   // Importação adicionada

public class Conexao {

    // Constantes para a URL, Usuário e Senha do banco de dados
    private static final String URL = "jdbc:mysql://localhost:3306/biblioteca?useTimezone=true&serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String SENHA = "Batata.123"; // Sua senha!

    /**
     * Retorna uma conexão com o banco de dados MySQL.
     * Em caso de falha (driver não encontrado ou erro SQL), imprime a stack trace e retorna null.
     * @return Connection uma conexão ativa com o banco de dados, ou null em caso de erro.
     */
    public static Connection getConexao() {
        Connection conexao = null; // Inicializa a conexão como nula
        try {
            // Carrega a classe do driver JDBC do MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Tenta estabelecer a conexão com o banco de dados
            conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
            
            System.out.println("Conexão estabelecida com sucesso!"); // Mensagem de sucesso
            
        } catch (ClassNotFoundException e) {
            // Captura e trata a exceção se o driver não for encontrado
            System.err.println("Erro: Driver JDBC do MySQL não encontrado!");
            e.printStackTrace(); // Imprime o stack trace completo do erro
            
        } catch (SQLException e) {
            // Captura e trata exceções SQL que podem ocorrer durante a conexão
            System.err.println("Erro de conexão com o banco de dados!");
            System.err.println("Verifique a URL, usuário, senha ou o status do servidor MySQL.");
            e.printStackTrace(); // Imprime o stack trace completo do erro
        }
        return conexao; // Retorna a conexão (será null se houver erro)
    }
}
