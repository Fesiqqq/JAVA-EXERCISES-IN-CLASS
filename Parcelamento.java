import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
	    
	      System.out.print("Digite seu rendimento mensal: ");
        int rendimento = scanner.nextInt();
        
        System.out.print("Digite o valor da parcela do PC: ");
        int parcela = scanner.nextInt();
        
        System.out.print("Digite seu score: ");
        int score = scanner.nextInt();
        
        double limiteParcela = rendimento * 0.30;
        
        if (parcela <= limiteParcela && score <= 600){
            System.out.print("Você não pode comprar o PC");
        } else {
            System.out.print("Compra isso dai mesmo! Vai dar bom");
        }
        
        
    
    

    }
}