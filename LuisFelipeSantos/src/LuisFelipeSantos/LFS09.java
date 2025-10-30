package LuisFelipeSantos;

import java.util.Scanner;

public class LFS09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS09 - Ordem Crescente (três números)");
		System.out.println("****************************************");
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Digite o 1° nr:");
			int n1 = entrada.nextInt();
			
		System.out.println("Digite o 2° nr:");
			int n2 = entrada.nextInt();
			
		System.out.println("Digite o 3° nr:");
			int n3 = entrada.nextInt();	
			
			 int menor, meio, maior;
			
			if (n1 <= n2 && n1 <= n3) { 
	            menor = n1;
	            if (n2 <= n3) {
	                meio = n2;
	                maior = n3;
	            } else {
	                meio = n3;
	                maior = n2;
	            }
	        } else if (n2 <= n1 && n2 <= n3) { 
	            menor = n2;
	            if (n1 <= n3) {
	                meio = n1;
	                maior = n3;
	            } else {
	                meio = n3;
	                maior = n1;
	            }
	        } else { // 
	            menor = n3;
	            if (n1 <= n2) {
	                meio = n1;
	                maior = n2;
	            } else {
	                meio = n2;
	                maior = n1;
	            }
	        }

	        System.out.println("Ordem crescente: " + menor + ", " + meio + ", " + maior);
			
			
		entrada.close();	
			
	}

}
