package LuisFelipeSantos;

import java.util.Scanner;

public class LFS26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS26 - Números primos com while");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		System.out.println("Digite para verificar se o número é primo: ");
		int numero = entrada.nextInt();

		int i = 2;
		boolean primo = true;

		while (i < numero) {
			if (numero % i == 0) {
				primo = false;
				break;
			}
			i++;
		}

		if (numero <= 1) {
			System.out.println("Não é primo");
		} else if (primo) {
			System.out.println(numero + " é primo");
		} else {
			System.out.println(numero + " não é primo");
		}

		entrada.close();
	}

}
