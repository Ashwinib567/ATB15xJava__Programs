package Task;
import java.util.Arrays;
public class secondHigestInArray
{
    public static void main(String[] args)
    {
        int[] numbers = {12, 34, 10, 1, 100, 3, 4, 32};
        int max = 0;
        int secondhigest = 0;
        for(int i=0; i<numbers.length; i++)
        {
            if(numbers[i] > max)
                max = numbers[i];
        }

        for(int i=0; i<numbers.length; i++) {
            if (numbers[i] > secondhigest)
            {
                if(numbers[i] != max)
                    secondhigest = numbers[i];
            }
        }
        System.out.println(secondhigest);
    }
}

