package LuisFelipeSantos;

import java.util.Scanner;

public class LFS30 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS30 - Menu até escolher sair");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		int qualquer;

		System.out.println("*****MENU DE ESCOLHAS*****");
		System.out.println("Aperte '1' para contar uma piada");
		System.out.println("Aperte '2' para contar até 10");
		System.out.println("Aperte '3' para saber o número de PI");
		System.out.println("Aperte '0' para Sair");
		System.out.print("Digite: ");
		qualquer = entrada.nextInt();

		while (qualquer != 0) {

			if (qualquer == 1) {

				System.out.println("*****Por que o computador foi ao médico?  Porque ele estava com um vírus!*****");

				System.out.println("Aperte '1' para contar uma piada");
				System.out.println("Aperte '2' para contar até 10");
				System.out.println("Aperte '3' para saber o número de PI");
				System.out.println("Aperte '0' para Sair");
				System.out.print("Digite: ");
				qualquer = entrada.nextInt();
			} else if (qualquer == 2) {

				System.out.println("*****1, 2, 3, 4, 5, 6, 7, 8, 9, 10*****");

				System.out.println("Aperte '1' para contar uma piada");
				System.out.println("Aperte '2' para contar até 10");
				System.out.println("Aperte '3' para saber o número de PI");
				System.out.println("Aperte '0' para Sair");
				System.out.print("Digite: ");
				qualquer = entrada.nextInt();
			} else if (qualquer == 3) {

				System.out.println("*****PI é igual a 3,14!!*****");

				System.out.println("Aperte '1' para contar uma piada");
				System.out.println("Aperte '2' para contar até 10");
				System.out.println("Aperte '3' para saber o número de PI");
				System.out.println("Aperte '0' para Sair");
				System.out.print("Digite: ");
				qualquer = entrada.nextInt();
			}

		}

		System.out.println("");
		System.out.println("Saindo.....");

		entrada.close();
	}

}
