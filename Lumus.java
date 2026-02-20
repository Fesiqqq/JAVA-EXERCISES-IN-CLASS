import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
	    
	    System.out.print("Digite o nível de luz do seu ambiente: ");
		int sono = scanner.nextInt();
		
		if (sono >= 60) {
    		    System.out.print("Filtro Ativado! 📷");
		} else {
		        System.out.print("Ambiente escuro, ligue as luzes!💡");
		}
		
	}
}
