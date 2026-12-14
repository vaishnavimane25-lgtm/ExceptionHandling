import java.util.Scanner;

public class ScannerCode{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter full name: ");
        String name = sc.nextLine();
        System.out.print("enter age: ");
        int age = sc.nextInt();

        System.out.print("enter percentage: ");
        double percentage = sc.nextDouble();

        System.out.println("name: "+ name);
        System.out.println("age: "+ age);
        System.out.println("percentage: "+ percentage);


        sc.close();
    }
}