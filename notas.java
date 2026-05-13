import java.util.Scanner;
import java.util.Locale;
public class notas{
    public static void main (String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner (System.in);
        double nota1, nota2, media;
        System.out.printf("Digite a nota do primeiro bimestre: ");
        nota1 = sc.nextDouble();
        System.out.printf("Digite a nota do segundo bimestre: ");
        nota2 = sc.nextDouble();
        media = (nota1 + nota2)/2;
        if (media>=6){
            System.out.print("APROVADO!"); 
        } 
        else{
            System.out.print("REPROVADO!");
        }
        sc.close();

    }
}