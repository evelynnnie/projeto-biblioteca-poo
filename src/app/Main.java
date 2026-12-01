package app;

import java.util.Scanner;
import modelo.Biblioteca;
import modelo.Livro;
import modelo.Revista;
import modelo.DVD;
import modelo.Usuario;
import modelo.TipoUsuario;
import modelo.ItemAcervo;
import modelo.Emprestimo; 

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.cadastrarItem(new Livro(1, "O Senhor dos Anéis", "J.R.R. Tolkien", "978-8533613379"));
        biblioteca.cadastrarItem(new Revista(2, "Revista SuperInteressante", 450));
        biblioteca.cadastrarItem(new DVD(3, "Interestelar", 169));

        Usuario aluno = new Usuario("Ana Silva", 101, TipoUsuario.ALUNO);
        Usuario professor = new Usuario("Carlos Souza", 202, TipoUsuario.PROFESSOR);
        biblioteca.cadastrarUsuario(aluno);
        biblioteca.cadastrarUsuario(professor);

        int opcao = -1;

        do {
            System.out.println("\n--- SISTEMA DE BIBLIOTECA ---");
            System.out.println("1. Cadastrar Livro");
            System.out.println("2. Cadastrar Revista");
            System.out.println("3. Cadastrar DVD");
            System.out.println("4. Cadastrar Usuário");
            System.out.println("5. Realizar Empréstimo");
            System.out.println("6. Realizar Devolução");
            System.out.println("7. Listar Acervo");
            System.out.println("8. Listar Empréstimos Ativos");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        System.out.print("Código: ");
                        int codL = Integer.parseInt(scanner.nextLine());
                        System.out.print("Título: ");
                        String titL = scanner.nextLine();
                        System.out.print("Autor: ");
                        String autor = scanner.nextLine();
                        System.out.print("ISBN: ");
                        String isbn = scanner.nextLine();

                        biblioteca.cadastrarItem(new Livro(codL, titL, autor, isbn));
                        System.out.println("Livro cadastrado com sucesso!");
                        break;

                    case 2:
                        System.out.print("Código: ");
                        int codR = Integer.parseInt(scanner.nextLine());
                        System.out.print("Título: ");
                        String titR = scanner.nextLine();
                        System.out.print("Edição: ");
                        int edicao = Integer.parseInt(scanner.nextLine());

                        biblioteca.cadastrarItem(new Revista(codR, titR, edicao));
                        System.out.println("Revista cadastrada com sucesso!");
                        break;

                    case 3:
                        System.out.print("Código: ");
                        int codD = Integer.parseInt(scanner.nextLine());
                        System.out.print("Título: ");
                        String titD = scanner.nextLine();
                        System.out.print("Duração (minutos): ");
                        int duracao = Integer.parseInt(scanner.nextLine());

                        biblioteca.cadastrarItem(new DVD(codD, titD, duracao));
                        System.out.println("DVD cadastrado com sucesso!");
                        break;

                    case 4:
                        System.out.print("Nome do Usuário: ");
                        String nome = scanner.nextLine();
                        System.out.print("Matrícula: ");
                        int matricula = Integer.parseInt(scanner.nextLine());
                        System.out.print("Perfil (1 - ALUNO, 2 - PROFESSOR): ");
                        int tipoOp = Integer.parseInt(scanner.nextLine());

                        TipoUsuario tipo = (tipoOp == 2) ? TipoUsuario.PROFESSOR : TipoUsuario.ALUNO;
                        biblioteca.cadastrarUsuario(new Usuario(nome, matricula, tipo));
                        System.out.println("Usuário cadastrado com sucesso!");
                        break;

                    case 5:
                        System.out.print("Matrícula do Usuário: ");
                        int matEmp = Integer.parseInt(scanner.nextLine());
                        System.out.print("Código do Item: ");
                        int codEmp = Integer.parseInt(scanner.nextLine());

                        Usuario uEmp = biblioteca.buscarUsuarioPorMatricula(matEmp);
                        ItemAcervo iEmp = biblioteca.buscarItemPorCodigo(codEmp);

                        biblioteca.realizarEmprestimo(iEmp, uEmp);
                        System.out.println("Empréstimo realizado com sucesso!");
                        break;

                    case 6:
                        System.out.print("Código do Item para Devolução: ");
                        int codDev = Integer.parseInt(scanner.nextLine());

                        ItemAcervo iDev = biblioteca.buscarItemPorCodigo(codDev);
                        biblioteca.realizarDevolucao(iDev);
                        System.out.println("Devolução realizada com sucesso!");
                        break;

                    case 7:
                        System.out.println("\n--- ACERVO DA BIBLIOTECA ---");
                        if (biblioteca.getItens().isEmpty()) {
                            System.out.println("Nenhum item cadastrado.");
                        } else {
                            for (ItemAcervo item : biblioteca.getItens()) {
                                System.out.println(item);
                            }
                        }
                        break;

                    case 8:
                        System.out.println("\n--- EMPRÉSTIMOS ATIVOS ---");
                        if (biblioteca.getEmprestimos().isEmpty()) {
                            System.out.println("Nenhum empréstimo ativo no momento.");
                        } else {
                            for (Emprestimo emp : biblioteca.getEmprestimos()) {
                                System.out.println(emp);
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Encerrando o sistema. Até logo!");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (NumberFormatException e) {
                System.out.println("[Erro de Entrada]: Por favor, digite um valor numérico válido.");
            } catch (RuntimeException e) {
                System.out.println("[Erro de Negócio]: " + e.getMessage());
            }

        } while (opcao != 0);

        scanner.close();
    }
}