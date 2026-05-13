import java.util.Scanner;
public class glicose{
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        double sugar;
        System.out.print("Qual a quantidade de glicose do corpo ? ");
        sugar = sc.nextDouble();
        if (sugar<=100){
            System.out.print("Sua glicose está normal!");
        }
        else if (sugar >100 && sugar<=140){
            System.out.print("Sua glicose está elevada!");
        }
        else if (sugar>140){
            System.out.print("Você tem diabetes!!!!");
        }
    }
}