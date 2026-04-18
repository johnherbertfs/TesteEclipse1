package heranca_polimofismo_record;

public sealed abstract class Animal permits Mamifero, Reptil {
	
	public void andar() {
		System.out.println("animal andou!");
	}

	public void comer() {
		System.out.println("animal comeu!");
	}
	
	
	
}
