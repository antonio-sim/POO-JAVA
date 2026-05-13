import java.util.Scanner;
public class melhortres{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        double number1, number2, number3, menor;
        System.out.print("Digite o primeiro número: ");
        number1 = sc.nextDouble();
        System.out.print("Digite o segundo número: ");
        number2 = sc.nextDouble();
        System.out.print("Digite o terceiro número: ");
        number3 = sc.nextDouble();
        if (number1<= number2 && number1 <=number3){
            menor = number1;
        }
        else if (number2<=number1 && number2<=number3){
            menor = number2;

        }
        else{
            menor = number3;
        }
        System.out.print("O menor número é " + menor);



    }
    
}