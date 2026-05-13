import java.util.Locale;
import java.util.Scanner;
public class circulo {

    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double raio, area;
        System.out.println("Digite o raio do círculo: ");
        raio=sc.nextDouble();
        area=Math.PI*Math.pow (raio,2);
        System.out.printf("Área= " + area);



    }
}