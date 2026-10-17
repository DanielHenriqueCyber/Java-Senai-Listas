package AtividadeLista9For;

import java.util.Scanner;
public class Atividade7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um numero N: ");
        int n = sc.nextInt();
        int soma = 0;
        for (int i = 1; i <= n; i++) {
            soma = soma + i;
        }
        System.out.println("A soma de 1 ate " + n + " e: " + soma);
        sc.close();
    }
}