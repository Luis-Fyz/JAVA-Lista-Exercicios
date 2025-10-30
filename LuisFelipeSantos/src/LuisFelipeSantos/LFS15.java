package LuisFelipeSantos;

import java.util.Scanner;

public class LFS15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS15 - Fatorial de um número");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		System.out.print("Digite algum número para o fatorial: ");
		int n1 = entrada.nextInt();

		int somafatorial = 1;

		for (int fatorial = 1; fatorial <= n1; fatorial++) {
			somafatorial *= fatorial;
			System.out.println(somafatorial);
		}

		entrada.close();
	}
}
