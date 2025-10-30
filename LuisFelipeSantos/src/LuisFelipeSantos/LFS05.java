package LuisFelipeSantos;

import java.util.Scanner;

public class LFS05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS05 - Notas e Aprovações  ");
		System.out.println("****************************************");

//Notas: mínimo 6

		Scanner entrada = new Scanner(System.in);

		System.out.println("Digite sua nota para avaliar: ");
		int nota = entrada.nextInt();

		if (nota >= 6) {
			System.out.println("Meus parabéns você esta aprovado");
		} else {
			System.out.println("Infelizmente você esta reprovado");
		}

		entrada.close();

	}

}
