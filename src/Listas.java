import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Listas {
	public static void main(String[]args) {
		lista();
	}
	public static void lista() {
			Scanner scan = new Scanner(System.in);
			List<Dados>listaDados = new ArrayList<Dados>();
			List<Dados>listaGenero = new ArrayList<Dados>();
			List<Dados>listaNotas = new ArrayList<Dados>();
		
			System.out.println("Digite o nome do primeiro aluno");
			String snome = scan.next();
			
			System.out.println("Digite o genero do aluno");
			String sgenero = scan.next();
			if (sgenero.equalsIgnoreCase("f") || sgenero.equalsIgnoreCase("feminino")) {
				sgenero = "Feminino";
			}
			else if (sgenero.contentEquals("m")||sgenero.equalsIgnoreCase("masculino")) {
				sgenero = "Masculino";
			}
			else {
				System.out.println("Digite um valor valido");
			}
			
			System.out.println("Digite o curso que ele frequenta");
			String scurso = scan.next();
			
			System.out.println("Digite a nota do aluno");
			Double snota = scan.nextDouble();
			
				Dados a = new Dados(snome, sgenero, scurso, snota);
				Dados b = new Dados(snome, sgenero, scurso, snota);
				Dados c = new Dados(snome, sgenero, scurso, snota);
				Dados d = new Dados(snome, sgenero, scurso, snota);
				Dados e = new Dados(snome, sgenero, scurso, snota);
				Dados f = new Dados(snome, sgenero, scurso, snota);
				Dados g = new Dados(snome, sgenero, scurso, snota);
				Dados h = new Dados(snome, sgenero, scurso, snota);		
				
			listaDados.add(a);
			listaDados.add(b);
			listaDados.add(c);
			listaDados.add(d);
			listaDados.add(e);
			listaDados.add(f);
			listaDados.add(g);
			listaDados.add(h);
			
		System.out.println(listaDados);
	}
}
