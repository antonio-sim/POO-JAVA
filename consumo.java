import java.util.Scanner;
public class consumo{
    public static void main (String[]args){
        Scanner sc = new Scanner (System.in);
        double distancia, gasolina, consumototal;
        System.out.print ("Insira a distância percorrida pelo veículo: ");
        distancia=sc.nextDouble();
        System.out.print("Insira quanto de gasolina ele gastou: ");
        gasolina=sc.nextDouble();
        consumototal=distancia/gasolina;
        System.out.print("O consumo médio foi de "+ consumototal);
        sc.close();
        

    }
}