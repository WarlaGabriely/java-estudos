package Revisando;
import java.util.Scanner;
import java.util.Locale;
import java.util.Scanner;

public class beecrowd1006 {

	public static void main(String[] args) {
		 Locale.setDefault(Locale.US);
	        Scanner sc = new Scanner(System.in);
	        
	        double A = sc.nextDouble();
	        double B = sc.nextDouble();
	        double C = sc.nextDouble();
	        
	        double media = (2 * A + 3 * B + 5 * C) / 10.0;
	        
	        System.out.printf("MEDIA = %.1f%n", media);
	       
	        sc.close();
	 }
	 
	}
     
