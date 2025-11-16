import java.util.Scanner;

public class pro12 {
    public static void main(String[] args) {
        System.out.println("please enter  numbers");
        Scanner input = new Scanner(System.in);
        int n1 = input.nextInt();
        int n2 = input.nextInt();
        int n3 = input.nextInt();
        if(n1>n2&&n1>n3)
        {
            System.out.println("The greatest number is:"+n1);
        }
        else if (n2>n1&&n2>n3)
        {
            System.out.println("The greatest number is:"+n2);
        }
        else {
            System.out.println("The greatest number is:"+n3);
        }
    }}
