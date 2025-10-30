package LuisFelipeSantos;

import java.util.Scanner;

public class LFS27 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS27 - Quantidade de números ímpares digitados");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		int contador = 1;
		int impares = 0;

		while (contador <= 10) {
			System.out.print("Digite o " + contador + "° número: ");
			int n1 = entrada.nextInt();

			if (n1 % 2 != 0) {
				impares++;
			}
			contador++;
		}

		System.out.println("Os quantidade de números primos foram: " + impares);

		entrada.close();
	}

}
