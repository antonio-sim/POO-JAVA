import java.util.Scanner;
import java.util.Locale;
public class idadepessoas {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double idade1,idade2, mediaidade;
        String nome1, nome2;
        System.out.print("Digite o nome da pessoa: ");
        nome1=sc.next();
        System.out.print("Digite o nome da outra pessoa: ");
        nome2=sc.next();
        System.out.print("Digite a idade da pessoa: ");
        idade1=sc.nextDouble();
        System.out.print("Digite a idade da outra pessoa: ");
        idade2=sc.nextDouble();
        mediaidade= (idade1+idade2)/2;
        System.out.printf("a média da idade entre " + nome1 + "e" + nome2 + "é %.1f%n", mediaidade);
        //System.out.println("a média da idade entre ", nome1, "e", nome2 , mediaidade);
        sc.close();
    }

}