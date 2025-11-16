import java.util.Scanner;

public class pro2 {
    public static void main(String[] args) {
        System.out.println("please enter number of month");
        Scanner input = new Scanner(System.in);
        int month = input.nextInt();
        if(month == 7 || month == 8 || month == 9 ){
            System.out.println("Summer");
        }
        else if(month == 10 || month == 11 || month == 12){
            System.out.println("Autumn");
        }
        else if(month == 1 || month == 2 || month == 3){
            System.out.println("Winter");
        } else if(month == 4 || month == 5 || month == 6){
            System.out.println("Spring");
        } else {
            System.out.print("invalid number of month");
        }


    }
}


