package modelo;

public class Revista extends ItemAcervo{
	
	private int edicao;

	public Revista(int codigo, String titulo, int edicao) {
		super(codigo, titulo);
		this.edicao = edicao;
	}

	public int prazoDias() {
		return 7;
	}
	
}
