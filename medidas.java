import java.util.Scanner;
public class medidas {
    public static void main (String[]args){
        Scanner sc = new Scanner (System.in);
        double medidaA, medidaB, medidaC, areadoQ, areadoTR, areadoT;
        System.out.print("Digite a medida A: ");
        medidaA=sc.nextDouble();
        System.out.print("Digite a medida B: ");
        medidaB=sc.nextDouble();
        System.out.print("Digite a medida C: ");
        medidaC=sc.nextDouble();
        areadoQ=medidaA*medidaA;
        areadoTR=(medidaA*medidaB)/2;
        areadoT=(medidaA+medidaB)*medidaC/2;
        System.out.print("Área do quadrado "+ areadoQ);
        System.out.print("Área do Trapézio "+ areadoTR);
        System.out.print("Área do Triângulo");
        sc.close();

    }

}