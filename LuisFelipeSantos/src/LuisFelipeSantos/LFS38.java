package LuisFelipeSantos;

import java.util.Scanner;

public class LFS38 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS38 - Confirmar saída com 's'");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		String qualquer = "";

		do {
			System.out.println("*****MENU DE ESCOLHAS*****");
			System.out.println("Aperte '1' para uma mensagem");
			System.out.println("Aperte 's' para Sair");
			System.out.print("Digite: ");

			qualquer = entrada.nextLine();

			if (qualquer.equals("1")) {
				System.out.println("");
				System.out.println("Você escolheu a mensagem!");
				System.out.println("");
			} 

		} while (!qualquer.equals("s"));

		System.out.println("Saindo.....");

		entrada.close();
	}

}
