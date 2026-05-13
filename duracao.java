import java.util.Scanner;
public class duracao {
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        double segundo, hora, minuto;
        System.out.print ("Informe quantos segundos é: ");
        segundo = sc.nextDouble();
        hora= segundo/3600;
        minuto= segundo/60;
        System.out.print("Os segundos tem " + hora + "horas e " + minuto + "minutos" );
        sc.close();


    }
}