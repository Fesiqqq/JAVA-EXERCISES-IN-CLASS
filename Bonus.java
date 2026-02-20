import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
	    
	      System.out.print("Digite a quantidade de projetos que você desenvolveu: ");
        int projeto = scanner.nextInt();
        
            System.out.print("Digite seu tempo de casa: ");
        int casa = scanner.nextInt();
        
        if (projeto >= 10 || casa >= 5){
            System.out.println("Bônus concebido");
        }else{
            System.out.println("Bônus não concebido, se esforce mais!");
        }


    }
}