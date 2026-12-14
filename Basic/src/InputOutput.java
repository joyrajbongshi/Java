import java.util.Scanner;
public class InputOutput {

    public static void main(String[] args) {


//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter the Name: ");
//        String name = sc.nextLine();
//
//        System.out.println(name);
//
//        sc.close();

//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//        System.out.printf("Two value sum are : " + (a + b ));
//


        Scanner sc = new Scanner(System.in);
        String name1 = sc.nextLine();
        String name2 = sc.nextLine();

        int age1 = sc.nextInt();
        int age2 = sc.nextInt();
        System.out.printf("Name1 : %s , Name2 : %s : Age1 : %d , Age2 : %d", name1, name2, age1, age2);






    }
}
