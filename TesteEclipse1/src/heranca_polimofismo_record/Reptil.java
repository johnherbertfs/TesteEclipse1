package heranca_polimofismo_record;

public sealed abstract class Reptil extends Animal permits Jacare {
	
	public void rastejar() {
		System.out.println("animal reptil rastejou!");
	}
	
	public void colocarOvos() {
		System.out.println("animal reptil colocou ovos!");
	}

}
