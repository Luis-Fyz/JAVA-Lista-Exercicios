package LuisFelipeSantos;

import java.util.Scanner;

public class LFS01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS01 - Número positivo ou negativo");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		System.out.print("Digite um número: ");
		int n1 = entrada.nextInt();

		if (n1 < 0) {
			System.out.println("O número digitado é negativo!");
		} else if (n1 > 0) {
			System.out.println("O número digitado é positivo!");
		} else {
			System.out.println("O número digitado é neutro");
		}

		entrada.close();
	}

}
