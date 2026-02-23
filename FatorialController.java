//Crie uma função recursiva que exiba o resultado do fatorial de um número

package controller;

public class FatorialController {
	
	public FatorialController() {
		super();

	}
	
	public int calcFatorial(int n) {
		
		//CONDICAO DE PARADA QUANDO N FOR IGUAL OU MENOR QUE UM
		if (n <= 1) {
			return 1;
			
		} else {
			return n * calcFatorial(n-1);
		}
	}
}