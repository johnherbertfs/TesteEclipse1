package interface_anonimo_lambda;

import java.util.ArrayList;
import java.util.Arrays;

public interface DiskMan {
	
	// enumeracao - acima criei outro enum pois tambem e possivel
	public enum Cor {PRETO, BRANCO, AZUL, VERDE, SEM_COR};
	public Cor cor = Cor.SEM_COR;
	
	
	// private String fabricante = "Sony"; // erro pois por definicao os metodos sao publicos na interface
	public String fabricante = "Sony do Brasil"; // nao esta explicito mas as propriedades sao final e static tambem
	public final static String numeroSerie = "0p9o9i8u7y6t5r4e3w213wq2";
	public final static String dataFabricacao = "Data fabricacao 17/06/1974";
	// Arrays.asList permite ja colocar os objetos durante o new
	public ArrayList<String> infoDM = new ArrayList<String>(Arrays.asList(fabricante, numeroSerie, dataFabricacao, cor.toString()));
	

	
	// interfaces nao podem ter contrutores
	/* public DiskMan() {
	} */
	
	
	// private void playMusic(); // erro pois por definicao os metodos sao publicos na interface
	// proteced void playMusic(); // erro pois por definicao os metodos sao publicos na interface
	public void playMusic();
	
	public void pauseMusic();
	
	public void stopMusic();
	
	public void infoFabricante();
	
	public void setCor(Cor cor);
	
	// metodo padrao que nao precisa ser implementado
	public default void desligarInatividade() {
		System.out.println("Desligando DiskMan por inatividade de uso...");
	};

}
