package streams_e_colletctions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;


public class RunStreamGe {

	public static void main(String[] args) {

		List<String> teclas = Arrays.asList("Alt Gr", "Prt Sys", "Scroll Lock", "Pause Break", "Insert");
		List<String> teclasFiltradas = teclas.stream().filter(nome -> nome.startsWith("P")).toList();
		System.out.println(teclasFiltradas);
		List<String> teclasMaiusculas = teclas.stream().map(nome -> nome.toUpperCase()).toList();
		System.out.println(teclasMaiusculas);
		
		var value = Stream.of("Maria", "Joao", "Jose").filter(name -> name.startsWith("J")).limit(5).toList();
		System.out.println(value);
		System.out.println(value.getClass().toString());
		
		var nums = Stream.of(1, 2, 3, 3, 3, 4, 5, 5, 6, 7, 8, 9, 9, 9, 9, 0, 0).distinct().toList();
		System.out.println(nums);
		System.out.println(nums.getClass().toString());
		
		List<Integer> nums2 = List.of(4, 5, 7, 7);
		//List<Integer> nums3 =  nums2.stream().distinct();
		//System.out.println(nums2);
		

	}

}
