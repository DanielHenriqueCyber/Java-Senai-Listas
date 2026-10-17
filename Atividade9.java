package AtividadeLista9For;
import java.util.Scanner;

public class Atividade9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um numero: ");
        int num = sc.nextInt();
        int fatorial = 1;
        for (int i = 1; i <= num; i++) {
            fatorial = fatorial * i;
        }
        System.out.println("O fatorial de " + num + " e: " + fatorial);
        sc.close();
    }
}