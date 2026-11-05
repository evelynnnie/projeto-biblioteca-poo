package modelo;

import java.time.LocalDate;

public class Emprestimo {
	
	private Usuario usuario;
	private ItemAcervo itemAcervo;
	private LocalDate dataRetirada;
	private LocalDate dataPrevista;
	
	public Emprestimo(Usuario usuario, ItemAcervo itemAcervo) {
		this.usuario = usuario;
		this.itemAcervo = itemAcervo;
		this.dataRetirada = LocalDate.now();
		this.dataPrevista = LocalDate.now().plusDays(itemAcervo.prazoDias());
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public ItemAcervo getItemAcervo() {
		return itemAcervo;
	}

	public LocalDate getDataRetirada() {
		return dataRetirada;
	}

	public LocalDate getDataPrevista() {
		return dataPrevista;
	}
	
	

}
