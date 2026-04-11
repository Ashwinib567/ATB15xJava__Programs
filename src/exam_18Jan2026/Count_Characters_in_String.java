package exam_18Jan2026;

import java.util.Scanner;

public class Count_Characters_in_String
{
    //Write a Java program to count the total number of characters in a given string (excluding spaces).

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your string");

        String s = scanner.nextLine();

        String count=s.replaceAll(" ","");
        System.out.println("Number of Characters in the given String are: "+count.length());


    }
}
