import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
	      System.out.print("Qual o dia da semana? Digite 1 para sexta, 2 para sábado e 3 para domingo: ");
        int dia = scanner.nextInt();
        
        if (dia == 1){
            System.out.println("É sexta feira, vá estudar! ");
        }
        else if (dia == 2){
            System.out.println("É Sábado, pode relaxar mano! ");
        }
        
        else if (dia == 3){
            System.out.println("É Domingo, pode relaxar! Mas já já é segunda! ");
        }
        
        if (dia == 1){
          System.out.print("Você tem tarefas para fazer? Digite 1 para SIM e 2 para NÃO: ");
        int tarefas = scanner.nextInt();
        
        if (tarefas == 1){
            System.out.println("Vai terminar suas coisas rapaz! ");
        } else {
            System.out.println("Pode ficar de boa então! ");
        }
        }
        
        
        
        
            
 
    }
}