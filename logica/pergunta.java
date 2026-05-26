package logica;
import java.util.Scanner; 

public class pergunta {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite uma idade: ");
        int idade = scanner.nextInt();
        
        
        System.out.println("Seu nome é " + nome + " e sua idade é: " + idade);
        
        scanner.close();
        


        
    }


}