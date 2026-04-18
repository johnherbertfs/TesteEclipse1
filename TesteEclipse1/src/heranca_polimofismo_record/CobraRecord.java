package heranca_polimofismo_record;

// records tem por definicao propriedades configuradas como final
// um record nao pode estender uma classe normal ou classe abstrata
// um record pode implementar uma interface
public record CobraRecord(String cor, int idade) {
	
	// poco ter multiplos construtores caso nao seja repassado todas as propriedades
	public CobraRecord(String cor) {
		this(cor, 0);
	}
	public CobraRecord(int idade) {
		this("COR DESCONHECIDA", idade);
	}
	
	public void getCor() {
		System.out.println(this.cor);
	}
	
	public void getIdade() {
		System.out.println(this.idade);
	}
	
	public void setCor(String cor) {
		// this.cor = cor; // nao e possivel no record pois ao criar o objeto fica imutavel
		// as propriedades dela ficam como 'final'
	}

}
