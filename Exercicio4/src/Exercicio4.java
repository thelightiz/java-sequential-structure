import java.util.Scanner;
public class Exercicio4 {
    public static void main(String[]args){
        int num;
        int horas_trabalhadas;
        double recebe_por_horas;
        Scanner sc=new Scanner(System.in);

        System.out.println("Diga o seu número: ");
        num=sc.nextInt();
        System.out.println("Diga seu número de horas trabalhadas: ");
        horas_trabalhadas=sc.nextInt();
        System.out.println("Diga o valor que você recebe por horas:");
        recebe_por_horas=sc.nextDouble();
        double calculo = (horas_trabalhadas*recebe_por_horas);

        System.out.println("NUMBER = " +num);
        System.out.printf("SALARY = U$%.2f" , calculo);



    }
}