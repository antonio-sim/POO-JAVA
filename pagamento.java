import java.util.Scanner;

public class pagamento{
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        double valorph, htrabalho, valortotal;
        String nome;
        System.out.print("Digite o nome do funcionário: ");
        nome=sc.next();
        System.out.print("Quanto ele(a) recebe por hora ? ");
        valorph=sc.nextDouble();
        System.out.print("Quantas horas ele trabalhou ? ");
        htrabalho=sc.nextDouble();
        valortotal=valorph*htrabalho;
        System.out.print("Ele(a) irá receber R$"+valortotal);
        sc.close();
    }
}