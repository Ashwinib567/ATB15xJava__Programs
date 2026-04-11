package Task;

import java.util.Scanner;

public class Task8_Grade_Calculation {

    public static void main (String[] args)
    {
        System.out.println("Enter your Marks");
        Scanner scanner = new Scanner(System.in);
        int Marks = scanner.nextInt();

        if(Marks>=90 && Marks<=100) {
            System.out.println("A");
        }
        else if (Marks>=80 && Marks<=89) {
            System.out.println("B");
        }
        else if (Marks>=70 && Marks<=79) {
            System.out.println("C");
        }
        else if (Marks>=60 && Marks<=69) {
            System.out.println("D");
        }
        else {
            System.out.println("F");
        }
        scanner.close();
    }
}
