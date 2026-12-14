import java.util.Scanner;
public class PracExercise1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter full name:");
        String name = sc.nextLine();
        System.out.print("enter your rollnumber:");
        int rollnumber = sc.nextInt();
        System.out.print("enter you marks:");
        double marks = sc.nextDouble();

        System.out.println("name: "+ name);
        System.out.println("rollnumber: "+ rollnumber);
        System.out.println("marks: "+ marks);

        sc.close();

    }
}
