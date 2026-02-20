import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
	      System.out.print("Quantos anos você tem? ");
        int idade = scanner.nextInt();
 
        System.out.print("Seu nome encontra-se na lista? (1 = sim, 0 = não): ");
        int lista = scanner.nextInt();
 
        if (idade >= 18 && lista == 1) {
            System.out.println("Acesso concebido! 🥳 ");
        } 
        else {
            System.out.println("Acesso Negado 😡 ");
        }
 
        scanner.close();
    }
}