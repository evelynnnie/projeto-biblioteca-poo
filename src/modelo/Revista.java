package modelo;

public class Revista extends ItemAcervo{
	
	private int edicao;

	public Revista(int codigo, String titulo, int edicao) {
		super(codigo, titulo);
		this.edicao = edicao;
	}
	
	@Override
	public int prazoDias() {
		return 7;
	}
	
	
	public int getEdicao() {
		return edicao;
	}
	

	@Override
	public String toString() {
		return super.toString() + " | Edição: " + edicao + " | Prazo: " + prazoDias() + " dias";
	}
	
}
