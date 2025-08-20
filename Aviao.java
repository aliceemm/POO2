package poo_02;

public class Aviao {
	String capacidade;
	String cor;
	String velocidade;
	String peso;

	public String getCapacidade() {
		return capacidade;
	}

	public void setCapacidade(String capacidade) {
		this.capacidade = capacidade;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getVelocidade() {
		return velocidade;
	}

	public void setVelocidade(String velocidade) {
		this.velocidade = velocidade;
	}

	public String getPeso() {
		return peso;
	}

	public void setPeso(String peso) {
		this.peso = peso;
	}

	public String Decolar() {
		return "Decolando.";
	}

	public String Pousar() {
		return "Pousando.";
	}

	public String Voar() {
		return "Voando.";
	}

}
