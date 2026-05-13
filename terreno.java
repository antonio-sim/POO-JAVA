import java.util.Locale;
import java.util.Scanner;
public class terreno {

    public static void main (String[] args) {
         Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double largura, comprimento, metroQuadrado, area, precoTotal;
        System.out.print("Digite a largura do terreno: ");
        largura= sc.nextDouble();
        System.out.print("Digite o comprimento do terreno: ");
        comprimento=sc.nextDouble();
        System.out.print("Digite os metros quadrados do terreno: ");
        metroQuadrado=sc.nextDouble();

        area= largura*comprimento;
        precoTotal=area*metroQuadrado;
        System.out.printf("Area do terreno = %.2f%n", area);
        System.out.printf("Preco do terreno = %.2f%n", precoTotal);

        sc.close();


        

    }
}