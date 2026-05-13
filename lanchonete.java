import java.util.Scanner;

public class lanchonete {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double codigo;
        System.out.print("Digite o código do produto: ");
        codigo = sc.nextDouble();
        if (codigo == 1) {
            System.out.print("O produto vale 5.00");
        } else if (codigo == 2) {
            System.out.print("O produto vale 3.50");
        } else if (codigo == 3) {
            System.out.print("O produto vale 4.80");
        } else if (codigo == 4) {
            System.out.print("O produto vale 8.90");
        } else if (codigo == 5) {
            System.out.print("O produto vale 7.32");
        } else {
            System.out.println("Código inválido!");
            sc.close();
            return;
        }
    }
}
