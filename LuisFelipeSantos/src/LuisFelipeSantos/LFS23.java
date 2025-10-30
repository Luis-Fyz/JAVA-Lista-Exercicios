package LuisFelipeSantos;

import java.util.Scanner;

public class LFS23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS23 - Senha correta");
		System.out.println("****************************************");
		
		Scanner entrada = new Scanner(System.in);
		
		String senha;
	
		System.out.print("Informe sua senha: ");
			 senha = entrada.nextLine();
			
		while(!senha.equals("felipe123")) {
			System.out.print("Senha incorreta tente novamente: ");
			senha = entrada.nextLine();
		}
		System.out.println("Senha correta");
		
		entrada.close();
	}

}
