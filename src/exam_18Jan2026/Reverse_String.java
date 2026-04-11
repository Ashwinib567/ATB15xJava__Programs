package exam_18Jan2026;

import java.util.Scanner;

public class Reverse_String
{
    //Write a Java program to reverse a given string using a loop.
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your String");
        String s = scanner.nextLine();
        String reverse ="";

        for(int i = s.length()-1; i>=0; i--)
        {
            reverse = reverse+s.charAt(i);
            System.out.println("Given String is: "+reverse);
        }
        System.out.println("Given String is: "+s);
        System.out.println("Reversed String is: "+reverse);

    }
}
