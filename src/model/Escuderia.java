package model;

import java.util.List;

public class Escuderia {
	private String nome;
	private List<Piloto> pilotos;
	
	public Escuderia(String nome, List<Piloto> pilotos) {
		this.nome = nome;
		this.pilotos = pilotos;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public List<Piloto> getPilotos() {
		return pilotos;
	}
	public void setPilotos(List<Piloto> pilotos) {
		this.pilotos = pilotos;
	}
	
	
}
