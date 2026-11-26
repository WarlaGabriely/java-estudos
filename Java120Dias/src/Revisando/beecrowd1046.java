package Revisando;
import java.util.Scanner;

public class beecrowd1046 {

	public static void main (String [] args) {
		Scanner sc = new Scanner(System.in);
		
		int horaInicial = sc.nextInt();
		int HoraFinal = sc.nextInt();
		
		int QuantHoras;
		
		if(horaInicial < HoraFinal) {
			QuantHoras = HoraFinal - horaInicial;
		} else {
			QuantHoras = 24 - horaInicial + HoraFinal;
		}
		
		System.out.println("O JOGO DUROU " + QuantHoras + " HORA (S)");
		
		sc.close();
	}
}
