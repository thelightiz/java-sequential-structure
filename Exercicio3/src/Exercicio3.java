import java.util.Scanner;
public class Exercicio3{
    public static void main (String[]args){
        Scanner sc= new Scanner(System.in);
        int a;
        int b;
        int c;
        int d;

        System.out.println("Digite o primeiro  (a)" );
        a=sc.nextInt();
        System.out.println("Digite o segundo número (b) : ");
        b=sc.nextInt();
        System.out.println("Digite o terceiro número (c) : ");
        c=sc.nextInt();
        System.out.println("Digite o quarto número (d) : ");
        d=sc.nextInt();

        int diferenca = (a*b-c*d);
        System.out.println("DIFERENÇA = " + diferenca);
    }
}