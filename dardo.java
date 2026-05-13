import java.util.Scanner;
public class dardo{
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        double L1,L2,L3;
        System.out.print("Informe o primeiro lançamento: ");
        L1 = sc.nextDouble();
        System.out.print("Informe o segundo lançamento: ");
        L2 = sc.nextDouble();
        System.out.print("Informe o terceiro lançamento: ");
        L3 = sc.nextDouble();
        if (L1>L2 && L1>L3){
            System.out.print("O maior lançamento é "+L1);
        }
        else if (L2>L1 && L2>L3){
            System.out.print("O maior lançamento é "+L2);

        }
        else{
            System.out.print("O maior lançamento é "+L3);
        }
    }
   
}