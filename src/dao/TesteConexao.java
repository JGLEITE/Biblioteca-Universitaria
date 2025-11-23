package dao;

public class TesteConexao {
    public static void main(String[] args) {
        if (Conexao.getConexao() != null) {
            System.out.println("✅ Conectado ao MySQL com sucesso!");
        } else {
            System.out.println("❌ Falha ao conectar.");
        }
    }
}
