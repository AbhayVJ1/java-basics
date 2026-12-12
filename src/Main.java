import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = input.nextLine();
        System.out.println("Enter your age: ");
        int age = input.nextInt();
        input.nextLine();
        System.out.println("Enter your gender: ");
        String gender = input.nextLine();
        System.out.println("Gender: " + gender);
        int yearsTo100 = 100 - age;
        System.out.println("Name: " + name);
        System.out.println("You will turn 100 in " + yearsTo100 +  " years.");
        System.out.println("The end!");
    }
}