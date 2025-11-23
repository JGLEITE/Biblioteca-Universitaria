import dao.EmprestimoDAO;
import dao.LivroDAO;
import dao.UsuarioDAO;
import model.Emprestimo;
import model.Livro;
import model.Usuario;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class MainFrame extends JFrame {
    private JTabbedPane abas;
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private LivroDAO livroDAO = new LivroDAO();
    private EmprestimoDAO emprestimoDAO = new EmprestimoDAO();

    public MainFrame() {
        setTitle("📚 Sistema de Biblioteca Universitária - UNIFOR");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        abas = new JTabbedPane();
        abas.add("Usuários", criarPainelUsuarios());
        abas.add("Livros", criarPainelLivros());
        abas.add("Empréstimos", criarPainelEmprestimos());

        add(abas);
        setVisible(true);
    }

    // ========== PAINEL DE USUÁRIOS ==========
    private JPanel criarPainelUsuarios() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(new Color(250, 250, 250));

        // Formulário
        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder("Cadastrar Usuário"));

        JTextField txtNome = new JTextField();
        JTextField txtMatricula = new JTextField();
        JTextField txtEmail = new JTextField();
        JButton btnSalvar = new JButton("Salvar Usuário");

        form.add(new JLabel("Nome:"));
        form.add(txtNome);
        form.add(new JLabel("Matrícula:"));
        form.add(txtMatricula);
        form.add(new JLabel("Email:"));
        form.add(txtEmail);
        form.add(new JLabel());
        form.add(btnSalvar);

        // Área de listagem
        JTextArea area = new JTextArea(12, 40);
        area.setEditable(false);
        JButton btnListar = new JButton("Listar Usuários");
        JButton btnExcluir = new JButton("Excluir Selecionado");

        JPanel botoes = new JPanel();
        botoes.add(btnListar);
        botoes.add(btnExcluir);

        painel.add(form, BorderLayout.NORTH);
        painel.add(new JScrollPane(area), BorderLayout.CENTER);
        painel.add(botoes, BorderLayout.SOUTH);

        // Ações
        btnSalvar.addActionListener(e -> {
            Usuario u = new Usuario(0, txtNome.getText(), txtMatricula.getText(), txtEmail.getText());
            usuarioDAO.adicionar(u);
            JOptionPane.showMessageDialog(this, "Usuário salvo!");
            txtNome.setText(""); // Limpa os campos
            txtMatricula.setText("");
            txtEmail.setText("");
        });

        btnListar.addActionListener(e -> {
            area.setText("");
            List<Usuario> usuarios = usuarioDAO.listar();
            for (Usuario u : usuarios)
                area.append(u.getId() + " - " + u.getNome() + " (" + u.getMatricula() + ")\n");
        });

        btnExcluir.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog(this, "Digite o ID do usuário para excluir:");
            if (idStr != null && !idStr.trim().isEmpty()) { // Adicionado verificação de vazio
                try {
                    int idExcluir = Integer.parseInt(idStr);
                    usuarioDAO.excluir(idExcluir);
                    JOptionPane.showMessageDialog(this, "Usuário removido!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "ID inválido. Digite um número.", "Erro",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        return painel;
    }

    // ========== PAINEL DE LIVROS ==========
    private JPanel criarPainelLivros() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(new Color(250, 250, 250));

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder("Cadastrar Livro"));

        JTextField txtTitulo = new JTextField();
        JTextField txtAutor = new JTextField();
        JTextField txtAno = new JTextField();
        JTextField txtCategoria = new JTextField();
        JButton btnSalvar = new JButton("Salvar Livro");

        form.add(new JLabel("Título:"));
        form.add(txtTitulo);
        form.add(new JLabel("Autor:"));
        form.add(txtAutor);
        form.add(new JLabel("Ano:"));
        form.add(txtAno);
        form.add(new JLabel("Categoria:"));
        form.add(txtCategoria);
        form.add(new JLabel());
        form.add(btnSalvar);

        JTextArea area = new JTextArea(12, 40);
        area.setEditable(false);
        JButton btnListar = new JButton("Listar Livros");
        JButton btnExcluir = new JButton("Excluir Selecionado");

        JPanel botoes = new JPanel();
        botoes.add(btnListar);
        botoes.add(btnExcluir);

        painel.add(form, BorderLayout.NORTH);
        painel.add(new JScrollPane(area), BorderLayout.CENTER);
        painel.add(botoes, BorderLayout.SOUTH);

        btnSalvar.addActionListener(e -> {
            try { // Adicionado tratamento de erro para NumberFormatException
                Livro l = new Livro(0, txtTitulo.getText(), txtAutor.getText(),
                        Integer.parseInt(txtAno.getText()), txtCategoria.getText());
                livroDAO.adicionar(l);
                JOptionPane.showMessageDialog(this, "Livro salvo!");
                txtTitulo.setText(""); // Limpa os campos
                txtAutor.setText("");
                txtAno.setText("");
                txtCategoria.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ano de publicação inválido. Digite um número.", "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        btnListar.addActionListener(e -> {
            area.setText("");
            List<Livro> livros = livroDAO.listar();
            for (Livro l : livros)
                area.append(l.getId() + " - " + l.getTitulo() + " (" + l.getAutor() + ")\n");
        });

        btnExcluir.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog(this, "Digite o ID do livro para excluir:");
            if (idStr != null && !idStr.trim().isEmpty()) { // Adicionado verificação de vazio
                try {
                    int idExcluir = Integer.parseInt(idStr);
                    livroDAO.excluir(idExcluir);
                    JOptionPane.showMessageDialog(this, "Livro removido!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "ID inválido. Digite um número.", "Erro",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        return painel;
    }

    // ========== PAINEL DE EMPRÉSTIMOS ==========
    private JPanel criarPainelEmprestimos() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(new Color(250, 250, 250));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Gerenciar Empréstimos"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField txtUsuarioId = new JTextField();
        JTextField txtLivroId = new JTextField();
        JTextField txtDataRetirada = new JTextField(LocalDate.now().toString());
        JTextField txtDataDevolucao = new JTextField();

        JButton btnRegistrar = new JButton("Registrar");
        JButton btnListar = new JButton("Listar Empréstimos");
        JButton btnDevolver = new JButton("Devolver Empréstimo");
        JButton btnExcluir = new JButton("Excluir Empréstimo");

        // Adicionando componentes ao painel de formulário
        gbc.gridx = 0; gbc.gridy = 0; form.add(new JLabel("ID Usuário:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; form.add(txtUsuarioId, gbc);
        gbc.gridx = 0; gbc.gridy = 1; form.add(new JLabel("ID Livro:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; form.add(txtLivroId, gbc);
        gbc.gridx = 0; gbc.gridy = 2; form.add(new JLabel("Data Retirada (AAAA-MM-DD):"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; form.add(txtDataRetirada, gbc);
        gbc.gridx = 0; gbc.gridy = 3; form.add(new JLabel("Data Devolução Prevista (AAAA-MM-DD):"), gbc);
        gbc.gridx = 1; gbc.gridy = 3; form.add(txtDataDevolucao, gbc);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2; form.add(btnRegistrar, gbc);
        
        JPanel botoesAcoes = new JPanel(new FlowLayout());
        botoesAcoes.add(btnListar);
        botoesAcoes.add(btnDevolver);
        botoesAcoes.add(btnExcluir);

        JTextArea area = new JTextArea(12, 40);
        area.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(area);

        painel.add(form, BorderLayout.NORTH);
        painel.add(scrollPane, BorderLayout.CENTER);
        painel.add(botoesAcoes, BorderLayout.SOUTH);

        btnRegistrar.addActionListener(e -> {
            try {
                int idUsuario = Integer.parseInt(txtUsuarioId.getText());
                int idLivro = Integer.parseInt(txtLivroId.getText());
                LocalDate dataRetirada = LocalDate.parse(formatarDataInput(txtDataRetirada.getText()));
                LocalDate dataDevolucaoPrevista = LocalDate.parse(formatarDataInput(txtDataDevolucao.getText()));
                
                Emprestimo emp = new Emprestimo();
                emp.setIdUsuario(idUsuario);
                emp.setIdLivro(idLivro);
                emp.setDataRetirada(dataRetirada);
                emp.setDataDevolucaoPrevista(dataDevolucaoPrevista);
                emp.setMulta(0);
                
                emprestimoDAO.adicionar(emp);
                JOptionPane.showMessageDialog(this, "Empréstimo registrado!");

                txtUsuarioId.setText("");
                txtLivroId.setText("");
                txtDataRetirada.setText(LocalDate.now().toString());
                txtDataDevolucao.setText("");
                btnListar.doClick();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Erro: ID de Usuário ou Livro inválido.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Erro: Formato de data inválido.", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnListar.addActionListener(e -> {
            area.setText("");
            List<Emprestimo> emps = emprestimoDAO.listar();
            for (Emprestimo em : emps) {
                try {
                    double multaAtual = 0.0;
                    if (em.getDataDevolucaoPrevista() != null) {
                        multaAtual = emprestimoDAO.calcularMulta(em.getDataDevolucaoPrevista());
                    }

                    area.append("ID: " + em.getId() + " | Usuário: " + em.getIdUsuario()
                            + " | Livro: " + em.getIdLivro()
                            + " | Retirada: " + em.getDataRetirada()
                            + " | Devolução Prevista: " + em.getDataDevolucaoPrevista()
                            + " | Devolução Real: " + (em.getDataDevolucaoReal() != null ? em.getDataDevolucaoReal() : "Pendente")
                            + " | Multa: R$" + String.format("%.2f", multaAtual) + "\n");
                } catch (Exception ex) {
                    area.append("Erro ao processar empréstimo com ID " + em.getId() + ": " + ex.getMessage() + "\n");
                    ex.printStackTrace();
                }
            }
        });
        
        btnDevolver.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog(this, "Digite o ID do empréstimo para devolver:");
            if (idStr != null && !idStr.trim().isEmpty()) {
                try {
                    int idEmprestimo = Integer.parseInt(idStr);
                    emprestimoDAO.registrarDevolucao(idEmprestimo, LocalDate.now());
                    JOptionPane.showMessageDialog(this, "Empréstimo devolvido e multa calculada!");
                    btnListar.doClick();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Erro: ID de Empréstimo inválido.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnExcluir.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog(this, "Digite o ID do empréstimo para excluir:");
            if (idStr != null && !idStr.trim().isEmpty()) {
                try {
                    int idExcluir = Integer.parseInt(idStr);
                    int confirm = JOptionPane.showConfirmDialog(this,
                            "Tem certeza que deseja excluir o empréstimo com ID " + idExcluir + "?",
                            "Confirmar Exclusão",
                            JOptionPane.YES_NO_OPTION);

                    if (confirm == JOptionPane.YES_OPTION) {
                        emprestimoDAO.excluir(idExcluir);
                        JOptionPane.showMessageDialog(this, "Empréstimo excluído!");
                        btnListar.doClick();
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Erro: ID de Empréstimo inválido.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        return painel;
    }

    // Método auxiliar para formatar a entrada de data (adiciona zeros à esquerda)
    private String formatarDataInput(String dataTexto) {
        String[] partes = dataTexto.split("-");
        if (partes.length == 3) {
            String ano = partes[0];
            String mes = partes[1].length() == 1 ? "0" + partes[1] : partes[1];
            String dia = partes[2].length() == 1 ? "0" + partes[2] : partes[2];
            return ano + "-" + mes + "-" + dia;
        }
        return dataTexto;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}
