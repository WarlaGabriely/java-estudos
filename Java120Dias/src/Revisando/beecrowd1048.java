package Revisando;

import java.util.Locale;
import java.util.Scanner;

public class beecrowd1048 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		double salario = sc.nextDouble();

		double novoSalario = 0;
		double percentual = 0;
		double reajusteGanho;


		 if (salario <= 400.00) {
			novoSalario = salario * 1.15;
			percentual = 15;

		} else if (salario <= 800.00) {
			novoSalario = salario * 1.12;
			percentual = 12;

		} else if (salario <= 1200.00) {
			novoSalario = salario * 1.10;
			percentual = 10;

		} else if (salario <= 2000.00) {
			novoSalario = salario * 1.07;
			percentual = 7;

		} else {
			novoSalario = salario * 1.04;
			percentual = 4;
	
		}
	
		 reajusteGanho = novoSalario - salario;
		 
		System.out.printf("Novo salario: %.2f%n", novoSalario);
		System.out.printf("Reajuste ganho: %.2f%n", reajusteGanho);
		System.out.printf("Em percentual: %.0f %%%n", percentual);
		
		sc.close();
		
		

	}
}
