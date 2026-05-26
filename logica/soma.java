package logica;
import java.util.Scanner; 

public class soma {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero1 = scanner. nextInt();
        System.out.print("Digite outro número: ");
        int numero2 = scanner.nextInt();
        int soma = numero1 + numero2;
        int subtração = numero1 - numero2;
        int multiplicação = numero1 * numero2;
        int divisão = numero1 / numero2;

        System.out.println("A soma dos números é: " + soma);
        System.out.println("A subtração dos números é: " + subtração);
        System.out.println("A multiplicação dos números é: " + multiplicação);
        System.out.println("A divisão dos números é: " + divisão);

        scanner.close();
        


        
    }


}