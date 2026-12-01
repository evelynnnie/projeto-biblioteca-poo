package modelo;

import java.util.ArrayList;
import java.util.List;

import excecoes.ItemIndisponivelException;
import excecoes.LimiteDeEmprestimosException;
import excecoes.NaoEncontradoException;

public class Biblioteca {

    private List<ItemAcervo> itens;
    private List<Usuario> usuarios;
    private List<Emprestimo> emprestimos;

    public Biblioteca() {
        this.itens = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
    }

    public void cadastrarItem(ItemAcervo item) {
        if (item == null) return;
        
        for(ItemAcervo i : itens) {
        	if(i.getCodigo() == item.getCodigo()) {
        		throw new RuntimeException("Já existe um item cadastrado com o código " + item.getCodigo() + "!");
        	}
        }
        this.itens.add(item);
    }

    public void cadastrarUsuario(Usuario usuario) {
        if (usuario == null) return;

        for (Usuario u : usuarios) {
            if (u.getMatricula() == usuario.getMatricula()) {
                throw new RuntimeException("Já existe um usuário cadastrado com a matrícula " + usuario.getMatricula() + "!");
            }
        }

        this.usuarios.add(usuario);
    }

    public ItemAcervo buscarItemPorCodigo(int codigo) {
        for (ItemAcervo item : itens) {
            if (item.getCodigo() == codigo) {
                return item;
            }
        }
        throw new NaoEncontradoException("Item com o código " + codigo + " não foi encontrado no acervo.");
    }

    public Usuario buscarUsuarioPorMatricula(int matricula) {
        for (Usuario u : usuarios) {
            if (u.getMatricula() == matricula) {
                return u;
            }
        }
        throw new NaoEncontradoException("Usuário com a matrícula " + matricula + " não foi encontrado.");
    }

    public void realizarEmprestimo(ItemAcervo item, Usuario usuario) {

        if (item == null) {
            throw new NaoEncontradoException("Item não encontrado no sistema!");
        }

        if (usuario == null) {
            throw new NaoEncontradoException("Usuário não encontrado no sistema!");
        }

        if (!item.isDisponivel()) {
            throw new ItemIndisponivelException("O item '" + item.getTitulo() + "' já está emprestado!");
        }

        int contadorEmprestimosUsuario = 0;
        for (Emprestimo e : this.emprestimos) {
            if (e.getUsuario().equals(usuario)) {
                contadorEmprestimosUsuario++;
            }
        }

        if (contadorEmprestimosUsuario >= usuario.getTipoUsuario().getLimiteEmprestimos()) {
            throw new LimiteDeEmprestimosException("O usuário " + usuario.getNome() +
                    " atingiu o limite máximo de " + usuario.getTipoUsuario().getLimiteEmprestimos() + " empréstimos.");
        }

        item.emprestar();
        Emprestimo novoEmprestimo = new Emprestimo(usuario, item);
        this.emprestimos.add(novoEmprestimo);
    }

    public void realizarDevolucao(ItemAcervo item) {
        if (item == null) {
            throw new NaoEncontradoException("Item inválido para devolução.");
        }

        Emprestimo emprestimoEncontrado = null;

        for (Emprestimo emp : emprestimos) {  
            if (emp.getItemAcervo().equals(item)) {
                emprestimoEncontrado = emp;
                break;
            }
        }

        if (emprestimoEncontrado != null) {
            item.devolver();
            this.emprestimos.remove(emprestimoEncontrado);
        } else {
            throw new NaoEncontradoException("Não há nenhum empréstimo ativo para o item: " + item.getTitulo());
        }
    }


    public List<ItemAcervo> getItens() {
        return new ArrayList<>(itens);
    }

    public List<Usuario> getUsuarios() {
        return new ArrayList<>(usuarios);
    }

    public List<Emprestimo> getEmprestimos() {
        return new ArrayList<>(emprestimos);
    }
}