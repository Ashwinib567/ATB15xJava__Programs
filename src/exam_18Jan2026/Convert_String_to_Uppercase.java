package exam_18Jan2026;

import java.util.Scanner;

public class Convert_String_to_Uppercase
{
    //Write a Java program to convert a given string into uppercase and print the result.
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the String");
        String s = scanner.nextLine();

        String upeercase = s.toUpperCase();
        System.out.println("Your String in upeercase :"+ upeercase);
    }
}
