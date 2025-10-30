package LuisFelipeSantos;

import java.util.Scanner;

public class LFS02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS02 - Par ou Ímpar");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		System.out.print("Digite um número: ");
		int n1 = entrada.nextInt();

		if (n1 % 2 != 0) {
			System.out.println("O número digitado é Ímpar");
		} else {
			System.out.println("O número digitado é Par");
		}

		entrada.close();
	}

}
