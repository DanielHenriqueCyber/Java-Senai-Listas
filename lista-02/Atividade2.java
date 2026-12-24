package AtividadeLista2If;
import java.util.Scanner;
public class Atividade2 {
    public static void main(String[] args) {
        javax.swing.JFrame frame = new javax.swing.JFrame();
        frame.setAlwaysOnTop(true);
        Scanner sc = new Scanner(System.in);
        String text = "";
        System.out.println("Digite a temperatura: ");
        double temperature = sc.nextDouble();
        if(temperature<18){
            System.out.println("Ligar o aquecedor");
             text = "Ligar o aquecedor";
        }else if(temperature>= 18 && temperature<= 25){
            System.out.println("Manter a temperatura atual");
            text = "Manter a temperatura atual";
        } else if (temperature>25){
            System.out.println("Ligar o ar condicionado");
            text = "Ligar o ar condicionado";
        } javax.swing.JOptionPane.showMessageDialog(frame,
                "O resultado é: " + text,
                "Exercicio 1" ,
                javax.swing.JOptionPane.QUESTION_MESSAGE);


    }

}
