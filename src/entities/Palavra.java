package entities;

import entities.enums.Categoria;

public class Palavra {
	private String texto;
	private Categoria categoria;
	
	public Palavra(String texto, Categoria categoria) {
		this.texto = texto.toUpperCase();
		this.categoria = categoria;
	}
	
	public Categoria getCategoria() {
		return categoria;
	}

	public String getTexto() {
		return texto;
	}

	public void setTexto(String texto) {
		this.texto = texto;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
	
	
	
}
