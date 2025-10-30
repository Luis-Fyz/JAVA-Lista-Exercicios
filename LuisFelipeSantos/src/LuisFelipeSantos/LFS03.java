package LuisFelipeSantos;

import java.util.Scanner;

public class LFS03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS03 - Maior de dois números  ");
		System.out.println("****************************************");
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Digite um número: ");
		int n1 = entrada.nextInt();
		
		System.out.print("Digite outro número: ");
		int n2 = entrada.nextInt();
		
		if(n1 > n2) {
			System.out.println(n1+" é maior que "+n2);
		}else {
			System.out.println(n2+" é maior que "+n1);
		}
		
		
		entrada.close();
		
	}

}
