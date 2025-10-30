package LuisFelipeSantos;

import java.util.Scanner;

public class LFS39 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS39 - Validar números entre 1 e 5");
		System.out.println("****************************************");
		
		Scanner entrada = new Scanner(System.in);
		
		int numero;
		
		do {
		do {
			System.out.println("Digite números entre 1 e 5: ");
				numero = entrada.nextInt();

			
		} while (numero > 5);
		} while (numero < 1);
		
		System.out.println("Você digitou um número entre 1 a 5!!");
		
		entrada.close();
	}

}
