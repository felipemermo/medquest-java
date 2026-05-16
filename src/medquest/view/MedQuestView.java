package medquest.view;

import medquest.controller.MedQuestController;
import medquest.model.ProjetoMissao;
import medquest.model.Usuario;

import javax.swing.*;
import java.awt.*;

public class MedQuestView {
    private MedQuestController controller;
    private JFrame frame;
    private JTextArea output;

    public MedQuestView(MedQuestController controller) {
        this.controller = controller;
    }

    public void exibir() {
        frame = new JFrame("MedQuest - Sistema Gamificado de Gestão em Saúde");
        frame.setSize(900, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel painel = new JPanel(new BorderLayout());

        JLabel titulo = new JLabel("MedQuest - Gestão Gamificada de Treinamentos em Saúde", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        painel.add(titulo, BorderLayout.NORTH);

        output = new JTextArea();
        output.setEditable(false);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        painel.add(new JScrollPane(output), BorderLayout.CENTER);

        JPanel botoes = new JPanel(new GridLayout(2, 3, 10, 10));
        botoes.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JButton btnUsuario = new JButton("Cadastrar Usuário");
        JButton btnProjeto = new JButton("Cadastrar Projeto/Missão");
        JButton btnTarefa = new JButton("Cadastrar Tarefa");
        JButton btnConcluir = new JButton("Concluir Tarefa");
        JButton btnRelatorio = new JButton("Gerar Relatório");
        JButton btnLimpar = new JButton("Limpar Tela");

        botoes.add(btnUsuario);
        botoes.add(btnProjeto);
        botoes.add(btnTarefa);
        botoes.add(btnConcluir);
        botoes.add(btnRelatorio);
        botoes.add(btnLimpar);

        painel.add(botoes, BorderLayout.SOUTH);
        frame.add(painel);

        btnUsuario.addActionListener(e -> cadastrarUsuario());
        btnProjeto.addActionListener(e -> cadastrarProjeto());
        btnTarefa.addActionListener(e -> cadastrarTarefa());
        btnConcluir.addActionListener(e -> concluirTarefa());
        btnRelatorio.addActionListener(e -> mostrarRelatorio());
        btnLimpar.addActionListener(e -> output.setText(""));

        iniciarExemplos();
        mostrarRelatorio();

        frame.setVisible(true);
    }

    private void iniciarExemplos() {
        if (controller.getUsuarios().isEmpty()) {
            controller.cadastrarUsuario("Felipe Marques", "felipe@email.com", "Professor");
            controller.cadastrarUsuario("Aluno Exemplo", "aluno@email.com", "Aluno");
            controller.cadastrarProjeto("Missão: Educação em Saúde", "Atividades gamificadas para aprendizado em saúde.");
            controller.cadastrarTarefa(1, 2, "Responder quiz sobre segurança do paciente", "Atividade educativa inicial.", 20);
        }
    }

    private void cadastrarUsuario() {
        String nome = JOptionPane.showInputDialog(frame, "Nome do usuário:");
        if (nome == null || nome.isBlank()) return;

        String email = JOptionPane.showInputDialog(frame, "E-mail:");
        if (email == null || email.isBlank()) return;

        String[] perfis = {"Aluno", "Professor", "Administrador"};
        String perfil = (String) JOptionPane.showInputDialog(frame, "Perfil:", "Perfil do Usuário",
                JOptionPane.QUESTION_MESSAGE, null, perfis, perfis[0]);

        if (perfil == null) return;

        Usuario usuario = controller.cadastrarUsuario(nome, email, perfil);
        output.append("Usuário cadastrado: " + usuario + "\n");
    }

    private void cadastrarProjeto() {
        String nome = JOptionPane.showInputDialog(frame, "Nome do projeto/missão:");
        if (nome == null || nome.isBlank()) return;

        String descricao = JOptionPane.showInputDialog(frame, "Descrição:");
        if (descricao == null || descricao.isBlank()) return;

        ProjetoMissao projeto = controller.cadastrarProjeto(nome, descricao);
        output.append("Projeto cadastrado: " + projeto + "\n");
    }

    private void cadastrarTarefa() {
        try {
            String idProjetoStr = JOptionPane.showInputDialog(frame, "ID do projeto:");
            String idUsuarioStr = JOptionPane.showInputDialog(frame, "ID do usuário responsável:");
            String titulo = JOptionPane.showInputDialog(frame, "Título da tarefa:");
            String descricao = JOptionPane.showInputDialog(frame, "Descrição da tarefa:");
            String pontosStr = JOptionPane.showInputDialog(frame, "Pontuação da tarefa:");

            if (idProjetoStr == null || idUsuarioStr == null || titulo == null || descricao == null || pontosStr == null) return;

            int idProjeto = Integer.parseInt(idProjetoStr);
            int idUsuario = Integer.parseInt(idUsuarioStr);
            int pontos = Integer.parseInt(pontosStr);

            controller.cadastrarTarefa(idProjeto, idUsuario, titulo, descricao, pontos);
            output.append("Tarefa cadastrada com sucesso.\n");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Erro ao cadastrar tarefa: " + ex.getMessage());
        }
    }

    private void concluirTarefa() {
        try {
            String idTarefaStr = JOptionPane.showInputDialog(frame, "ID da tarefa a concluir:");
            if (idTarefaStr == null) return;

            int idTarefa = Integer.parseInt(idTarefaStr);
            controller.concluirTarefa(idTarefa);
            output.append("Tarefa concluída com sucesso. Pontuação registrada.\n");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Erro ao concluir tarefa: " + ex.getMessage());
        }
    }

    private void mostrarRelatorio() {
        output.setText(controller.gerarRelatorio());
    }
}
