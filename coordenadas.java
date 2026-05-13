import java.util.Scanner;
public class coordenadas{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double x,y;
        System.out.print("Informe a coordenada x: ");
        x = sc.nextDouble();
        System.out.print("Informe a coordenada y: ");
        y = sc.nextDouble();
        if (x>0 && y>0){
            System.out.print("O ponto está no primeiro quadrante");
        }
        else if (x<0 && y>0){
            System.out.print("O ponto está no segundo quadrante");
        }
        else if (x<0 && y<0){
            System.out.print("O ponto está no terceiro quadrante");
        }
        else if (x>0 && y<0){
            System.out.print("O ponto está no quarto quadrante");
        }
        else if (x==0 && y==0){
            System.out.print("O ponto está na origem");
        }
        else if (x==0 && y!=0){
            System.out.print("O ponto está sobre o eixo y");
        }
        else{
            System.out.print("O ponto está sobre o eixo x");
        }
    }

}