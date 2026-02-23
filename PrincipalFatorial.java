package view;
import controller.FatorialController;

public class PrincipalFatorial {
	
	public static void main(String [] args) {
		
		FatorialController fc = new FatorialController();
		
		int resultado = fc.calcFatorial(5);
		
		System.out.println("O Fatorial é: " + resultado);
	}

}
