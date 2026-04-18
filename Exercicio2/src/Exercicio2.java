import java.util.Scanner;
public class Exercicio2 {
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);

        double raio;
        double pi=3.14159;

        System.out.println("Diga um número iteiro para ser o raio do círculo: ");
        raio=sc.nextDouble();
        double area= pi*(Math.pow(raio, 2));
        System.out.printf("A=%.4f" , area );



    }
}