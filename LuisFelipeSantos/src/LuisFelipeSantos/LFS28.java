package LuisFelipeSantos;

public class LFS28 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("* Aluno: Luís Felipe Santos - RA 0023888");
		System.out.println("* Classe LFS28 - Soma dos pares entre 1 e 100");
		System.out.println("****************************************");

		int contador = 0;
		int pares = 0;

		while (contador <= 100) {
			pares += contador;
			contador++;
		}
		System.out.println("A soma dos números pares é: " + pares);

	}

}
