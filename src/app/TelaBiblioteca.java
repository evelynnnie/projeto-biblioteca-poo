package app;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;

import modelo.Biblioteca;
import modelo.Livro;
import modelo.Revista;
import modelo.DVD;
import modelo.ItemAcervo;

public class TelaBiblioteca {

    private static Biblioteca biblioteca = new Biblioteca();
    private static JTextArea areaAcervo = new JTextArea();

    public static void main(String[] args) {
        biblioteca.cadastrarItem(new Livro(1, "O Senhor dos Anéis", "J.R.R. Tolkien", "978-8533613379"));
        biblioteca.cadastrarItem(new Revista(2, "Revista SuperInteressante", 450));
        biblioteca.cadastrarItem(new DVD(3, "Interestelar", 169));

        JFrame janela = new JFrame("Sistema de Biblioteca - Módulo Gráfico");
        janela.setSize(580, 520);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(new BorderLayout(10, 10));

        JPanel painelCampos = new JPanel(new GridLayout(5, 2, 6, 6));

        painelCampos.add(new JLabel(" Tipo de Item:"));
        JComboBox<String> comboTipo = new JComboBox<>(new String[]{"Livro", "Revista", "DVD"});
        painelCampos.add(comboTipo);

        painelCampos.add(new JLabel(" Código:"));
        JTextField campoCodigo = new JTextField();
        painelCampos.add(campoCodigo);

        painelCampos.add(new JLabel(" Título:"));
        JTextField campoTitulo = new JTextField();
        painelCampos.add(campoTitulo);

        JLabel labelExtra1 = new JLabel(" Autor:");
        JTextField campoExtra1 = new JTextField();
        painelCampos.add(labelExtra1);
        painelCampos.add(campoExtra1);

        JLabel labelExtra2 = new JLabel(" ISBN:");
        JTextField campoExtra2 = new JTextField();
        painelCampos.add(labelExtra2);
        painelCampos.add(campoExtra2);

        comboTipo.addActionListener(e -> {
            String tipoSelecionado = (String) comboTipo.getSelectedItem();
            if ("Livro".equals(tipoSelecionado)) {
                labelExtra1.setText(" Autor:");
                labelExtra1.setVisible(true);
                campoExtra1.setVisible(true);

                labelExtra2.setText(" ISBN:");
                labelExtra2.setVisible(true);
                campoExtra2.setVisible(true);
            } else if ("Revista".equals(tipoSelecionado)) {
                labelExtra1.setText(" Edição (Nº):");
                labelExtra1.setVisible(true);
                campoExtra1.setVisible(true);

                labelExtra2.setVisible(false);
                campoExtra2.setVisible(false);
            } else if ("DVD".equals(tipoSelecionado)) {
                labelExtra1.setText(" Duração (min):");
                labelExtra1.setVisible(true);
                campoExtra1.setVisible(true);

                labelExtra2.setVisible(false);
                campoExtra2.setVisible(false);
            }
            painelCampos.revalidate();
            painelCampos.repaint();
        });

        JPanel painelBotoes = new JPanel(new FlowLayout());
        JButton botaoCadastrar = new JButton("Cadastrar Item");
        JButton botaoListar = new JButton("Listar Acervo");

        painelBotoes.add(botaoCadastrar);
        painelBotoes.add(botaoListar);

        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.add(painelCampos, BorderLayout.CENTER);
        painelTopo.add(painelBotoes, BorderLayout.SOUTH);

        areaAcervo.setEditable(false);
        JScrollPane scrollAcervo = new JScrollPane(areaAcervo);

        botaoCadastrar.addActionListener(e -> {
            try {
                int codigo = Integer.parseInt(campoCodigo.getText().trim());
                String titulo = campoTitulo.getText().trim();
                String tipoSelecionado = (String) comboTipo.getSelectedItem();

                if (codigo < 0) {
                    JOptionPane.showMessageDialog(janela, "O código não pode ser negativo!");
                    return;
                }

                if (titulo.isEmpty()) {
                    JOptionPane.showMessageDialog(janela, "O título é obrigatório!");
                    return;
                }

                ItemAcervo novoItem = null;

                if ("Livro".equals(tipoSelecionado)) {
                    String autor = campoExtra1.getText().trim();
                    String isbn = campoExtra2.getText().trim();
                    if (autor.isEmpty() || isbn.isEmpty()) {
                        JOptionPane.showMessageDialog(janela, "Preencha Autor e ISBN para o Livro!");
                        return;
                    }
                    novoItem = new Livro(codigo, titulo, autor, isbn);

                } else if ("Revista".equals(tipoSelecionado)) {
                    int edicao = Integer.parseInt(campoExtra1.getText().trim());
                    if (edicao <= 0) {
                        JOptionPane.showMessageDialog(janela, "A edição deve ser maior que zero!");
                        return;
                    }
                    novoItem = new Revista(codigo, titulo, edicao);

                } else if ("DVD".equals(tipoSelecionado)) {
                    int duracao = Integer.parseInt(campoExtra1.getText().trim());
                    if (duracao <= 0) {
                        JOptionPane.showMessageDialog(janela, "A duração deve ser maior que zero!");
                        return;
                    }
                    novoItem = new DVD(codigo, titulo, duracao);
                }

                biblioteca.cadastrarItem(novoItem);

                campoCodigo.setText("");
                campoTitulo.setText("");
                campoExtra1.setText("");
                campoExtra2.setText("");

                JOptionPane.showMessageDialog(janela, tipoSelecionado + " cadastrado(a) com sucesso!");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(janela, "Código, Edição e Duração devem ser números inteiros válidos!");
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(janela, ex.getMessage());
            }
        });

        botaoListar.addActionListener(e -> {
            areaAcervo.setText("");
            if (biblioteca.getItens().isEmpty()) {
                areaAcervo.setText("Nenhum item cadastrado no acervo.");
            } else {
                for (ItemAcervo item : biblioteca.getItens()) {
                    areaAcervo.append(item.toString() + "\n"); 
                }
            }
        });

        janela.add(painelTopo, BorderLayout.NORTH);
        janela.add(scrollAcervo, BorderLayout.CENTER);

        janela.setVisible(true);
    }
}