package poo_02;

public class ObjetosAviao {

	public static void main(String[] args) {
		Aviao aviao1 = new Aviao();
		Aviao aviao2 = new Aviao();
		Aviao aviao3 = new Aviao();
		Aviao aviao4 = new Aviao();

		// AVIÃO 01
		aviao1.setCapacidade("100 passageiros.");
		aviao1.setCor("Cinza escuro.");
		aviao1.setVelocidade("770km/h.");
		aviao1.setPeso("64 toneladas.");

		// AVIÃO 02
		aviao2.setCapacidade("150 passageiros.");
		aviao2.setCor("Branco.");
		aviao2.setVelocidade("790km/h.");
		aviao2.setPeso("70 toneladas.");

		// AVIÃO 03
		aviao3.setCapacidade("204 passageiros.");
		aviao3.setCor("Azul claro.");
		aviao3.setVelocidade("820km/h.");
		aviao3.setPeso("73 toneladas.");

		// AVIÃO 04
		aviao4.setCapacidade("280 passageiros.");
		aviao4.setCor("Preto.");
		aviao4.setVelocidade("850km/h.");
		aviao4.setPeso("85 toneladas.");

		System.out.println("-----AVIÃO 1-----");
		System.out.println(aviao1.getCapacidade());
		System.out.println(aviao1.getCor());
		System.out.println(aviao1.getVelocidade());
		System.out.println(aviao1.getPeso());
		System.out.println(aviao1.Voar());
		System.out.println(aviao1.Pousar());

		System.out.println("-----AVIÃO 2-----");
		System.out.println(aviao2.getCapacidade());
		System.out.println(aviao2.getCor());
		System.out.println(aviao2.getVelocidade());
		System.out.println(aviao2.getPeso());
		System.out.println(aviao2.Decolar());
		System.out.println(aviao2.Voar());

		System.out.println("-----AVIÃO 3-----");
		System.out.println(aviao3.getCapacidade());
		System.out.println(aviao3.getCor());
		System.out.println(aviao3.getVelocidade());
		System.out.println(aviao3.getPeso());
		System.out.println(aviao3.Voar());
		System.out.println(aviao3.Pousar());

		System.out.println("-----AVIÃO 4-----");
		System.out.println(aviao4.getCapacidade());
		System.out.println(aviao4.getCor());
		System.out.println(aviao4.getVelocidade());
		System.out.println(aviao4.getPeso());
		System.out.println(aviao4.Decolar());
		System.out.println(aviao4.Voar());

	}

}
