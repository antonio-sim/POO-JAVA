import java.util.Scanner;
public class troco {
    public static void main(String[] args){
        Scanner sc= new Scanner (System.in);
        double preco, valortotal, quant, din, trocototal;
        System.out.println("Insira o valor do produto: ");
        preco=sc.nextDouble();
        System.out.println("Insira a quantidade: ");
        quant=sc.nextDouble();
        System.out.println("Quanto você tem ? ");
        din=sc.nextDouble();

        valortotal= preco*quant;
        trocototal=din-valortotal;
        System.out.println("o seu troco é de " + trocototal);
        sc.close();

    }
}