package heranca_polimofismo_record;

public class RunHeranca {
	
	public static void main(String[] args) {
		
		System.out.println("Primeiro teste com Java 2025");
		
			
			Cachorro dog1 = new Cachorro();
			dog1.andar();
			dog1.latir();
			Animal dog2 = dog1;
			dog2.andar(); // polimofismo
			dog1.parir();
			dog1.mamar();
			// dog2.latir(); // erro
			
			Gato cat1 = new Gato();
			cat1.andar();
			cat1.miar();
			Animal cat2 = cat1;
			cat2.andar(); // polimofismo
			//cat2.miar(); //
			
			Jacare j1 = new Jacare();
			j1.colocarOvos();
			j1.nadar();
			j1.rastejar();
			j1.comer();
			Animal j2 = j1;
			j2.comer(); // polimofismo
			
			// Cobra e um record
			CobraRecord c1 = new CobraRecord("verde", 9);
			c1.getCor(); c1.getIdade();

	}

}
