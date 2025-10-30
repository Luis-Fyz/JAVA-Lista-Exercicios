package LuisFelipeSantos;
import java.util.Scanner;

public class LFS32 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS32 - Tabuada de um número");
		System.out.println("****************************************");
		
		Scanner entrada = new Scanner(System.in);
		int tabuada, soma, contador = 1;
		
		System.out.println("Digite um número para a tabuada: ");
		tabuada = entrada.nextInt();
		
		do {
				soma = tabuada*contador;
			System.out.println(tabuada+" x "+contador+" = "+soma);
			contador++;
		}while(contador <= 10);
		
		
		entrada.close();
	}

}
