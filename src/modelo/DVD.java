package modelo;

public class DVD extends ItemAcervo{
	
	private double duracao;

	public DVD(int codigo, String titulo, double duracao) {
		super(codigo, titulo);
		this.duracao = duracao;
	}
	
	public int prazoDias() {
		return 3;
	}

}
