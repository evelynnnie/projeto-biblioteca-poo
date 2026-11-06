package modelo;

import java.util.List;
import java.util.ArrayList;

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
		itens.add(item);
	}
	
	public void cadastrarUsuario(Usuario usuario) {
		usuarios.add(usuario);
	}
	
	public void realizarEmprestimo(ItemAcervo item, Usuario usuario) {
		
		if(item == null) {
			throw new NaoEncontradoException("Item não encontrado no sistema!");
		}
		
		if(!item.isEstaDisponivel()) {
			throw new ItemIndisponivelException("Esse item já está emprestado!");
		}
		
		int contadorEmprestimosUsuario = 0;
		for(Emprestimo e : this.emprestimos) {
			if(e.getUsuario().equals(usuario)) {
				contadorEmprestimosUsuario++;
			}
		}
		
		if(contadorEmprestimosUsuario >= usuario.getTipoUsuario().getLimiteEmprestimos()) {
			throw new LimiteDeEmprestimosException("Usuário atingiu o limite de emprestimos permitido.");
		}
		
		item.emprestar();
		Emprestimo novoEmprestimo = new Emprestimo(usuario, item);
		this.emprestimos.add(novoEmprestimo);
		
		System.out.println("Emprestimo realizado com sucesso");
		
	}
	
	public void realizarDevolucao(ItemAcervo item) {
		
		Emprestimo emprestimoEncontrado = null;
		
		for(Emprestimo emp : emprestimos) {		
			if(emp.getItemAcervo().equals(item)) {
				emprestimoEncontrado = emp;
				break;
			}
		}
		
		if(emprestimoEncontrado != null) {
			item.devolver();
			this.emprestimos.remove(emprestimoEncontrado);
			System.out.println("Devolução realizada com sucesso!");
		} else {
			throw new NaoEncontradoException("Não há nenhum empréstimo ativo para este item.");
		}
		
	}
	
}
