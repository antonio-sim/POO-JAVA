import java.util.Scanner;
public class trocoverificado{
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        double preco, quant, dinheiro, valortotal,  troco;
        System.out.print("Informe o valor do produto: ");
        preco = sc.nextDouble();
        System.out.print("Informe a quantidade do produto: ");
        quant = sc.nextDouble();
        System.out.print("Com quanto você vai pagar ? ");
        dinheiro = sc.nextDouble();
        valortotal = preco*quant;
        troco = dinheiro-valortotal;
        if (dinheiro<valortotal){
            System.out.print("O dinheiro que você tem é insuficiente!");
        }
        else{
            System.out.print("O seu troco é de R$" +troco);
        }

    }
}