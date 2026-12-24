package aulas.aula04ArrayListEArrayAplicado.ContaBancaria;

public class ContaBancaria {
	
	private int    idConta;
	private String agencia;
	private String numeroConta;
	private char   tipo;
	private double limiteCredito;
	private double saldo;
	
	public ContaBancaria(int idConta, String numeroConta, char tipo, double limiteCredito) {
		this.idConta 	   = idConta;
		this.numeroConta   = numeroConta;
		this.tipo 		   = tipo;
		this.limiteCredito = limiteCredito;
		this.saldo 		   = 0;
	}
	
	public boolean alteraLimite(double valor) {
		if(this.tipo != 'N' || this.tipo != 'E') {
			System.out.println("Selecione 'E' para Especial ou 'N' para Normal.");
			return false;
		}
		if(valor < 0) {
			System.out.println("Somente valor 0 ou maior.");
			return false;
		}
		if(this.tipo == 'E') {
			this.limiteCredito = valor;
			return true;
		}
		if(valor == 0) {
			this.limiteCredito = 0;
			this.tipo = 'N';
			return true;
		}
		return false;
	}
	
	public boolean alteraTipo(char tipo) {
		if(tipo != this.tipo) {
			if(tipo == 'N' && this.tipo == 'E') {
				this.tipo = 'N';
				this.limiteCredito = 0;
			}
			else if(tipo == 'E' && this.tipo == 'N') {
				this.tipo = 'E';
			}
			return true;
		}
		else {
			System.out.printf("O tipo de conta já é %s", tipo);
			return false;
		}
	}

	public void registraDeposito(double valor) {
		this.saldo += valor;
	}
	
	public boolean registraSaque(double valor) {
		
		if(this.tipo == 'N') {
			if(this.saldo >= valor) {
				this.saldo -= valor;
				return true;
			}
			if(this.saldo < valor){
				System.out.println("Somente saque igual ou menor ao saldo.");
				return false;
			}	
		}
		else if(this.tipo == 'E') {
			if(this.saldo > 0 && this.saldo <= valor){
				this.saldo -= valor;
				return true;
			}
			if (valor > 0 && this.saldo - valor >= -this.limiteCredito) {//limite de crédito é negativo
   				this.saldo -= valor;
    			return true;
			}
			else{
				System.out.println("Valor selecionado acima do limite de crédito. Escolha um valor menor.");
				return false;
			}
		}
		return false;
	}
	
	//Getter e Setter
	public int getIdConta() {
		return idConta;
	}

	public void setIdConta(int idConta) {
		this.idConta = idConta;
	}

	public String getAgencia() {
		return agencia;
	}

	public void setAgencia(String agencia) {
		this.agencia = agencia;
	}

	public String getNumeroConta() {
		return numeroConta;
	}

	public void setNumeroConta(String numeroConta) {
		this.numeroConta = numeroConta;
	}

	public char getTipo() {
		return tipo;
	}

	public void setTipo(char tipo) {
		this.tipo = tipo;
	}

	public double getLimiteCredito() {
		return limiteCredito;
	}

	public void setLimiteCredito(double limiteCredito) {
		this.limiteCredito = limiteCredito;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	
}
