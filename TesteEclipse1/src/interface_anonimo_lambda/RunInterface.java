package interface_anonimo_lambda;

import java.util.ArrayList;

import interface_anonimo_lambda.DiskMan.Cor;


public class RunInterface {
	
	public static void main(String[] args) {
		
		String teste = "Variavel com conteude de teste apenas para impressao";
		System.out.println("Primeiro teste com Java 2025");
		
		// ele vai deixar imprimir sem problemas
		System.out.println("Imprimindo propriedade de uma interface que nao implementei: " + DiskMan.fabricante);
		
		
		// uma interface pode nao ser apenas implementada mas tambem instanciada como classe anonima
		// e uma classe temporaria que so existe naquele momento onde esta sendo definido no codigo
		// o objeto vai ser criado quando a execucao chegar no ponto da definicao da classe anonima
		// CLASSE TEMPORARIA
		DiskMan meuDM = new DiskMan() {
			
			//public ArrayList<String> memoriaMusicasTocadas = new ArrayList<String>();
			
			
			@Override
			public void stopMusic() {
				System.out.println("Parando musica...");
				
			}
			
			@Override
			public void playMusic() {
				System.out.println("Tocando musica...");
				
			}
			
			@Override
			public void pauseMusic() {
				System.out.println("Musica pausada!");
				
			}
			
			public void infoFabricante() {
				//System.out.println(this.infoDM);
				this.infoDM.forEach(info -> System.out.println(info));
			}
			
			public void setCor(Cor cor) {
				//this.cor = cor;
			}
		};
		// FIM CLASSE TEMPORARIA
		
		
		
		meuDM.playMusic();
		meuDM.pauseMusic();
		meuDM.stopMusic();
		meuDM.setCor(Cor.AZUL);
		meuDM.infoFabricante();
		meuDM.desligarInatividade();
		
		System.out.println(meuDM.fabricante);
		System.out.println(meuDM.numeroSerie);

		// o objeto criado nao tem classe como e possivel a comparacao abaixo
		System.out.println("Imprimindo a classe do objeto 'teste':  " + teste.getClass().getName());
		System.out.println("Imprimindo a classe do objeto 'meuDM':  " + meuDM.getClass().getName());

	}

}
