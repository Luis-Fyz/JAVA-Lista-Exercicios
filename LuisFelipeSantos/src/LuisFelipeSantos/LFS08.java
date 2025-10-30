package LuisFelipeSantos;

import java.util.Scanner;

public class LFS08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS08 - Login Simples ");
		System.out.println("****************************************");
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Informe sua senha: ");
			int n1 = entrada.nextInt();
			
		if(n1 == 123) {
			System.out.println("Senha correta!!");
		}else {
			System.out.println("Senha incorreta");
		}
		
		entrada.close();
		
	}

}
