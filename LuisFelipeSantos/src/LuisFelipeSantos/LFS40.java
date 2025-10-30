package LuisFelipeSantos;

import java.util.Scanner;

public class LFS40 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS40 - Ler números e mostrar o maior(até digitar negativo)");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		int numero;
		int maior = 0;

		System.out.println("Digite números positivos (ou um número negativo para parar):");

		numero = entrada.nextInt();

		while (numero >= 0) {
			if (numero > maior) {
				maior = numero;
			}

			System.out.print("Digite outro número (ou negativo para sair): ");
			numero = entrada.nextInt();
		}

		System.out.println("\nO maior número digitado foi: " + maior);

		entrada.close();

	}

}
