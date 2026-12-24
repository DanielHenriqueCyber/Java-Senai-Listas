package AtividadeLista2If;

import java.util.Locale;
import java.util.Scanner;


public class Atividade1 {
    public static void main(String[] args) {
        javax.swing.JFrame frame = new javax.swing.JFrame();
        frame.setAlwaysOnTop(true);
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o valor da compra: ");
        double buy = sc.nextDouble();
        if(buy <200){
            System.out.println("O valor da sua compra é: " + buy + " e com desconto de 5% fica "+ (buy- (buy*0.05)));
        } else if (buy>=200 && buy < 500){
            System.out.println("O valor da sua compra é " + buy + " e com descontro de 10% fica "+ (buy-(buy*0.10)));
        } else{
            System.out.println("O valor da sua compra é " + buy + " é com desconto de 15% fica "+ (buy-(buy*0.15)));
        } javax.swing.JOptionPane.showMessageDialog(frame,
                "O resultado é: " + buy,
                "Exercicio 1" ,
                javax.swing.JOptionPane.QUESTION_MESSAGE);

        }

    }

