package LuisFelipeSantos;

import java.util.Scanner;

public class LFS19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS19 - Verificar se um número é primo");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		System.out.println("Digite um número: ");
		int numero = entrada.nextInt();

		boolean primo = true;

		if (numero <= 1) {
			primo = false;
		} else {

			for (int i = 2; i < numero; i++) {
				if (numero % i == 0) {
					primo = false;
					break;
				}
			}
		}

		if (primo) {
			System.out.println(numero + " é um número primo.");
		} else {
			System.out.println(numero + " não é um número primo.");
		}

		entrada.close();
	}
}
