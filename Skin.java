import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
	    
	    System.out.print("Digite o preço da sua Skin: ");
		double skin = scanner.nextDouble();
		
		if (skin < 50) {
		    System.out.print("Raridade Comum");
		}
		
		else if (skin > 50 && skin <= 100) {
		    System.out.print("Raridade Rara");
		    
		} else {
		    System.out.print("Raridade Lendária");
		} 
		
	}
}
