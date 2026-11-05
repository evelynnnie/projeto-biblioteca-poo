package modelo;

public abstract class ItemAcervo {
	
	private int codigo;
	private String titulo;
	private boolean estaDisponivel;
	
	public abstract int prazoDias();
	
	public ItemAcervo(int codigo, String titulo) {
		this.codigo = codigo;
		this.titulo = titulo;
		this.estaDisponivel = true;
	}

	public boolean emprestar() {
        if (estaDisponivel) {
            System.out.println("Item emprestado com sucesso!");
            estaDisponivel = false;
            return true; 
        } else {
            System.out.println("Item não está disponível para empréstimo.");
            return false; 
        }
    }
    
    public boolean devolver() {
        if (!estaDisponivel) {
            System.out.println("Item devolvido à biblioteca!");
            estaDisponivel = true;
            return true; 
        } else {
            System.out.println("O item já estava disponível (não estava emprestado).");
            return false; 
        }
    }
    
    public boolean isEstaDisponivel() {
        return estaDisponivel;
    }

    public String getTitulo() {
        return titulo;
    }
	
}
