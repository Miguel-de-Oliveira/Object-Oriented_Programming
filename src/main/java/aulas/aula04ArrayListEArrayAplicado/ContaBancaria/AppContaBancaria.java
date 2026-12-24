package aulas.aula04ArrayListEArrayAplicado.ContaBancaria;

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class AppContaBancaria {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		List<ContaBancaria> contas = new ArrayList<>();
			
		contas.add( new ContaBancaria(1, "1234", 'N', 100) );
		contas.add( new ContaBancaria(2, "4321", 'N', 10) );
		contas.add( new ContaBancaria(3, "1324", 'E', 200) );
		contas.add( new ContaBancaria(4, "2413", 'E', 300) );
			
//		for(int i=0; i<contas.size(); i++) {
//			System.out.println("\n"+(i+1) + "º Conta Bancária:");
//			System.out.println("Identificador: " + contas.get(i).getIdConta());
//			System.out.println("Agência      : " + contas.get(i).getAgencia());
//			System.out.println("Tipo de conta: " + (contas.get(i).getTipo() == 'N' ? "Normal" : "Especial"));
//			System.out.println("Saldo        : " + contas.get(i).getSaldo());
//		}
			
		
			
		//Pesquisar conta pelo id.
			do {
				System.out.println("Digite o id da conta ou [0] para sair: ");
				int id = input.nextInt();
				
				if(id == 0) {
					System.out.println("Você saiu do programa."); 
					break;
				}
				
				boolean contaEncontrada = false;
				
				for(ContaBancaria conta : contas) {
					if(id == conta.getIdConta()) {
						
						contaEncontrada = true;
						
						//Depósito
						System.out.println("Digite o valor que você quer depositar: ");
						double valorDeposito = input.nextDouble();
						conta.registraDeposito(valorDeposito);
						
						System.out.println("Identificador: " + conta.getIdConta()
										 + "\nSaldo      : R$" + conta.getSaldo() 
										 + "\n ---DEPÓSITO EFETUADO!---");


						//Saque	
						System.out.println("Digite o valor que queres sacar: ");
						double valorSaque = input.nextDouble();
						boolean saque = conta.registraSaque(valorSaque);

						if(saque){
							System.out.println("Identificador: " + conta.getIdConta()
										+ "\nSaldo       : " + conta.getSaldo()
										+ "\n ----SAQUE EFETUADO!---");
							break;
						}
						else{
							System.out.println("Saldo insuficiente!\n");
							break;
						}
		 
					}
					
				}
				if(!contaEncontrada) {System.out.println("Conta não cadastrada!");  }
				
			}while(true);
			
			input.close();
		
	}
	
}
