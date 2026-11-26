package Revisando;

import java.util.Scanner;

public class revisaoEx1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		int a, b, c;

		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();

		int originalA = a;
		int originalB = b;
		int originalC = c;

		int menor;
		int meio;
		int maior;

		if (a <= b && a <= c) {
			menor = a;

			if (b <= c) {
				meio = b;
				maior = c;

			} else {
				meio = c;
				maior = b;
			}

		} else if (b <= a && b <= c) {
			menor = b;

			if (a <= c) {
				meio = a;
				maior = c;
			} else {
				meio = c;
				maior = a;
			}

		} else {
			menor = c;

			if (a <= b) {
				meio = a;
				maior = b;
			} else {
				meio = b;
				maior = a;
			}
		}

		System.out.println(menor);
		System.out.println(meio);
		System.out.println(maior);

		System.out.println();

		System.out.println(originalA);
		System.out.println(originalB);
		System.out.println(originalC);

		sc.close();

	}
}
