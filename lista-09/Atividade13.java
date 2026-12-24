package AtividadeLista9For;
import java.util.Scanner;

public class Atividade13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pares = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o numero " + i + ": ");
            int number = sc.nextInt();
            if (number % 2 == 0) {
                pares++;
            }
        }
        System.out.println("Quantidade de numeros pares: " + pares);
    }
}