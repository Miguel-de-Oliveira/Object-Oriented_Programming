package aulas.aula04ArrayListEArrayAplicado;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import aulas.aula03ConstrutorEEncapsulamento.TermometroDigital.TermometroDigital;

public class AppTermometroDigitalListaTeste {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		System.out.println("Teste com Lista\n");
		
		
		List<TermometroDigital> termometros = new ArrayList<>();

		termometros.add( new TermometroDigital("A-001", 'X') );

		termometros.add( new TermometroDigital("B-002", 'Y' ));
		
		termometros.add( new TermometroDigital("C-003", 'Z' ));
		
		termometros.add( new TermometroDigital("D-004", 'T' ));
		
		
		do {
			System.out.print("Número de série ou [ENTER] em branco para encerrar: ");
			String nrSerie = input.nextLine();
			if (nrSerie.trim().isEmpty()) {
				break;
			}
			System.out.print("Tipo: ");
			char tipo = input.next().charAt(0);

			termometros.add( new TermometroDigital(nrSerie, tipo));
			input.nextLine();
		} while(true);
		
		
		
		System.out.println("Quantidade de elementos na lista: " + termometros.size());			
		
		for (int i=0; i<termometros.size(); i++) {
			var verificarTemperatura = termometros.get(i).getTemperatura() == null ? 
										"Temperatura não digitada."                : 
										termometros.get(i).getTemperatura();
			System.out.println();
			System.out.println((i+1) + "º termômetro:");			
			System.out.println("Nr de série  : " + termometros.get(i).getNrSerie());			
			System.out.println("Tipo         : " + termometros.get(i).getTipo());			
			System.out.println("Temperatura  : " + verificarTemperatura);
			System.out.println("Diagnóstico  : " + termometros.get(i).getDiagnostico());		
		}
		input.close();
	}

}
