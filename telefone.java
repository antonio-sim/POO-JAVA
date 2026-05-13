import java.util.Scanner;
public class telefone{
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        double minutos, valortotal;
        System.out.print("Quantos minutos de ligação consumiu ? ");
        minutos= sc.nextDouble();
        valortotal = 50;
        if (minutos > 100){
            valortotal += (minutos - 100)*2;
        }
        System.out.print("O total a pagar é " + valortotal);
        sc.close();
    }
}