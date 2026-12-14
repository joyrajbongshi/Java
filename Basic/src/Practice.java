
import java.util.Scanner;
public class Practice {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Your Age: ");
        int age = sc.nextInt();

        System.out.printf("Your Name is : %s and Your Age is : %d", name, age);

    }
}
