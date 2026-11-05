package modelo;

public class Livro extends ItemAcervo{

	private String autor;
	private String isbn;
	

	public Livro(int codigo, String titulo, String autor, String isbn) {
		super(codigo, titulo);
		this.autor = autor;
		this.isbn = isbn;
	}



	public int prazoDias() {
		return 14;
	}
	
}
