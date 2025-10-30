package LuisFelipeSantos;

import java.util.Scanner;

public class LFS35 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS35 - Número positivo obrigatório");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		int nq;

		System.out.println("Informe um número: ");
		nq = entrada.nextInt();
		if (nq > 0) {
		} else {
			
			do {
				System.out.println("Número errado tente novamente: ");
				nq = entrada.nextInt();

			} while (nq < 0);
		}
		
		System.out.println("Número positivo encontrado!");

		entrada.close();
	}

}
