import java.util.Scanner;
public class Exercicio5 {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        int code_piece1;
        int code_piece2;

        int number_piece1;
        int number_piece2;

        double value_piece1;
        double value_piece2;

        System.out.println("Code number 1:" );
        code_piece1 = sc.nextInt();

        System.out.println("Number piece 1:");
        number_piece1 = sc.nextInt();

        System.out.println("Value piece 1:");
        value_piece1 = sc.nextDouble();

        System.out.println("Code number 2:");
        code_piece2 = sc.nextInt();

        System.out.println("Number piece 2:");
        number_piece2 = sc.nextInt();

        System.out.println("Value piece2:");
        value_piece2 = sc.nextDouble();

        double calculation_1 = (value_piece1 * number_piece1);
        double calculation_2 = (value_piece2 * number_piece2);
        double result = (calculation_1+calculation_2);
        System.out.printf("VALOR A PAGAR: R$%.2f " ,result);


    }
}