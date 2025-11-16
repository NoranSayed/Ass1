import java.util.Scanner;

public class pro4 {
    public static void main(String[] args) {
        System.out.println("please enter the number");
        Scanner input = new Scanner(System.in);
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        double result=0;
        System.out.println(" select an operation (+, -, *,or /)");
        char operation = input.next().charAt(0);
        if(operation=='+')
        {
            result=num1+num2;
            System.out.println( "result =" +result);
        }
        else if (operation=='-')
        {
            result=num1-num2;
            System.out.println( "result =" +result);
        }
        else if(operation=='*')
        {
            result=num1*num2;
            System.out.println( "result =" +result);
        }
        else if(operation=='/')
        {
            result=num1/num2;
            System.out.println( "result =" +result);
        }
        else {
            System.out.println( "invalid operation");
        }
    }
}