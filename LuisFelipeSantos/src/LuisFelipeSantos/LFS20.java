package LuisFelipeSantos;

import java.util.Scanner;

public class LFS20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS20 - Números de Fibonacci(n termos)");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Digite quantos termos da sequência deseja ver: ");
		int n = entrada.nextInt();

		int primeiro = 0;
		int segundo = 1;
		System.out.println("");
		System.out.print("Sequência de Fibonacci com " + n + " termos: ");

		for (int i = 1; i <= n; i++) {
			System.out.print(primeiro + " ");
			int proximo = primeiro + segundo;
			primeiro = segundo;
			segundo = proximo;
		}

		entrada.close();
	}

}
