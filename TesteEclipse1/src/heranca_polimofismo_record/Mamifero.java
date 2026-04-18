package heranca_polimofismo_record;

public sealed abstract class Mamifero extends Animal permits Cachorro, Gato {
	
	public void parir() {
		System.out.println("animal mamifero pariu!");
	}
	
	public void mamar() {
		System.out.println("animal mamifero mamou!");
	}

}
