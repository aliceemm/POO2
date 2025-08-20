package poo_02;

public class ObjetosAnimal {

	public static void main(String[] args) {
		Animal animal1 = new Animal();
		Animal animal2 = new Animal();
		Animal animal3 = new Animal();
		Animal animal4 = new Animal();
		Animal animal5 = new Animal();

		// ANIMAL 1
		animal1.setEspecie("Vaca.");
		animal1.setNome("Betina.");
		animal1.setNomecientifico("Bos Tauros.");
		animal1.setPeso("450kg.");

		// ANIMAL 2
		animal2.setEspecie("Cabrito.");
		animal2.setNome("Juca.");
		animal2.setNomecientifico("Capra aegagrus hircus.");
		animal2.setPeso("100Kg.");

		// ANIMAL 3
		animal3.setEspecie("Cachorro.");
		animal3.setNome("Bob.");
		animal3.setNomecientifico("Canis lupus familiaris.");
		animal3.setPeso("30Kg.");

		// ANIMAL 4
		animal4.setEspecie("Coelho.");
		animal4.setNome("Algodão.");
		animal4.setNomecientifico("Oryctolagus cuniculus.");
		animal4.setPeso("2,5Kg.");

		// ANIMAL 5
		animal5.setEspecie("Galinha.");
		animal5.setNome("Jade.");
		animal5.setNomecientifico("Gallus gallus domesticus.");
		animal5.setPeso("628g.");

		System.out.println("-----ANIMAL 1-----");
		System.out.println(animal1.getEspecie());
		System.out.println(animal1.getNome());
		System.out.println(animal1.getNomecientifico());
		System.out.println(animal1.getPeso());
		System.out.println(animal1.SeLocomover());
		System.out.println(animal1.Comer());

		System.out.println("-----ANIMAL 2-----");
		System.out.println(animal2.getEspecie());
		System.out.println(animal2.getNome());
		System.out.println(animal2.getNomecientifico());
		System.out.println(animal2.getPeso());
		System.out.println(animal2.Comer());
		System.out.println(animal2.Dormir());

		System.out.println("-----ANIMAL 3-----");
		System.out.println(animal3.getEspecie());
		System.out.println(animal3.getNome());
		System.out.println(animal3.getNomecientifico());
		System.out.println(animal3.getPeso());
		System.out.println(animal3.SeLocomover());
		System.out.println(animal3.BeberAgua());

		System.out.println("-----ANIMAL 4-----");
		System.out.println(animal4.getEspecie());
		System.out.println(animal4.getNome());
		System.out.println(animal4.getNomecientifico());
		System.out.println(animal4.getPeso());
		System.out.println(animal4.BeberAgua());
		System.out.println(animal4.Comer());

		System.out.println("-----ANIMAL 5-----");
		System.out.println(animal5.getEspecie());
		System.out.println(animal5.getNome());
		System.out.println(animal5.getNomecientifico());
		System.out.println(animal5.getPeso());
		System.out.println(animal5.SeLocomover());
		System.out.println(animal5.Dormir());

	}

}
