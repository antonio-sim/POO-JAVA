import java.util.Scanner;

public class temperatura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double celsius, firenheit;
        System.out.print("Digite a temperatura em Celsius: ");
        celsius = sc.nextDouble();
        firenheit = (celsius * 9 / 5) + 32;
        System.out.println("A temperatura em Firenheit é: " + firenheit);
        sc.close();
    }

}