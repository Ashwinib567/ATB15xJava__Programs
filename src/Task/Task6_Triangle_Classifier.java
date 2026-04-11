package Task;
import java.util.Scanner;
public class Task6_Triangle_Classifier {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter side 1 =");
        int side1 = scanner.nextInt();
        System.out.println("Enter side 2 =");
        int side2 = scanner.nextInt();
        System.out.println("Enter side 3 =");
        int side3 = scanner.nextInt();

        if(side1 == side2 && side2 == side3) {
              System.out.println("Equilateral Triangle ");
        }
        else if ( side1 == side2 || side2 == side3 || side1 == side3) {
            System.out.println("isosceles Triangle");
        }
        else {
            System.out.println("scalene  Triangle");
        }
        scanner.close();

    }
}
