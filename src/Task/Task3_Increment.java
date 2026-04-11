package Task;

public class Task3_Increment {
    public static void main (String[] args)
    {
        int a = 10;
        a = a++ + a++ + a++;
        System.out.println(a);   //33
    }
}
