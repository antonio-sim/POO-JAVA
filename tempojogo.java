import java.util.Scanner;
public class tempojogo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double h1, h2, tempo;
        System.out.print("Informe a hora de início do jogo: ");
        h1 = sc.nextDouble();
        System.out.print("Informe a hora de término do jogo: ");
        h2 = sc.nextDouble();
        if (h1<h2){
            tempo = h2-h1;
            System.out.print("O tempo de jogo foi de "+tempo+" horas");
        }
        else{
            tempo = (24-h1)+h2;
            System.out.print("O tempo de jogo foi de "+tempo+" horas");
        }
    }
}