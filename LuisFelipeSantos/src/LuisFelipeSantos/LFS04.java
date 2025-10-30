package LuisFelipeSantos;

import java.util.Scanner;

public class LFS04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS04 - Pode votar?  ");
		System.out.println("****************************************");
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Informe sua Idade: ");
			int idade = entrada.nextInt();
			
		if(idade <= 16) {
			System.out.println("Não pode votar");
		}else {
			System.out.println("Voto Obrigatório");
		}
		
		
		entrada.close();
	}

}
