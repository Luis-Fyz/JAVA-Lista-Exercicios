package LuisFelipeSantos;

import java.util.Scanner;

public class LFS07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS07 - Triângulo válido ");
		System.out.println("****************************************");
		
	Scanner entrada = new Scanner(System.in);
	
		System.out.println("Digite o primeiro lado: ");
			int n1 = entrada.nextInt();
			
		System.out.println("Digite o segundo lado: ");
			int n2 = entrada.nextInt();
				
		System.out.println("Digite o terceiro lado: ");	
			int n3 = entrada.nextInt();
			
		if(n1+n2 > n3 && n1+n3 > n2 && n2+n3 > n1){
			System.out.println("Triângulo válido");
		}else {
			System.out.println("Triângulo não válido");
		}
		
		entrada.close();
		
	}

}
