package exam_18Jan2026;

import java.util.Scanner;

public class Compare_Two_Strings
{
    public static void main(String[] args)
    {
        //Write a Java program to compare two strings and check whether they are equal or not.
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter The first String");
        String s1 = scanner.nextLine();
        System.out.println("Enter The second String");
        String s2 = scanner.nextLine();

        if(s1.equalsIgnoreCase(s2))
        {
            System.out.println("Both String are equal");
        }
        else
        {
            System.out.println("Not Equal");
        }


    }
}
