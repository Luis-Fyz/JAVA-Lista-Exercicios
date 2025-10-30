package LuisFelipeSantos;

import java.util.Scanner;

public class LFS29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS29 - Contar dígitos de um número");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		System.out.print("Digite um número: ");
		int n1 = entrada.nextInt();

		int digitos = 0;
		int copia = n1;

		if (copia == 0) {
			digitos = 1;
		} else {
			while (copia > 0) {
				copia = copia / 10;
				digitos++;
			}
		}
		System.out.println("O número " + n1 + " tem " + digitos + " dígitos");

		entrada.close();
	}

}
