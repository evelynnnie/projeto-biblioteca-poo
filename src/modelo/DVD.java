package modelo;

public class DVD extends ItemAcervo{
	
	private int duracao;

	public DVD(int codigo, String titulo, int duracao) {
		super(codigo, titulo);
		this.duracao = duracao;
	}
	
	
	@Override
	public int prazoDias() {
		return 3;
	}


	public int getDuracao() {
		return duracao;
	}
	
	@Override
	public String toString() {
		return super.toString() + " | Duração: " + duracao + " | Prazo: " + prazoDias() + " dias";
	}

}
