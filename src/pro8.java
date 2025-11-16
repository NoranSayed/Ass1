import java.util.Scanner;

public class pro8 {
    public static void main(String[] args) {
        System.out.println("please enter  three floating-point numbers");
        Scanner input = new Scanner(System.in);
        float n1 = input.nextFloat();
        float n2 = input.nextFloat();
        float n3 = input.nextFloat();
        if(n1<n2&&n1<n3)
        {

            if(n2<n3)
            {
                System.out.println(n1+","+n2+","+n3);

            }
            else{
                System.out.println(n1+","+n3+","+n2);

            }
        }

        else if(n2<n1&&n2<n3)
        {

            if(n1<n3)
            {
                System.out.println(n2+","+n1+","+n3);

            }
            else{
                System.out.println(n2+","+n3+","+n1);


            }
        }
        else
        {

            if(n2<n1)
            {
                System.out.println(n3+","+n2+","+n1);

            }
            else{
                System.out.println(n3+","+n1+","+n2);


            }
        }


    }
}