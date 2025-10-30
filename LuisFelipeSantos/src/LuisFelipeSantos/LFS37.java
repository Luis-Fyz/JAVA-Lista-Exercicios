package LuisFelipeSantos;

import java.util.Scanner;

public class LFS37 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS37 - Soma até o número ser múltiplo de 10");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		int numeros;
		int soma = 0;

		System.out.print("Digite diferentes números: ");
		numeros = entrada.nextInt();
		if (numeros % 10 == 0) {
			soma += numeros;
		} else {

			do {
				System.out.println("Continue digitando... ");
				numeros = entrada.nextInt();
				soma += numeros;

			} while (numeros % 10 != 0);
		}
		System.out.println("Você digitou um multiplo de 10!!");
		System.out.println("Soma total dos números digitados é: " + soma);

		entrada.close();
	}

}
