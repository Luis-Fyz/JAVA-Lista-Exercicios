package LuisFelipeSantos;

import java.util.Scanner;

public class LFS22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS22 - Soma de números até digitar zero");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		int soma = 0;

		System.out.print("Digite números para somar: ");
		int ns = entrada.nextInt();

		while (ns != 0) {

			soma += ns;
			System.out.print("Digite outros número: ");
			ns = entrada.nextInt();
		}

		System.out.println("Sua soma foi: " + soma);

		entrada.close();	}

}
