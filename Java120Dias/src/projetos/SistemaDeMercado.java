package projetos;
import java.util.Scanner;

public class SistemaDeMercado {

	public static void main (String [] args) {
		Scanner sc = new Scanner(System.in);
		
		String produto = "";
		double preco = 0.0;
		int quantidadeComprada = 0;
		
		double total = 0.0;
		double desconto = 0.0;
		double valorFinal  = 0.0;
		
		int opcao = -1;
		
		while (opcao != 0) {
		
			
		System.out.println("======= SISTEMA DE MERCARDO =======");
		System.out.println("1 - Cadastrar Produto");
        System.out.println("2 - Comprar Produto");
        System.out.println("3 - Mostrar Carrinho");
        System.out.println("4 - Valor Total");
        System.out.println("5 - Finalizar Compra");
        System.out.println("0 - Sair");
        System.out.println("Escolha uma opção: ");
        
        opcao = sc.nextInt();

    
       
        
        switch (opcao) {
        case 1:
        	
        	System.out.println("Digite o nome do produto: ");
            produto = sc.next();
            
            System.out.println("Digite o preço do produto: ");
            preco = sc.nextDouble();
           
            System.out.println("Produto cadastrado com sucesso!");
           
            break;
            
        case 2:
        	if (produto.equals("")) {
        		
        		System.out.println("Nenhum produto cadastrado.");
        		
        	} else {
        		
        	
        		System.out.println("Digite a quantidade: ");
        		quantidadeComprada = sc.nextInt();
        		
        		if (quantidadeComprada <= 0) {
        			System.out.println("A quantidade deve ser maior que zero.");
                 
        		} else {
        			total = total + (preco * quantidadeComprada);
        			
        			System.out.println("Produto adicionado ao carrinho.");
        		}
        	}
        	break;
        	
        case 3:
        	
        	if (quantidadeComprada == 0) {
        		
        		System.out.println("O carrinho está vazio.");
        		
        	} else {
        		System.out.println("===== CARRINHO =====");
                System.out.println("Produto: " + produto);
                System.out.println("Quantidade: " + quantidadeComprada);
                System.out.printf("Preço unitário: R$ %.2f%n", preco);
                System.out.printf("Total: R$ %.2f%n", total);
        	}
        	break;
        	
        case 4:
        	
        	System.out.printf("Valor total da compra : R$ %.2f%n", total);
        	
        	break;
        	
        case 5:
        	
        	if (quantidadeComprada == 0) {
        		System.out.println("Não foi possivel finalizar.");
        		System.out.println("O carrinho está vazio.");
        		
        	} else {
        		desconto = 0.0; 
        		valorFinal = total;
        		
        		if (total >= 100) {
        			desconto = total * 0.10;
        			valorFinal = total - desconto;
        		}
        		System.out.println("===== COMPRA FINALIZADA =====");
                System.out.printf("Total: R$ %.2f%n", total);
                System.out.printf("Desconto: R$ %.2f%n", desconto);
                System.out.printf("Valor final: R$ %.2f%n", valorFinal);

                int valorInteiro = (int) valorFinal;

                System.out.println("Valor inteiro: " + valorInteiro);

                System.out.println("Obrigado pela compra!");

                total = 0;
                quantidadeComprada = 0;
        	}
        	break;
        	
        case 0:
        	
        	System.out.println("Sistema encerrado.");
        	
        	break;
        	
        	default:
        		
        		System.out.println("Opção inválida.");
        
        }
	}
		sc.close();
}

}
