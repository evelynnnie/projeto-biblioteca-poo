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
            estaDisponivel = false;
            return true; 
        } else {
            return false; 
        }
    }
    
    public boolean devolver() {
        if (!estaDisponivel) {
            estaDisponivel = true;
            return true; 
        } else {
            return false; 
        }
    }
    
    
    public String getTitulo() {
        return titulo;
    }
    
    public int getCodigo() {
    	return codigo;
    }
    
    public boolean isDisponivel() {
        return estaDisponivel;
    }
	
    
    @Override
	public String toString() {
		return "Código: " + codigo + " | Título: " + titulo + " | Disponível: " + (estaDisponivel ? "Sim" : "Não");
	}
    
}
