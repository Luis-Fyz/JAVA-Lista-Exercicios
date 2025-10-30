package LuisFelipeSantos;

import java.util.Scanner;

public class LFS10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS10 -Ano Bissexto");
		System.out.println("****************************************");
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Informa o ano:");
			int ano = entrada.nextInt();
			
		if(ano % 4 == 0) {
			System.out.println("O ano é Bissexto");
		}else {
			System.out.println("O ano não é Bissexto");
		}
		
		
		entrada.close();
	}

}
