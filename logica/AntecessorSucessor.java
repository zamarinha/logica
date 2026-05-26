package logica;
import java.util.Scanner;
public class AntecessorSucessor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int numero1 = scanner.nextInt();

        int antecessor = numero1 - 1;
        int sucessor = numero1 + 1;

        System.out.println("O antecessor do número é: " + antecessor);
        System.out.println("O sucessor do número é: " + sucessor);

        scanner.close();
    }
}