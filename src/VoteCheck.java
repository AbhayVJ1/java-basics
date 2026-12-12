import java.util.Scanner;

public class VoteCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = input.nextLine();
        System.out.println("Enter your age: ");
        int age = input.nextInt();
        if(age >=18){
            System.out.println( name + ", You are allowed to vote");
        } else {
            int wait = 18 - age;
            System.out.println( name + ", You are not allowed to vote in " + wait + " years.");
        }
        input.close();
    }
}
