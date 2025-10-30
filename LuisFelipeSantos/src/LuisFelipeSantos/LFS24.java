package LuisFelipeSantos;

import java.util.Scanner;

public class LFS24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS24 - Verificar se um número é positivo");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		System.out.print("Digite números: ");
		int ns = entrada.nextInt();

		while (ns < 0) {
			System.out.println("Continue Digitando até um positivo... ");
			ns = entrada.nextInt();
		}
		System.out.println("Número positivo encontrado");

		entrada.close();
	}

}
