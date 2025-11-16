import java.util.Scanner;

public class pro3 {
    public static void main(String[] args) {
        System.out.println("please enter the  character");
        Scanner input = new Scanner(System.in);
        char ch = input.next().charAt(0);
        char lower= Character.toLowerCase(ch);
        if( lower=='a'||lower=='o'||lower=='i'||lower=='e'||lower=='u' )
        {
            System.out.print("The  character is a vowel ");
        } else  {
            System.out.print("The  character is a constant ");
        }

    }
}