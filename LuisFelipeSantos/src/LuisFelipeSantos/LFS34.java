package LuisFelipeSantos;

import java.util.Scanner;

public class LFS34 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS34 - Pedir senha até acertar");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);

		int senha;

		System.out.print("Informe sua senha: ");
		senha = entrada.nextInt();
		
		if(senha == 1111) {	
		}else {
		
		do {
			System.out.print("Senha incorreta tente novamente: ");
			senha = entrada.nextInt();

		} while (senha != 1111);
		}

		System.out.println("Senha correta!!");

		entrada.close();
	}

}
