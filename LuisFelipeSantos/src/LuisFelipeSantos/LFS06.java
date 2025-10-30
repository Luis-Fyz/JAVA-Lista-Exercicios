package LuisFelipeSantos;

import java.util.Scanner;

public class LFS06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS06 - Múltiplo de 3 e/ ou 5 ");
		System.out.println("****************************************");
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Informe um número: ");
			int n1 = entrada.nextInt();
		
		boolean mult3 = (n1 % 3 == 0);
		boolean mult5 = (n1 % 5 == 0);
	
				
		if(mult3 && mult5) {
			System.out.println("O número é multiplo de 3 e 5");
		}else if(mult5) {
			System.out.println("O número é multiplo de 5");
		}else if(mult3){
			System.out.println("O número é multiplo de 3");
		}else {
			System.out.println("O número não é multiplo de nenhum");
		}
		
		
		entrada.close();
	}

}
