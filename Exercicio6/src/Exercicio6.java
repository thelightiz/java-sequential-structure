import java.util.Scanner;
public class Exercicio6{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        double a;
        double b;
        double c;
        System.out.println("Valor flutuante A:");
        a=sc.nextDouble();
        System.out.println("Valor flutuante B:");
        b=sc.nextDouble();
        System.out.println("Valor flutuante C:");
        c=sc.nextDouble();

        double area= (a*c)/2;
        double pi=3.14159;

        double raio=c;
        double multiplicacao=Math.pow(raio, 2);
        double resultado=(multiplicacao*pi);

        double base_maior=a;
        double base_menor=b;
        double altura=c;
        double soma_base=(a+b)*c/2;

        double area_quadrado=b;
        double multipliacao_ao_quadrado=Math.pow(b,2);

        double lado_a=a;
        double lado_b=b;
        double area_retangulo=(a*b);

        System.out.printf("TRIANGULO: %.3f\n" ,area);
        System.out.printf("CIRCULO: %.3f\n" ,resultado);
        System.out.printf("TRAPEZIO: %.3f\n" ,soma_base );
        System.out.printf("QUADRADO: %.3f\n", multipliacao_ao_quadrado);
        System.out.printf("RETANGULO: %.3f\n", area_retangulo);




    }
}