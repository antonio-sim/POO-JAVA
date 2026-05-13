import java.util.Scanner;
public class aumento{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double salario, aumento;
        System.out.print("Informe o salário do funcionário: ");
        salario = sc.nextDouble();
        if (salario<=1000){
            aumento = salario*0.20;
            System.out.print("O aumento do salário é de R$"+aumento);
        }
        else if (salario>1000 && salario<=2000){
            aumento = salario*0.10;
            System.out.print("O aumento do salário é de R$"+aumento);
        }
        else{
            aumento = salario*0.05;
            System.out.print("O aumento do salário é de R$"+aumento);
        }
    }

}

