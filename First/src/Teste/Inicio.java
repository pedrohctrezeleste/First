package Teste;

import java.util.Scanner;

public class Inicio {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);
		
	
		System.out.println("Digite o nome do aluno : ");
		String nome = leia.nextLine();
		
		System.out.println("Digite a primeira nota : ");
		double n1 = leia.nextDouble();
		
		System.out.println("Digite a segunda nota : ");
		double n2 = leia.nextDouble();
		
		System.out.println("Digite a terceira nota : ");
		double n3 = leia.nextDouble();
		
		double media = ((n1+n2+n3)/3);
		
		if(media >= 7) {
			System.out.println("O aluno "+nome+" foi APROVADO!");
		}
		else if ( media >= 5) {
			System.out.println("O aluno "+nome+" ficou de RECUPERAÇÃO!");
		}
		else {
			System.out.println("O aluno "+nome+" foi REPROVADO!");
		}
		
		
		
		
		
		
		
	}

}
