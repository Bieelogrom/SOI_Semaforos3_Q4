package model;

public class Piloto extends Thread {
	private String nome;
	private String escuderia;
	private double melhorTempo;
	
	public Piloto(String nome, String escuderia, double melhorTempo) {
		this.nome = nome;
		this.escuderia = escuderia;
		this.melhorTempo = melhorTempo;
	}
	
	@Override
	public void run() {
		
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getEscuderia() {
		return escuderia;
	}
	public void setEscuderia(String escuderia) {
		this.escuderia = escuderia;
	}
	public double getMelhorTempo() {
		return melhorTempo;
	}
	public void setMelhorTempo(double melhorTempo) {
		this.melhorTempo = melhorTempo;
	}
	
	
}
