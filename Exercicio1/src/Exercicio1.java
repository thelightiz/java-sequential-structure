import java.util.Scanner;
public class Exercicio1 {
    public static void main (String[]args){
        Scanner sc1= new Scanner(System.in);
        int a;
        int b;
        System.out.println("Diga o primeiro número inteiro: ");
        a=sc1.nextInt();

        System.out.println("Diga o segundo número inteiro: ");
        b=sc1.nextInt();

        int resultado=a+b;
        System.out.println("O resultado desta soma é: " + resultado);

    }
}