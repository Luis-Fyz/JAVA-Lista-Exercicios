package LuisFelipeSantos;

import java.util.Scanner;

public class LFS25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS25 - Tabuada com while");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		System.out.print("Digite um número para a tabuada: ");
		int tabuada = entrada.nextInt();

		int contador = 1;
		int soma = 0;

		while (contador <= 10) {

			soma = tabuada * contador;
			System.out.println(tabuada + " x " + contador + " = " + soma);
			contador++;

		}

		entrada.close();
	}

}
