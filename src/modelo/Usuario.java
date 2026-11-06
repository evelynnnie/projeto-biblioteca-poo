package modelo;

public class Usuario {
	
	private String nome;
	private final int matricula;
	private final TipoUsuario tipoUsuario;
	
	public Usuario(String nome, int matricula, TipoUsuario tipoUsuario) {
		this.nome = nome;
		this.matricula = matricula;
		this.tipoUsuario = tipoUsuario;
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public int getMatricula() {
		return matricula;
	}
	
	public TipoUsuario getTipoUsuario() {
		return tipoUsuario;
	}

	@Override
	public String toString() {
		return "Matrícula: " + matricula + " | Nome: " + nome +
				" | Perfil: " + tipoUsuario + " (Limite: " + tipoUsuario.getLimiteEmprestimos() + " itens)";
	}

}
