package exam_18Jan2026;

import java.util.Scanner;

public class Check_String_Length {
    //Write a Java program to check whether the length of a given string is greater than 10 or not and print the result.

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enetr your String");
        String s = scanner.nextLine();

        int len = s.length();

        if(len<10)
        {
            System.out.println("Length of the String is greater than 10");
        }
        else if(len>10)
        {
            System.out.println("Length of the String is less than 10");
        }
        else
        {
        System.out.println("Length of the String is equal to 10");
        }

        System.out.println("Length is: "+len);
    }
}
