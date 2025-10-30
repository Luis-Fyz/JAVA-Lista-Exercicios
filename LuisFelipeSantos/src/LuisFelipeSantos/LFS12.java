package LuisFelipeSantos;

import java.util.Scanner;

public class LFS12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS12 - Tabuada de um número");
		System.out.println("****************************************");
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Digite algum número da tabuada que deseja: ");
			int n1 = entrada.nextInt();
			
		for(int tabuada = 1; tabuada <= 10; tabuada++) {
				
				System.out.println(n1+" x "+tabuada+" = "+(n1*tabuada));
		}
		
			
		
entrada.close();
	}

}
