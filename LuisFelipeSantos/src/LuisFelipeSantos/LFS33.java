package LuisFelipeSantos;

import java.util.Scanner;

public class LFS33 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS33 - Menu com opção de sair");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		int op;

		System.out.println("1 - Mensagem ou 2 - Sair");
		System.out.print("Digite: ");
		op = entrada.nextInt();

		do {
			System.out.println("");
			System.out.println("Você escolheu a mensagem!");
			System.out.println("1 - Mensagem ou 2 - Sair");
			System.out.print("Digite: ");
			op = entrada.nextInt();

		} while (op != 2);

		System.out.println("Saindo....");

		entrada.close();
	}

}
