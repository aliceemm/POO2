package poo_02;

public class Animal {
	String especie;
	String nome;
	String nomecientifico;
	String peso;

	public String getEspecie() {
		return especie;
	}

	public void setEspecie(String especie) {
		this.especie = especie;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getNomecientifico() {
		return nomecientifico;
	}

	public void setNomecientifico(String nomecientifico) {
		this.nomecientifico = nomecientifico;
	}

	public String getPeso() {
		return peso;
	}

	public void setPeso(String peso) {
		this.peso = peso;
	}

	public String Dormir() {
		return "Dormindo.";
	}

	public String Comer() {
		return "Comendo.";
	}

	public String SeLocomover() {
		return "Se locomovendo.";
	}

	public String BeberAgua() {
		return "Bebendo água.";
	}
}
