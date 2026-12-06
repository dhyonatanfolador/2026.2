package colege.algoritmos_programacao.trabalho_final.model;

// Classe que representa um filme, com os mesmos dados da tabela do banco
// encapsulamento: Os atributos são privados e só mexemos neles pelo get e set

public class Filme {
	
	private int id;
	private String titulo;
	private String genero;
	private int duracao; // em minutos
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getGenero() {
		return genero;
	}
	public void setGenero(String genero) {
		this.genero = genero;
	}
	public int getDuracao() {
		return duracao;
	}
	public void setDuracao(int duracao) {
		this.duracao = duracao;
	}

}