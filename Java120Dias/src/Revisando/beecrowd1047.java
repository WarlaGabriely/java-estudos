package Revisando;

import java.util.Scanner;

public class beecrowd1047 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int horaInicial = sc.nextInt();
		int minutoInicial = sc.nextInt();

		int horaFinal = sc.nextInt();
		int minutoFinal = sc.nextInt();

		int duracaoHoras = 0;
		int duracaoMinutos = 0;

		if (minutoInicial <= minutoFinal) {
			duracaoMinutos = minutoFinal - minutoInicial;
		} else {
			duracaoMinutos = 60 - minutoInicial + minutoFinal;
			horaFinal--;

		}
		
		
		if (horaInicial <= horaFinal) {
			duracaoHoras = horaFinal - horaInicial;
		} else {
			duracaoHoras = 24 - horaInicial + horaFinal;
		}
		
		if (horaInicial == horaFinal && minutoInicial == minutoFinal) {
			duracaoHoras = 24;
			duracaoMinutos = 0;
		}
		System.out.println("O JOGO DUROU " + duracaoHoras + " HORA(S) E " + duracaoMinutos + " MINUTO(S)");

		sc.close();
	}

}

