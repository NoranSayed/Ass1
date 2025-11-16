import java.util.Scanner;

public class pro11 {
    public static void main(String[] args) {
        System.out.println("please enter six numbers");
        Scanner input = new Scanner(System.in);
        int n1 ;
        int positive =0;
        int negative=0;
        for(int i=0;i<6;i++)
        {
            n1=input.nextInt();
            if(n1>0)
            {
                positive+=n1;

            }
            else{
                negative+=n1;
            }
        }
        System.out.println("Sum of positive integers:"+positive );
        System.out.println("Sum of negative integers:"+negative );
    }
}